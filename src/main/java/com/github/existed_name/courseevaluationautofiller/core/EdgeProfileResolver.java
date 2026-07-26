package com.github.existed_name.courseevaluationautofiller.core;

import com.github.existed_name.courseevaluationautofiller.core.util.PathUtils;

import java.nio.file.Files;
import java.nio.file.Path;

import static com.github.existed_name.courseevaluationautofiller.config.SystemConfig.*;

/**
 * Edge 用户数据目录解析器。
 *
 * <p>当 Windows 用户名包含非 ASCII 字符时，Selenium 的 DevTools 协议会因路径编码问题
 * 启动失败（{@code DevToolsActivePort file doesn't exist}）。解决方式是让 Edge 使用
 * 一个纯 ASCII 路径作为 user-data-dir。
 *
 * <h3>方案：持久化独立 ASCII 目录</h3>
 * <p>不复制用户现有 Edge 配置（Cookies 文件被 Edge 独占锁定，无法复制），
 * 而是创建一个独立的纯 ASCII 持久目录。Edge 首次在此目录启动时自动初始化 profile，
 * 用户手动登录一次后登录态持久保留。
 *
 * <p>职责边界：
 * <ul>
 *   <li>判断是否需要切换 user-data-dir；</li>
 *   <li>检测持久目录是否被其他实例占用（并发保护）；</li>
 *   <li>不操作浏览器进程，不复制文件。</li>
 * </ul>
 *
 * @author existed-name
 */
public final class EdgeProfileResolver {

    private EdgeProfileResolver() {
    }

    /**
     * 判断指定 Edge 用户数据目录是否已被锁定。
     *
     * <p>Edge 启动时会在 user-data-dir 根目录创建 {@code SingletonLock} 文件，
     * 若该文件存在，说明已有其他 Edge 实例正在使用此目录。提前检测可避免
     * WebDriver 启动后报 {@code DevToolsActivePort file doesn't exist} 等
     * 难以定位的错误。
     *
     * @param userDataDir Edge 用户数据目录路径
     * @return true 表示存在 SingletonLock 文件，目录被占用
     */
    public static boolean isProfileLocked(String userDataDir) {
        if (userDataDir == null || userDataDir.isBlank()) {
            return false;
        }
        return Files.exists(Path.of(userDataDir).resolve("SingletonLock"));
    }

    /**
     * 解析 Edge 用户数据目录。
     *
     * <p>若原始目录路径为纯 ASCII，直接返回原路径；若含非 ASCII 字符且重定向开关开启，
     * 返回持久化 ASCII 目录路径。
     *
     * @param originalUserDataDir 原始 Edge 用户数据目录（通常为 {@code C:\Users\<user>\...\Edge\User Data}）
     * @return 解析结果，包含实际应传给 Edge 的 user-data-dir 及是否为重定向路径
     * @throws IllegalStateException 若持久目录被其他实例占用
     */
    public static ResolvedProfile resolve(String originalUserDataDir) {
        if (originalUserDataDir == null || originalUserDataDir.isBlank()) {
            throw new IllegalArgumentException("原始用户数据目录不能为空");
        }

        boolean isOriginalAscii = PathUtils.isAsciiPath(originalUserDataDir);

        System.out.println("   [配置] 原始用户数据目录: " + originalUserDataDir);
        System.out.println("   [配置] 路径为纯 ASCII: " + isOriginalAscii);
        System.out.println("   [配置] ASCII 配置目录重定向开关: " + ENABLE_ASCII_PROFILE_REDIRECT);

        if (isOriginalAscii || !ENABLE_ASCII_PROFILE_REDIRECT) {
            if (!isOriginalAscii && !ENABLE_ASCII_PROFILE_REDIRECT) {
                System.out.println("   [信息] 用户数据目录包含非 ASCII 字符，重定向已关闭，将直连原始目录。");
            }
            return new ResolvedProfile(originalUserDataDir, false, false);
        }

        System.out.println("   [提示] 用户名包含非 ASCII 字符（" + System.getProperty("user.name")
                + "），无法直接使用 Edge 默认配置目录。");

        Path persistentDir = Path.of(PERSISTENT_ASCII_PROFILE_DIR).toAbsolutePath().normalize();
        boolean isFirstRun = !Files.exists(persistentDir.resolve(EDGE_PROFILE));

        // 并发保护：检查是否已有其他实例在使用此目录
        // Edge 启动时会创建 SingletonLock，若已存在则说明目录被占用
        if (isProfileLocked(persistentDir.toString())) {
            System.err.println("   [错误] 持久化配置目录已被占用，可能有另一个实例正在运行。");
            System.err.println("   [错误] 目录: " + persistentDir);
            System.err.println("   [建议] 请关闭其他实例后重试。");
            throw new IllegalStateException(
                    "持久化配置目录已被占用: " + persistentDir + "，请关闭其他实例后重试");
        }

        // 确保父目录存在（如 C:\Users\Public 一定存在，这里是保险写法）
        Path parent = persistentDir.getParent();
        if (parent != null && !Files.exists(parent)) {
            try {
                Files.createDirectories(parent);
            } catch (Exception e) {
                throw new IllegalStateException("无法创建持久化配置目录的父目录: " + parent, e);
            }
        }

        // 验证目录可写（提前发现问题，避免日后 EdgeDriver 启动时才报 DevToolsActivePort）
        if (!PathUtils.ensureWritableAsciiDirectory(persistentDir)) {
            throw new IllegalStateException(
                    "持久化配置目录不可写: " + persistentDir
                            + "，请检查磁盘权限或修改 SystemConfig.PERSISTENT_ASCII_PROFILE_DIR");
        }

        System.out.println("   [配置] 已切换到持久化 ASCII 配置目录：");
        System.out.println("          " + persistentDir);

        if (isFirstRun) {
            System.out.println("   ┌─────────────────────────────────────────────────────┐");
            System.out.println("   │ 这是首次使用 —— Edge 将以全新状态启动               │");
            System.out.println("   │                                                     │");
            System.out.println("   │ 请在打开的浏览器窗口中手动登录教务系统              │");
            System.out.println("   │ 程序将自动检测登录状态，您无需任何额外操作          │");
            System.out.println("   │                                                     │");
            System.out.println("   │ 登录成功后，下次运行无需再次登录                     │");
            System.out.println("   │ 登录态保留在持久化目录中，独立于您的正常 Edge        │");
            System.out.println("   │ 请勿手动删除此目录                                   │");
            System.out.println("   │                                                     │");
            System.out.println("   │ 💡 当前配置目录约 70 MB 是正常现象                   │");
            System.out.println("   │    Edge 初始化 Profile 文件不含 Cookie                │");
            System.out.println("   │    登录成功后 Cookie 将自动写入此目录                │");
            System.out.println("   └─────────────────────────────────────────────────────┘");
        } else {
            System.out.println("   [说明] 登录态已保持（使用持久化配置目录）。");
        }

        return new ResolvedProfile(persistentDir.toString(), true, isFirstRun);
    }

    /**
     * Edge 配置解析结果。
     *
     * @param userDataDir  实际应传递给 Edge 的 user-data-dir 绝对路径
     * @param isRedirected 是否重定向到了持久化 ASCII 目录
     * @param isFirstRun   是否为首次使用持久化目录（决定登录轮询策略）
     */
    public record ResolvedProfile(String userDataDir, boolean isRedirected, boolean isFirstRun) {
    }
}
