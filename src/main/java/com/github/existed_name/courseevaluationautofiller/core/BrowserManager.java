package com.github.existed_name.courseevaluationautofiller.core;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.nio.file.Path;
import java.time.Duration;

import static com.github.existed_name.courseevaluationautofiller.config.SystemConfig.*;

/**
 * 浏览器管理器
 * 负责浏览器的启动、配置、登录验证和资源清理
 *
 * <p>Phase 1 要点：
 * <ul>
 *   <li>删除内嵌 msedgedriver.exe，改由 Selenium Manager 自动发现/下载驱动；</li>
 *   <li>通过 {@link EdgeProfileResolver} 处理中文用户名问题：非 ASCII 路径时切换到持久化 ASCII 目录；</li>
 *   <li>不再复制 profile 文件（Cookies 锁定问题无法解决），不再杀用户现有 Edge 进程；</li>
 *   <li>退出时结束本次 JVM 产生的 msedgedriver.exe；仅当 {@code AUTO_CLOSE_BROWSER=true} 时才 driver.quit()。</li>
 * </ul>
 *
 * @author existed-name
 * @CreateTime 2026/2/2 11:59
 */
public class BrowserManager {

    private WebDriver driver;
    private WebDriverWait wait;
    private EdgeProfileResolver.ResolvedProfile resolvedProfile;

    /**
     * 原始 Edge 用户数据目录（可能包含中文）
     */
    private String originalUserDataDir;

    /**
     * 实际传给 Edge 的 user-data-dir（解析后，可能为 ASCII 持久目录）
     */
    private String currentUserDataDir;

    /**
     * 是否为首次使用持久化 ASCII 配置目录（决定登录轮询策略）
     */
    private boolean isFirstRun;

    /**
     * 初始化环境
     * 包含：清理孤儿驱动进程 → 缓存路径检查 → 浏览器启动
     */
    public void initEnvironment() throws InterruptedException {
        System.out.println("🚀 开始初始化自动化环境...");

        this.originalUserDataDir = loadUserDataDir();

        // 清理上一轮可能残留的孤儿驱动进程（不影响用户现有 Edge 窗口）
        ProcessCleaner.killProcess(EDGE_DRIVER_PROCESS_NAME);

        SeleniumManagerCacheResolver.checkAndWarn();
        configureBrowser();

        System.out.println("✅ 环境初始化完成\n");
    }

    /**
     * 配置并启动浏览器。
     *
     * <p>完全交给 Selenium Manager 自动匹配驱动版本。
     * 默认启用 {@code --no-sandbox}，与 v1.0.0 行为一致。
     *
     * <p>针对 Windows 中文用户名环境：当原始 user-data-dir 包含非 ASCII 字符时，
     * {@link EdgeProfileResolver} 会将路径重定向到持久化 ASCII 目录，而不是复制 profile。
     */
    private void configureBrowser() throws InterruptedException {
        this.resolvedProfile = EdgeProfileResolver.resolve(originalUserDataDir);
        this.currentUserDataDir = resolvedProfile.userDataDir();
        this.isFirstRun = resolvedProfile.isFirstRun();

        try {
            // 前置锁定检测：只有未重定向到 ASCII 持久目录时，才检查原始 Edge 配置目录是否被锁定。
            // 持久化目录已在 EdgeProfileResolver.resolve() 中检查，避免重复且保持一致。
            if (!resolvedProfile.isRedirected() && EdgeProfileResolver.isProfileLocked(currentUserDataDir)) {
                Path singletonLock = Path.of(currentUserDataDir).resolve("SingletonLock");
                throw new IllegalStateException(
                        "Edge 用户数据目录已被锁定: " + singletonLock
                                + "。请关闭所有 Microsoft Edge 窗口后重试。");
            }

            startEdgeDriver(buildEdgeOptions(currentUserDataDir));
            System.out.println("   [配置] 浏览器已启动(配置: " + EDGE_PROFILE + ")");
        } catch (WebDriverException e) {
            System.err.println();
            System.err.println("═══════════════════════════════════════════");
            System.err.println("❌ 浏览器启动失败");
            System.err.println("═══════════════════════════════════════════");
            System.err.println("  可能的原因：");
            System.err.println("  1. Microsoft Edge 版本过旧，请更新到最新版");
            System.err.println("  2. 杀毒软件/防火墙阻止了自动化程序");
            System.err.println("  3. Microsoft Edge 正在运行，导致 user-data-dir 被锁定（请关闭所有 Edge 窗口后重试）");
            System.err.println("  4. 用户名包含非 ASCII 字符（如中文）且 ASCII 配置目录重定向未开启");
            System.err.println("  5. 系统环境异常（请重启电脑后重试）");
            System.err.println();
            System.err.println("  建议操作：");
            System.err.println("  • 更新 Edge: edge://settings/help");
            System.err.println("  • 以管理员身份运行本程序");
            System.err.println("  • 临时关闭杀毒软件后重试");
            System.err.println("  • 关闭所有 Edge 窗口后重试");
            System.err.println("  • 若用户名含中文，请确认 SystemConfig.ENABLE_ASCII_PROFILE_REDIRECT 为 true");
            System.err.println("  • 查阅文档: docs/Release-Notes.md");
            System.err.println("═══════════════════════════════════════════");
            System.err.println();
            throw e;
        }
    }

    /**
     * 组装 Edge 启动参数。
     *
     * <p>默认启用 {@code --no-sandbox} 以避免沙箱隔离导致的启动失败。
     * 使用独立 user-data-dir（持久化 ASCII 目录），不与用户正常 Edge 冲突。
     *
     * @param userDataDir 用户数据目录（可能为重定向后的 ASCII 路径）
     * @return 配置好的 EdgeOptions
     */
    private EdgeOptions buildEdgeOptions(String userDataDir) {
        EdgeOptions options = new EdgeOptions();

        // 反自动化检测
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.addArguments("--disable-infobars");

        // 窗口设置
        options.addArguments("--start-maximized");
        options.addArguments("--remote-allow-origins=*");

        // 跳过 Edge 133+ AppCompat 层自动重启动，避免 WebDriver 会话丢失
        options.addArguments(EDGE_SKIP_COMPAT_LAYER_RELAUNCH_ARG);

        // 绕过沙箱隔离（与 v1.0.0 行为一致，避免大部分启动失败）
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        // 用户配置目录（Cookie、缓存、登录状态）
        options.addArguments("--user-data-dir=" + userDataDir);
        options.addArguments("--profile-directory=" + EDGE_PROFILE);

        System.out.println("   [配置] Edge user-data-dir: " + userDataDir);
        System.out.println("   [配置] Edge profile-directory: " + EDGE_PROFILE);

        return options;
    }

    /**
     * 实例化 EdgeDriver 并设置等待策略
     *
     * @param options Edge 启动参数
     */
    private void startEdgeDriver(EdgeOptions options) {
        this.driver = new EdgeDriver(options);
        driver.manage().timeouts().implicitlyWait(IMPLICIT_WAIT_TIMEOUT);
        this.wait = new WebDriverWait(driver, EXPLICIT_WAIT_TIMEOUT);
    }

    /**
     * 获取系统用户名，拼接 Edge 数据储存目录（保留登录 Cookie 的关键）
     *
     * @return Edge 储存用户数据的绝对路径
     */
    private String loadUserDataDir() {
        String username = System.getProperty("user.name");
        System.out.println("👲 当前系统用户名: " + username);

        // Windows 路径，注意使用双反斜杠
        return String.format("C:\\Users\\%s\\AppData\\Local\\Microsoft\\Edge\\User Data", username);
    }

    /**
     * 导航至目标页面
     */
    public void navigateToTarget() throws InterruptedException {
        System.out.println("🌐 正在访问目标页面...");
        driver.get(TARGET_URL);

        Thread.sleep(INITIAL_LOAD_DELAY); // 仅在启动时使用一次

        System.out.println("   [信息] 当前页面: " + driver.getTitle());
        System.out.println("   [信息] URL: " + driver.getCurrentUrl());
        System.out.println();
    }

    /**
     * 快速检查登录状态（不做长时间等待）。
     *
     * <p>临时将隐式等待设为 {@link Duration#ZERO}，仅检查当前 DOM 状态，
     * 不做任何阻塞等待。适用于轮询循环中的快速状态检查，避免
     * {@code wait.until()} 的单次长时间阻塞。
     *
     * @return true 表示已登录（页面存在登录成功标识元素）
     */
    private boolean quickCheckLogin() {
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        try {
            for (String xpath : LOGIN_SUCCESS_INDICATORS) {
                try {
                    WebElement element = driver.findElement(By.xpath(xpath));
                    if (element.isDisplayed()) {
                        return true;
                    }
                } catch (Exception e) {
                    // 当前 XPath 未匹配到元素，继续尝试下一个
                }
            }
            return false;
        } finally {
            // 恢复原有隐式等待时间，避免影响后续操作
            driver.manage().timeouts().implicitlyWait(IMPLICIT_WAIT_TIMEOUT);
        }
    }

    /**
     * 等待用户登录（支持轮询）。
     *
     * <p>首次运行：给予充足的手动登录时间（默认 5 分钟），定期打印等待提示。
     * 非首次运行：快速验证（默认 50 秒），与旧版 verifyLoginStatus 超时语义一致。
     *
     * <p>轮询间隔和最大次数由 {@link SystemConfig} 中的
     * {@code LOGIN_POLL_INTERVAL_SECONDS}、{@code LOGIN_POLL_MAX_FIRST_RUN_ATTEMPTS}、
     * {@code LOGIN_POLL_MAX_FAST_ATTEMPTS} 控制。
     *
     * @return true 表示检测到登录状态
     */
    public boolean waitForLogin() {
        System.out.println("🔍 正在验证登录状态...");

        int maxAttempts = isFirstRun ? LOGIN_POLL_MAX_FIRST_RUN_ATTEMPTS : LOGIN_POLL_MAX_FAST_ATTEMPTS;
        long intervalSeconds = LOGIN_POLL_INTERVAL_SECONDS;

        if (isFirstRun) {
            System.out.println("   ┌─────────────────────────────────────────────────────┐");
            System.out.println("   │ 检测到首次运行，Edge 当前为全新状态                  │");
            System.out.println("   │ 请在打开的浏览器窗口中手动登录教务系统              │");
            System.out.println("   │ 程序将自动检测登录状态，您无需任何额外操作          │");
            System.out.println("   │                                                     │");
            System.out.println("   │ 登录成功后，Cookie 将保存在以下目录：               │");
            System.out.println("   │   " + currentUserDataDir);
            System.out.println("   │ 下次运行将直接使用已保存的登录状态                  │");
            System.out.println("   └─────────────────────────────────────────────────────┘");
        }

        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            if (quickCheckLogin()) {
                System.out.println("   [成功] 检测到登录标识");
                System.out.println("✅ 登录状态验证通过\n");
                return true;
            }

            // 首次运行时，每 12 次轮询（约每分钟）输出一次等待状态
            if (isFirstRun && attempt % 12 == 0) {
                long elapsedMinutes = (attempt * intervalSeconds) / 60;
                long remainingMinutes = ((maxAttempts - attempt) * intervalSeconds) / 60;
                System.out.println("   [等待] 已等待约 " + elapsedMinutes
                        + " 分钟，剩余约 " + remainingMinutes + " 分钟...");
            }

            try {
                Thread.sleep(intervalSeconds * 1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }

        // 超时处理
        if (isFirstRun) {
            System.err.println("   [超时] 等待登录超时（" + (maxAttempts * intervalSeconds / 60) + " 分钟）");
            System.err.println("   [提示] 请确认：1) 已在浏览器中完成登录  2) 网络连接正常");
            System.err.println("   [提示] 下次运行可直接使用已保存的登录状态（如果本次登录成功）");
        } else {
            System.err.println("   [失败] 未检测到登录状态，Cookie 可能已过期");
        }

        printDebugInfo();
        return false;
    }

    /**
     * 打印调试信息
     */
    private void printDebugInfo() {
        System.err.println("═══════════════════════════════════════");
        System.err.println("🐛 调试信息:");
        System.err.println("URL: " + driver.getCurrentUrl());
        System.err.println("标题: " + driver.getTitle());
        System.err.println("═══════════════════════════════════════\n");
    }

    /**
     * 资源清理（使用全局配置决定是否关闭浏览器）。
     */
    public void cleanup() {
        cleanup(AUTO_CLOSE_BROWSER);
    }

    /**
     * 资源清理
     *
     * <p>退出时：
     * <ul>
     *   <li>若 closeBrowser=true，调用 driver.quit() 关闭浏览器；</li>
     *   <li>结束本次运行产生的 msedgedriver.exe（按父 PID 匹配）；</li>
     *   <li>持久化 ASCII 配置目录不删除（登录态需保留），除非浏览器从未启动成功。</li>
     * </ul>
     *
     * @param closeBrowser true 表示关闭浏览器
     */
    private void cleanup(boolean closeBrowser) {
        boolean browserWasStarted = driver != null;

        if (closeBrowser && driver != null) {
            System.out.println("🔒 正在关闭浏览器...");
            try {
                driver.quit();
                System.out.println("✅ 浏览器已关闭");
            } catch (Exception e) {
                System.err.println("⚠️ 浏览器关闭失败: " + e.getMessage());
            }
        } else if (!closeBrowser && browserWasStarted) {
            System.out.println("🔓 浏览器保持开启（手动关闭或设置 AUTO_CLOSE_BROWSER=true）");
        }

        // 结束本次 JVM 产生的驱动进程
        long currentPid = ProcessHandle.current().pid();
        ProcessCleaner.killChildProcesses(EDGE_DRIVER_PROCESS_NAME, currentPid);

        if (closeBrowser && resolvedProfile != null && resolvedProfile.isRedirected()) {
            // 仅当使用了持久化重定向目录、且真正关闭浏览器时，才杀对应的 Edge 进程
            ProcessCleaner.killScopedEdgeProcesses(currentUserDataDir);
        }

        // 持久化配置目录无论是否关闭浏览器都保留（登录态不能丢）
        // 旧版 EdgeProfileResolver.cleanup() 已删除，不再需要调用
    }

    /**
     * 获取 WebDriver 实例
     */
    public WebDriver getDriver() {
        if (driver == null) {
            throw new IllegalStateException("浏览器未初始化，请先调用 initEnvironment()");
        }
        return driver;
    }

    /**
     * 获取 WebDriverWait 实例
     */
    public WebDriverWait getWait() {
        if (wait == null) {
            throw new IllegalStateException("等待器未初始化");
        }
        return wait;
    }

}
