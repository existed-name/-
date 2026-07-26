# 项目技术要点

**目录**

- [1. 核心技术栈](#1-核心技术栈)
  - [1.1 Java 21](#11-java-21)
  - [1.2 Selenium WebDriver 4.40](#12-selenium-webdriver-440)
  - [1.3 Microsoft Edge / EdgeDriver](#13-microsoft-edge--edgedriver)
  - [1.4 Maven Shade Plugin（Fat JAR）](#14-maven-shade-pluginfat-jar)
- [2. 整体架构与执行流程](#2-整体架构与执行流程)
  - [2.1 模块职责](#21-模块职责)
  - [2.2 四阶段主流程](#22-四阶段主流程)
  - [2.3 数据流转](#23-数据流转)
- [3. 浏览器环境管理](#3-浏览器环境管理)
  - [3.1 Selenium Manager 自动管理驱动](#31-selenium-manager-自动管理驱动)
  - [3.2 Edge 启动配置](#32-edge-启动配置)
    - [3.2.1 反自动化检测](#321-反自动化检测)
    - [3.2.2 用户数据目录复用](#322-用户数据目录复用)
    - [3.2.3 非 ASCII 用户名的持久化 ASCII 目录方案](#323-非-ascii-用户名的持久化-ascii-目录方案)
  - [3.3 Selenium Manager 缓存路径检查](#33-selenium-manager-缓存路径检查)
  - [3.4 进程清理](#34-进程清理)
- [4. 登录态与页面验证](#4-登录态与页面验证)
  - [4.1 登录态复用原理](#41-登录态复用原理)
  - [4.2 登录验证策略](#42-登录验证策略)
  - [4.3 页面跳转验证](#43-页面跳转验证)
- [5. 元素定位策略](#5-元素定位策略)
  - [5.1 多 XPath 备用方案](#51-多-xpath-备用方案)
  - [5.2 normalize-space 与 contains 技巧](#52-normalize-space-与-contains-技巧)
  - [5.3 相对 XPath 与作用域搜索](#53-相对-xpath-与作用域搜索)
- [6. 等待策略](#6-等待策略)
  - [6.1 隐式等待与显式等待的配合](#61-隐式等待与显式等待的配合)
  - [6.2 WebDriverWait + ExpectedConditions](#62-webdriverwait--expectedconditions)
  - [6.3 URL 与 DOM 双重等待](#63-url-与-dom-双重等待)
- [7. 数据提取与模型](#7-数据提取与模型)
  - [7.1 空列表/完成状态检测](#71-空列表完成状态检测)
  - [7.2 表格解析](#72-表格解析)
  - [7.3 CourseEvaluation Record](#73-courseevaluation-record)
- [8. 问卷自动填写](#8-问卷自动填写)
  - [8.1 批量选择“非常满意”](#81-批量选择非常满意)
  - [8.2 评语填写](#82-评语填写)
  - [8.3 提交按钮禁用处理](#83-提交按钮禁用处理)
  - [8.4 JavaScript 备用点击](#84-javascript-备用点击)
- [9. 稳定性与错误恢复](#9-稳定性与错误恢复)
  - [9.1 Stale Element 重定位](#91-stale-element-重定位)
  - [9.2 单课程失败恢复](#92-单课程失败恢复)
  - [9.3 最大尝试次数](#93-最大尝试次数)
- [10. 配置管理](#10-配置管理)
  - [10.1 SystemConfig 集中配置](#101-systemconfig-集中配置)
  - [10.2 可调整项说明](#102-可调整项说明)
- [11. 打包与运行](#11-打包与运行)
  - [11.1 Maven Shade 打包](#111-maven-shade-打包)
  - [11.2 运行 Fat JAR](#112-运行-fat-jar)
  - [11.3 Windows 控制台 UTF-8 处理](#113-windows-控制台-utf-8-处理)
- [12. 调试与最佳实践](#12-调试与最佳实践)
  - [12.1 调试技巧](#121-调试技巧)
  - [12.2 XPath 编写原则](#122-xpath-编写原则)
  - [12.3 异常处理原则](#123-异常处理原则)
- [13. 常见坑点](#13-常见坑点)
- [14. 总结](#14-总结)

---

## 1. 核心技术栈

本项目是一个仅在 Windows 上运行的 Java 桌面自动化工具，用于自动填写西南科技大学教务系统（`matrix.dean.swust.edu.cn`）中的“教学质量评价”问卷。

| 技术/工具 | 版本/说明 | 作用 |
|---|---|---|
| Java | 21 | 开发语言，`maven.compiler.source/target = 21` |
| Selenium WebDriver | 4.40.0 | 浏览器自动化核心框架 |
| selenium-java | 4.40.0 | Selenium 聚合依赖，自动传递各浏览器驱动及 Selenium Manager |
| Microsoft Edge | 最新稳定版 | 目标浏览器 |
| Maven | — | 构建工具 |
| Maven Shade Plugin | 3.6.1 | 打包所有依赖为可执行 Fat JAR |
| SLF4J-simple | 2.0.17 | 消除 Selenium 日志门面警告 |
| Selenium Manager | 随 Selenium 自动下载 | 自动发现/下载匹配版本的 EdgeDriver，无需内嵌二进制 |

### 1.1 Java 21

项目使用 Java 21 作为编译和运行目标：

```xml
<!-- pom.xml -->
<properties>
    <maven.compiler.source>21</maven.compiler.source>
    <maven.compiler.target>21</maven.compiler.target>
    <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
</properties>
```

源码中实际使用的 Java 新特性：
- **`record`**：用于定义不可变的数据模型 `CourseEvaluation`；
- **`var`** / 类型推断：部分局部变量使用 `var`；
- **标准库**：`java.time.Duration`、`java.nio.file.Files`、`java.nio.file.StandardCopyOption`。

### 1.2 Selenium WebDriver 4.40

Selenium 提供了统一的浏览器自动化 API。本项目只使用 Edge，因此主要依赖：

```xml
<dependency>
    <groupId>org.seleniumhq.selenium</groupId>
    <artifactId>selenium-java</artifactId>
    <version>${selenium.version}</version>
</dependency>
<dependency>
    <groupId>org.seleniumhq.selenium</groupId>
    <artifactId>selenium-edge-driver</artifactId>
    <version>${selenium.version}</version>
</dependency>
```

关键 API：
- `EdgeDriver` / `EdgeOptions`：启动和配置浏览器；
- `WebDriverWait` / `ExpectedConditions`：显式等待；
- `By.xpath(...)`：元素定位；
- `JavascriptExecutor`：执行 JS 以绕过前端限制。

### 1.3 Microsoft Edge / EdgeDriver

项目选择 Edge 而非 Chrome，主要因为：
- 目标用户群体通常使用 Windows 默认浏览器 Edge；
- 复用 Edge 用户数据目录即可直接继承教务系统登录态；
- Selenium Manager 会自动下载与当前 Edge 浏览器版本匹配的 `msedgedriver.exe`，无需手动维护或内嵌驱动。

需要注意：
- Edge 133+ 引入 AppCompat 兼容性层，可能在自动化启动时触发自动重启动，导致 WebDriver 会话丢失。本项目通过 `--edge-skip-compat-layer-relaunch` 参数禁用该行为。
- 当 Windows 用户名包含非 ASCII 字符时，Edge 默认用户数据目录路径也会包含非 ASCII 字符，可能导致 `DevToolsActivePort file doesn't exist` 启动失败。本项目将 `user-data-dir` 重定向到持久化 ASCII 目录来解决。

### 1.4 Maven Shade Plugin（Fat JAR）

为了让用户“解压即用”，使用 Maven Shade Plugin 将所有依赖与源码打包成一个可执行 JAR：

```xml
<!-- pom.xml -->
<plugin>
    <groupId>org.apache.maven.plugins</groupId>
    <artifactId>maven-shade-plugin</artifactId>
    <version>3.6.1</version>
    <executions>
        <execution>
            <phase>package</phase>
            <goals><goal>shade</goal></goals>
            <configuration>
                <transformers>
                    <transformer implementation="org.apache.maven.plugins.shade.resource.ManifestResourceTransformer">
                        <mainClass>com.github.existed_name.courseevaluationautofiller.AutoEvaluationMain</mainClass>
                    </transformer>
                </transformers>
            </configuration>
        </execution>
    </executions>
</plugin>
```

构建命令：

```bash
mvn clean package
```

产物为 `target/Course-Evaluation-AutoFillerV1.0-1.0.jar`，可直接运行：

```bash
java -jar target/Course-Evaluation-AutoFillerV1.0-1.0.jar
```

---

## 2. 整体架构与执行流程

### 2.1 模块职责

```
AutoEvaluationMain (应用层/编排层)
    ├─ BrowserManager    浏览器生命周期管理
    ├─ NavigationService 页面间导航跳转
    ├─ DataExtractor     HTML 解析与数据提取
    ├─ FormFiller        表单填写与提交
    ├─ CourseEvaluation  数据模型（Java Record）
    └─ SystemConfig      集中配置常量
```

| 类 | 文件 | 职责 |
|---|---|---|
| `AutoEvaluationMain` | `AutoEvaluationMain.java` | 唯一入口，按四阶段编排主流程，含错误恢复 |
| `BrowserManager` | `core/BrowserManager.java` | 浏览器启动、登录轮询、user-data-dir 路径管理、资源释放 |
| `EdgeProfileResolver` | `core/EdgeProfileResolver.java` | 解析 user-data-dir，决定是否重定向到持久化 ASCII 目录（不复制文件） |
| `SeleniumManagerCacheResolver` | `core/SeleniumManagerCacheResolver.java` | 检查 Selenium Manager 缓存路径是否可能因中文路径异常 |
| `ProcessCleaner` | `core/ProcessCleaner.java` | 封装 Windows taskkill 结束浏览器及驱动进程 |
| `NavigationService` | `core/NavigationService.java` | 点击菜单、进入问卷、等待页面加载完成 |
| `DataExtractor` | `core/DataExtractor.java` | 解析评价列表，检测“全部完成”状态 |
| `FormFiller` | `core/FormFiller.java` | 填写单选题、评语、提交问卷 |
| `CourseEvaluation` | `model/CourseEvaluation.java` | 表格行数据模型 |
| `SystemConfig` | `config/SystemConfig.java` | 所有 URL、XPath、超时、开关、评语集中管理 |

### 2.2 四阶段主流程

```java
// AutoEvaluationMain.java:48-72
public static void main(String[] args) {
    try {
        setEncoding();
        printBanner();

        // 阶段1：环境初始化
        initializeEnvironment();

        // 阶段2：导航到评价页面
        navigateToEvaluationPage();

        // 阶段3：批量评价
        int[] results = batchEvaluate();

        // 阶段4：任务总结
        printSummary(results[0], results[1]);

    } catch (Exception e) {
        System.err.println("\n❌ 程序执行异常: " + e.getMessage());
        e.printStackTrace();
    } finally {
        cleanup();
    }
}
```

| 阶段 | 方法 | 关键动作 |
|---|---|---|
| 阶段1 | `initializeEnvironment()` | 清理孤儿驱动进程、检查 Selenium Manager 缓存路径、启动浏览器、访问目标 URL、轮询验证登录态 |
| 阶段2 | `navigateToEvaluationPage()` | 点击“教学质量评价”菜单并等待列表页加载 |
| 阶段3 | `batchEvaluate()` | 循环提取待评价课程，逐门填写并提交，直到列表为空或达到最大尝试次数 |
| 阶段4 | `printSummary(...)` | 输出成功/失败数量统计 |

### 2.3 数据流转

```
目标 URL
   │
   ▼
BrowserManager 启动 Edge 并复用登录态
   │
   ▼
NavigationService 点击“教学质量评价”菜单
   │
   ▼
DataExtractor 提取 CourseEvaluation 列表
   │
   ▼
对每门课程：
   ├─ AutoEvaluationMain 重新定位“网上评价”按钮
   ├─ NavigationService 进入问卷页
   ├─ FormFiller 选择“非常满意”+ 填写评语 + 提交
   └─ NavigationService 等待返回列表页
   │
   ▼
列表为空 → printSummary 输出结果
```

---

## 3. 浏览器环境管理

### 3.1 Selenium Manager 自动管理驱动

旧版本为了“一个 JAR 包独立运行”，将 `msedgedriver.exe` 内嵌到 `src/main/resources/` 中，启动时拷贝到 `%TEMP%`。这会带来两个问题：

1. 内嵌驱动版本固定，Edge 自动升级后容易版本不匹配；
2. 每次启动都在 `%TEMP%` 生成新的临时文件，造成大量缓存残留。

Phase 1 改为使用 Selenium 4.6+ 内置的 **Selenium Manager**：

- 不再内嵌 `msedgedriver.exe`；
- `new EdgeDriver(options)` 时，Selenium Manager 会自动检测本地 Edge 版本并下载/复用对应驱动；
- 驱动缓存统一由 Selenium Manager 管理，避免 `%TEMP%` 堆积。

相关代码：

```java
// BrowserManager.java
private void configureBrowser() throws InterruptedException {
    this.resolvedProfile = EdgeProfileResolver.resolve(originalUserDataDir);
    this.currentUserDataDir = resolvedProfile.userDataDir();
    this.isFirstRun = resolvedProfile.isFirstRun();

    try {
        startEdgeDriver(buildEdgeOptions(currentUserDataDir));
        System.out.println("   [配置] 浏览器已启动(配置: " + EDGE_PROFILE + ")");
    } catch (WebDriverException e) {
        System.err.println("❌ 浏览器启动失败");
        throw e;
    }
}
```

### 3.2 Edge 启动配置

```java
// BrowserManager.java
private EdgeOptions buildEdgeOptions(String userDataDir) {
    EdgeOptions options = new EdgeOptions();

    // 反自动化检测
    options.addArguments("--disable-blink-features=AutomationControlled");
    options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
    options.addArguments("--disable-infobars");

    // 窗口设置
    options.addArguments("--start-maximized");
    options.addArguments("--remote-allow-origins=*");

    // 跳过 Edge 133+ AppCompat 层自动重启动
    options.addArguments(EDGE_SKIP_COMPAT_LAYER_RELAUNCH_ARG);

    // 默认启用 --no-sandbox（与 v1.0.0 行为一致）
    options.addArguments("--no-sandbox");
    options.addArguments("--disable-dev-shm-usage");

    // 用户配置目录
    options.addArguments("--user-data-dir=" + userDataDir);
    options.addArguments("--profile-directory=" + EDGE_PROFILE);

    return options;
}
```

`--no-sandbox` 默认启用，直接绕过沙箱限制，不再需要回退重试。

#### 3.2.1 反自动化检测

教务系统可能通过 `navigator.webdriver`、`--enable-automation` 启动参数、窗口特征等方式检测 Selenium。配置如下：

```java
options.addArguments("--disable-blink-features=AutomationControlled");
options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
options.addArguments("--disable-infobars");
options.addArguments("--start-maximized");
```

- `--disable-blink-features=AutomationControlled`：移除 `AutomationControlled` 特性标记；
- `excludeSwitches: enable-automation`：隐藏“Chrome 正受到自动测试软件的控制”信息栏；
- `--start-maximized`：模拟正常用户窗口大小。

#### 3.2.2 用户数据目录复用

```java
// BrowserManager.java
private String loadUserDataDir() {
    String username = System.getProperty("user.name");
    System.out.println("👲 当前系统用户名: " + username);

    // Windows路径，注意双反斜杠
    return String.format("C:\\Users\\%s\\AppData\\Local\\Microsoft\\Edge\\User Data", username);
}
```

- 通过 `user-data-dir` 参数指向 Edge 默认用户数据目录；
- 通过 `profile-directory=Default` 指定使用默认配置文件；
- Cookie、LocalStorage、登录 Session 都会被复用，从而跳过登录/验证码。

#### 3.2.3 非 ASCII 用户名的持久化 ASCII 目录方案

Windows 下 Chromium/Edge 对包含非 ASCII 字符的 `user-data-dir` 路径存在兼容性缺陷。当用户名为中文时，默认用户数据目录形如：

```
C:\Users\我的用户名\AppData\Local\Microsoft\Edge\User Data
```

启动 Edge 时，WebDriver 可能无法在该中文路径下正常创建 DevTools 会话，抛出：

```
session not created: DevToolsActivePort file doesn't exist
```

**旧版尝试**：将原配置中的 `Local State` 与 `Default` 复制到 ASCII 临时目录，但 `Default/Cookies` 等文件被 Edge 独占锁定，复制失败率极高。

**最终方案**：不复制文件，而是将 `user-data-dir` 重定向到一个固定的纯 ASCII 持久化目录（默认 `C:\Users\Public\Course-Evaluation-AutoFiller-Edge-Profile`）。Edge 在此独立目录下自动初始化全新 profile，用户首次手动登录教务系统后，登录态（Cookie）持久保留在该目录中，后续运行直接使用。

该工作由 `EdgeProfileResolver` 完成：

```java
// EdgeProfileResolver.java
public static ResolvedProfile resolve(String originalUserDataDir) {
    if (isOriginalAscii || !ENABLE_ASCII_PROFILE_REDIRECT) {
        return new ResolvedProfile(originalUserDataDir, false, false);
    }

    Path persistentDir = Path.of(PERSISTENT_ASCII_PROFILE_DIR);
    boolean isFirstRun = !Files.exists(persistentDir.resolve(EDGE_PROFILE));

    // 并发保护：检查 SingletonLock
    if (Files.exists(persistentDir.resolve("SingletonLock"))) {
        throw new IllegalStateException("持久化配置目录已被占用");
    }

    // 确保目录可写
    PathUtils.ensureWritableAsciiDirectory(persistentDir);

    return new ResolvedProfile(persistentDir.toString(), true, isFirstRun);
}
```

关键点：
- 不复制任何文件，`EdgeProfileResolver` 只做路径选择；
- `ENABLE_ASCII_PROFILE_REDIRECT` 默认 `true`，中文用户名场景必须保持开启；仅在用户名全为 ASCII 字符的高级场景下才可将其设为 `false` 以直连默认 Edge 配置目录；
- 持久化 ASCII 目录默认 `C:\Users\Public\Course-Evaluation-AutoFiller-Edge-Profile`；
- 首次使用判断：检查 `Default` 子目录是否存在，决定登录轮询策略（首次 5 分钟等待，非首次快速检查）；
- 并发保护：检测 `SingletonLock` 文件，防止多个实例同时使用同一目录；
- `--no-sandbox` 默认启用，不再需要回退重试；
- 持久化目录始终不删除（登录态需保留）。

### 3.3 Selenium Manager 缓存路径检查

Selenium Manager 默认将驱动下载到用户主目录下的 `.cache/selenium`。若该路径包含非 ASCII 字符，驱动下载或解压阶段也可能失败。`SeleniumManagerCacheResolver` 在启动前检查环境变量 `SE_CACHE_PATH`：

- 若未设置且用户主目录含非 ASCII 字符，输出警告并建议设置为 `C:\ProgramData\SeleniumCache`；
- 若已设置但含非 ASCII 字符，同样提示改为 ASCII 路径；
- 若已设置为 ASCII 路径，输出确认信息。

注意：Java 运行时无法可靠修改当前进程环境变量供 Selenium Manager 读取，因此只能提醒用户手动设置。

### 3.4 进程清理

Phase 1 将进程清理逻辑抽取到独立的 `ProcessCleaner` 工具类，统一封装 `taskkill` 调用，并等待执行结果：

```java
// ProcessCleaner.java
private static boolean runTaskkill(String... args) {
    Process process = new ProcessBuilder(command)
            .redirectErrorStream(true)
            .start();
    boolean finished = process.waitFor(KILL_TIMEOUT_SECONDS, TimeUnit.SECONDS);

    // 以 GBK 解码子进程输出，通过 UTF-8 控制台打印，避免乱码
    try (var reader = new BufferedReader(
            new InputStreamReader(process.getInputStream(), "GBK"))) {
        String line;
        while ((line = reader.readLine()) != null) {
            System.out.println("   [系统] " + line.trim());
        }
    }
    ...
}
```

- 不使用 `inheritIO()`，改为手动捕获子进程输出并以 GBK 解码后通过 UTF-8 System.out 打印，避免乱码；
- 支持按进程名、PID、命令行标记、父 PID 定向结束进程，避免全局限杀无关 Edge/WebDriver；
- `/F`：强制结束；`/IM`：按镜像名匹配。

启动时：只清理上一轮残留的孤儿 `msedgedriver.exe`，不杀用户现有 Edge 窗口（持久化方案不需要占用原始 user-data-dir）。

退出时由 `BrowserManager.cleanup(boolean)` 控制：
- 始终结束本次 JVM 产生的 `msedgedriver.exe`（通过父 PID 匹配）；
- 仅当 `AUTO_CLOSE_BROWSER = true` 时才结束使用本次 `user-data-dir` 的 `msedge.exe`；
- 持久化 ASCII 配置目录始终不删除（登录态需保留）。

---

## 4. 登录态与页面验证

### 4.1 登录态复用原理

传统 Selenium 脚本每次运行都需要重新输入账号密码甚至验证码。本项目通过复用 Edge 用户数据目录来保持登录态：

```java
// BrowserManager.java
options.addArguments("--user-data-dir=" + currentUserDataDir);
options.addArguments("--profile-directory=" + EDGE_PROFILE);
```

关键点：
1. 若用户名不含非 ASCII 字符，`ENABLE_ASCII_PROFILE_REDIRECT` 设为 `false` 时可直连用户日常 Edge 的 `User Data\Default` 目录中的登录态；
2. 若用户名含非 ASCII 字符，`ENABLE_ASCII_PROFILE_REDIRECT` 默认 `true`，user-data-dir 会重定向到持久化 ASCII 目录（`C:\Users\Public\Course-Evaluation-AutoFiller-Edge-Profile`），Edge 以全新状态启动；中文用户名场景必须保持该开关为 `true`；
3. 首次使用 ASCII 目录时需在打开的 Edge 窗口中手动登录一次教务系统，登录态（Cookie）保存在持久化目录中；
4. 后续运行直接使用已保存的登录态，无需再次登录。

### 4.2 登录验证策略

进入首页后，通过轮询检测登录状态（`waitForLogin()` 替代了旧版单次检查的 `verifyLoginStatus()`）：

```java
// BrowserManager.java
public boolean waitForLogin() {
    int maxAttempts = isFirstRun ? LOGIN_POLL_MAX_FIRST_RUN_ATTEMPTS : LOGIN_POLL_MAX_FAST_ATTEMPTS;

    for (int attempt = 1; attempt <= maxAttempts; attempt++) {
        if (quickCheckLogin()) {
            return true;
        }
        Thread.sleep(LOGIN_POLL_INTERVAL_SECONDS * 1000);
    }
    // 超时 ...
}
```

轮询策略根据是否首次使用持久化 ASCII 目录而分化：
- **首次运行**：轮询最多 60 次 x 5 秒 = 5 分钟，等待用户手动完成登录；
- **非首次运行**：轮询最多 10 次 x 5 秒 = 50 秒，快速验证已有登录态。

`quickCheckLogin()` 将隐式等待临时设为 `Duration.ZERO`，只检查当前 DOM 状态不阻塞，避免每次轮询都等待 5 秒。

`SystemConfig.LOGIN_SUCCESS_INDICATORS` 包含 5 种备用方案：

```java
public static final String[] LOGIN_SUCCESS_INDICATORS = {
    "//*[@id='navAccountLink']",
    "//a[contains(normalize-space(.), '评价')]",
    "//a[contains(normalize-space(.), '选课')]",
    "//a[contains(normalize-space(.), '成绩')]",
    "//a[contains(normalize-space(.), '注销')]"
};
```

任一元素可见即认为已登录。若全部失败，则进一步检测是否在登录页：

```java
public static final String[] LOGIN_PAGE_INDICATORS = {
    "//input[@id='username']",
    "//input[@type='password']",
    "//button[contains(text(),'登录')]"
};
```

### 4.3 页面跳转验证

页面跳转后，使用 **URL 特征 + DOM 元素** 双重验证：

```java
// NavigationService.java:87-98
private void waitForEvaluationPageLoad() {
    // 方式1：检查URL特征
    boolean urlMatched = tryWaitForUrl();

    // 方式2：检查页面特征元素
    if (!urlMatched) {
        System.out.println("⚠ URL未包含预期关键字，尝试检测DOM元素...");
        tryWaitForPageElements();
    }
}
```

URL 验证：

```java
// NavigationService.java:103-115
private boolean tryWaitForUrl() {
    try {
        wait.until(driver -> {
            String currentUrl = driver.getCurrentUrl().toLowerCase();
            return Arrays.stream(EVALUATION_URL_KEYWORDS)
                    .anyMatch(currentUrl::contains);
        });
        System.out.println("✓ 检测到URL变化");
        return true;
    } catch (TimeoutException e) {
        return false;
    }
}
```

DOM 验证：

```java
// NavigationService.java:120-133
private void tryWaitForPageElements() {
    for (String xpath : EVALUATION_PAGE_INDICATORS) {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath)));
            System.out.println("✓ 检测到页面特征元素");
            return;
        } catch (TimeoutException e) {
            continue;
        }
    }
    throw new TimeoutException("页面加载超时，未检测到预期元素");
}
```

---

## 5. 元素定位策略

### 5.1 多 XPath 备用方案

教务系统元素 ID 可能动态生成，文本也可能带多余空格。本项目为每个关键元素准备多个 XPath，按优先级逐个尝试，直到成功。

示例：教学质量评价菜单入口

```java
// SystemConfig.java:71-77
public static final String[] XPATH_EVALUATION_MENU = {
    "//*[@id='navItem_app_evaluateOnline']/a/div[2]/div",  // 精确ID路径
    "//*[@id='navItem_app_evaluateOnline']//a",            // ID通配
    "//a[contains(normalize-space(.), '教学质量评价')]",     // 文本匹配（处理空格）
    "//a[contains(text(), '教学质量评价')]",                // 文本匹配（标准）
    "//a[contains(@href, 'evaluateOnline')]"              // href特征
};
```

使用方式：

```java
// NavigationService.java:66-82
private WebElement findEvaluationMenu() {
    for (String xpath : XPATH_EVALUATION_MENU) {
        try {
            WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(xpath))
            );
            System.out.println("   [成功] 使用XPath: " + xpath);
            return element;
        } catch (TimeoutException e) {
            System.out.println("   [跳过] XPath无效: " + xpath);
        }
    }
    throw new TimeoutException("所有XPath方案均失败，未找到评价菜单");
}
```

### 5.2 normalize-space 与 contains 技巧

页面文本经常夹杂换行和空格：

```html
<a href="...">
    教学质量评价
</a>
```

直接使用 `contains(text(), '教学质量评价')` 可能失败，因为 `text()` 只匹配直接文本节点。使用 `normalize-space(.)` 可将元素内所有文本规范化：

```java
"//a[contains(normalize-space(.), '教学质量评价')]"
```

`normalize-space(.)` 的作用：
- 移除首尾空白；
- 将内部多个连续空白（空格、换行、制表符）合并为一个空格；
- 匹配元素下所有子节点的合并文本。

### 5.3 相对 XPath 与作用域搜索

定位到表格行后，在行内继续搜索按钮，避免使用绝对路径：

```java
// DataExtractor.java:198-219
private WebElement extractEvalButton(WebElement row) {
    try {
        // 先定位第6列（按钮列）
        WebElement buttonCell = row.findElement(By.xpath(SystemConfig.XPATH_CELL_BUTTON));

        // 在按钮列内尝试多种XPath
        for (String xpath : SystemConfig.XPATH_EVAL_BUTTON) {
            try {
                return buttonCell.findElement(By.xpath(xpath));
            } catch (NoSuchElementException e) {
                continue;
            }
        }
        ...
    } ...
}
```

注意：
- `row.findElement(By.xpath(xpath))` 中，若 `xpath` 以 `.//` 开头，表示从当前元素内部搜索；
- 若以 `//` 开头，会从整个文档搜索，容易误匹配。

---

## 6. 等待策略

### 6.1 隐式等待与显式等待的配合

源码中同时配置了隐式等待和显式等待：

```java
// BrowserManager.java:122-123
// 设置等待策略
driver.manage().timeouts().implicitlyWait(IMPLICIT_WAIT_TIMEOUT); // 5秒
this.wait = new WebDriverWait(driver, EXPLICIT_WAIT_TIMEOUT);       // 10秒
```

| 类型 | 配置 | 作用 |
|---|---|---|
| 隐式等待 | 5 秒 | 全局兜底：调用 `findElement`/`findElements` 时，元素未立即出现则轮询最多 5 秒 |
| 显式等待 | 10 秒 | 针对特定条件精确等待，如元素可点击、URL 包含关键字 |

注意事项：
- 隐式等待会延长显式等待的总耗时（因为 `WebDriverWait` 内部轮询时，每次 `findElement` 都可能被隐式等待阻塞）；
- 最佳实践是只使用显式等待；本项目保留隐式等待作为“全局兜底”，在简化代码的同时需注意总超时可能达到约 15 秒。

### 6.2 WebDriverWait + ExpectedConditions

显式等待是核心等待机制：

```java
// 等待元素可点击
WebElement element = wait.until(
    ExpectedConditions.elementToBeClickable(By.xpath(xpath))
);

// 等待元素存在
wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath)));
```

特点：
- 默认每 500ms 轮询一次；
- 条件满足立即返回；
- 超时后抛出 `TimeoutException`。

### 6.3 URL 与 DOM 双重等待

等待页面跳转时，优先检测 URL，失败再检测 DOM：

```java
// FormFiller.java:182-201
private void waitForReturnToList() {
    try {
        // 等待URL变化（从 evaluateResponse 返回到 evaluate）
        wait.until(driver -> {
            String currentUrl = driver.getCurrentUrl().toLowerCase();
            return currentUrl.contains("evaluate") &&
                   !currentUrl.contains("evaluateresponse");
        });

        // 等待列表表格出现
        wait.until(ExpectedConditions.presenceOfElementLocated(
            By.xpath(XPATH_EVALUATION_TABLE[0])
        ));
    } catch (Exception e) {
        System.err.println("   ⚠ 等待返回列表页超时，继续执行");
    }
}
```

---

## 7. 数据提取与模型

### 7.1 空列表/完成状态检测

v1.0.0 引入 `isAllCompleted()` 方法在表格定位前做前置 XPath 文本扫描，如检测到”太棒了”等完成提示则直接返回空列表。但这一前置门禁设计存在缺陷：课程列表页的 `#Questionnaire` 容器内可能有隐藏的模板元素（如 `systemNotice` div 或含”太棒了”文本的 h3），且 `isDisplayed()` 对 `opacity:0`、屏幕外定位等 CSS 隐藏方式不可靠，导致误判。

Phase 2 修复（v1.0.1）：删除前置 `isAllCompleted()` 预检查，回归 v0.3 的数据驱动方式——先定位表格，表格存在且有数据行即有待评价课程，表格为空才认为完成。XPath 从 5 个松散的缩减为 2 个严格的：

```java
// SystemConfig.java
public static final String[] XPATH_ALL_COMPLETED_INDICATORS = {
    "//*[@id='Questionnaire']//div[contains(@class, 'systemNotice')]//h3[contains(., '太棒了')]",
    "//*[@id='Questionnaire']//div[contains(@class, 'systemNotice')]//p[contains(., '完成了目前所有的问卷')]"
};
```

每个 XPath 同时要求三个条件：`#Questionnaire` 作用域 + `systemNotice` 容器 + 完成态专属文本。`isAllCompleted()` 仅在表格定位失败后才作为兜底检测执行（在 catch 块中），正常流程中不会被调用。

### 7.2 表格解析

表格结构为 6 列：序号 | 任课单位 | 课程-教师 | 学分 | 周次 | 按钮。

```java
// DataExtractor.java:150-181
private CourseEvaluation parseRow(WebElement row, int rowNumber) {
    // 提取序号（第1列）
    String index = extractCellText(row, SystemConfig.XPATH_CELL_INDEX, String.valueOf(rowNumber));

    // 提取任课单位（第2列）
    String department = extractCellText(row, SystemConfig.XPATH_CELL_DEPARTMENT, "未知单位");

    // 提取课程和教师（第3列，格式："课程 - 教师"）
    String courseTeacherText = extractCellText(row, SystemConfig.XPATH_CELL_COURSE_TEACHER, "");
    String[] parts = courseTeacherText.split(" - ");
    String courseName = parts.length > 0 ? parts[0].trim() : "未知课程";
    String teacherName = parts.length > 1 ? parts[1].trim() : "未知教师";

    // 提取学分（第4列）
    String credits = extractCellText(row, SystemConfig.XPATH_CELL_CREDITS, "0.00");

    // 提取周次（第5列）
    String weeks = extractCellText(row, SystemConfig.XPATH_CELL_WEEKS, "未知");

    // 提取评价按钮（第6列）
    WebElement evalButton = extractEvalButton(row);

    return new CourseEvaluation(index, department, courseName, teacherName, credits, weeks, evalButton);
}
```

### 7.3 CourseEvaluation Record

```java
// CourseEvaluation.java:23-31
public record CourseEvaluation(
    String index,
    String department,
    String courseName,
    String teacherName,
    String credits,
    String weeks,
    WebElement evalButton
) {
```

使用 `record` 的优势：
- 自动生成构造函数、`equals()`、`hashCode()`、`toString()`；
- 字段默认 `private final`，不可变；
- 适合作为表格行数据的不可变模型。

附加方法：

```java
// CourseEvaluation.java:37-47
public boolean needsEvaluation() {
    return evalButton != null && evalButton.isDisplayed();
}

public String getFullInfo() {
    return String.format("[%s] %s - %s（%s学分，第%s周）",
        index, courseName, teacherName, credits, weeks);
}
```

---

## 8. 问卷自动填写

### 8.1 批量选择“非常满意”

问卷题目位于 `class="quota ltr"` 的单元格内，每个单元格内选项通过 `data-opt` 属性区分：

```java
// SystemConfig.java:174-181
public static final String XPATH_ALL_OPTION_CELLS = "//td[@class='quota ltr']";
public static final String XPATH_OPTION_VERY_SATISFIED = ".//a[@data-opt='1']";
```

填写逻辑：

```java
// FormFiller.java:85-122
private void fillAllQuestions() {
    // 查找所有选项单元格
    List<WebElement> optionCells = driver.findElements(By.xpath(XPATH_ALL_OPTION_CELLS));
    System.out.printf("   发现 %d 道题目%n", optionCells.size());

    int successCount = 0;
    for (int i = 0; i < optionCells.size(); i++) {
        WebElement cell = optionCells.get(i);
        try {
            // 在单元格内查找 data-opt="1" 的选项
            WebElement option = cell.findElement(By.xpath(XPATH_OPTION_VERY_SATISFIED));

            // 点击选项
            clickElement(option);
            successCount++;

            // 短暂延迟，让页面响应
            Thread.sleep(SHORT_DELAY);
        } catch (Exception e) {
            System.err.printf("   ⚠ 第 %d 题填写失败: %s%n", i + 1, e.getMessage());
        }
    }
    ...
}
```

`data-opt="1"` 对应“非常满意”，依次点击即可完成所有单选题。

### 8.2 评语填写

```java
// FormFiller.java:127-145
private void fillComment() {
    WebElement commentBox = wait.until(
        ExpectedConditions.presenceOfElementLocated(By.xpath(XPATH_COMMENT_TEXTAREA))
    );

    commentBox.clear();
    commentBox.sendKeys(DEFAULT_COMMENT);

    System.out.println("   ✓ 评语已填写: \"" + DEFAULT_COMMENT + "\"");
}
```

默认评语在 `SystemConfig` 中配置：

```java
public static final String DEFAULT_COMMENT = "无";
```

### 8.3 提交按钮禁用处理

提交按钮初始可能带有 `disabled="disabled"`，需所有题目填写完成才启用。若启用逻辑不可靠，可通过 JavaScript 强制移除禁用属性：

```java
// FormFiller.java:150-177
private void submitQuestionnaire() {
    WebElement submitButton = wait.until(
        ExpectedConditions.presenceOfElementLocated(By.xpath(XPATH_SUBMIT_BUTTON))
    );

    // 检查按钮是否可用（可能有disabled属性）
    String disabled = submitButton.getAttribute("disabled");
    if (disabled != null && !disabled.isEmpty()) {
        System.out.println("   [提示] 按钮初始为禁用状态，尝试移除disabled属性...");
        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].removeAttribute('disabled');", submitButton
        );
    }

    // 点击提交按钮
    clickElement(submitButton);
}
```

### 8.4 JavaScript 备用点击

当元素被遮挡或普通点击失败时，使用 `JavascriptExecutor` 执行原生点击：

```java
// FormFiller.java:206-219
private void clickElement(WebElement element) {
    try {
        element.click();
    } catch (Exception e) {
        // 如果普通点击失败，尝试JavaScript点击
        try {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        } catch (Exception jsError) {
            throw new RuntimeException("元素点击失败", jsError);
        }
    }
}
```

---

## 9. 稳定性与错误恢复

### 9.1 Stale Element 重定位

DOM 刷新后，之前获取的 `WebElement` 引用会失效，抛出 `StaleElementReferenceException`。本项目每次循环都重新提取列表，并根据业务信息（课程名、教师名）重新定位按钮：

```java
// AutoEvaluationMain.java:143-180
while (totalAttempts < MAX_ATTEMPTS) {
    totalAttempts++;

    // 重新检查待评价列表
    List<CourseEvaluation> courses = dataExtractor.extractPendingCourses();
    ...

    // 重新获取按钮元素（避免 stale element）
    WebElement freshButton = refindEvalButton(course);
    ...
}
```

```java
// AutoEvaluationMain.java:213-241
private static WebElement refindEvalButton(CourseEvaluation course) {
    // 根据课程名称和教师名称定位所在行
    String rowXPath = String.format(
        "//tr[contains(., '%s') and contains(., '%s')]",
        course.courseName(),
        course.teacherName()
    );

    WebElement row = wait.until(
        ExpectedConditions.presenceOfElementLocated(By.xpath(rowXPath))
    );

    // 在行内查找评价按钮
    for (String buttonXPath : SystemConfig.XPATH_EVAL_BUTTON) {
        try {
            return row.findElement(By.xpath(buttonXPath));
        } catch (Exception e) {
            continue;
        }
    }
    return null;
}
```

核心思路：**基于业务信息重新定位，而不是持有跨页面刷新的 WebElement 引用。**

### 9.2 单课程失败恢复

某门课程评价失败后，不应中断整个流程：

```java
// AutoEvaluationMain.java:162-188
try {
    // 重新获取按钮元素（避免 stale element）
    WebElement freshButton = refindEvalButton(course);
    ...

    // 填写问卷
    evaluateSingleCourse(freshButton, course);
    successCount++;

} catch (Exception e) {
    failedCount++;
    System.err.printf("❌ 失败: %s%n", e.getMessage());
    System.err.println("   继续处理下一门课程...\n");

    // 尝试恢复
    recoverFromError();
}
```

恢复策略：

```java
// AutoEvaluationMain.java:246-258
private static void recoverFromError() {
    try {
        driver.navigate().back(); // 优先后退
        Thread.sleep(2000);
    } catch (Exception backError) {
        System.err.println("   ⚠ 无法返回列表页，尝试重新导航...");
        try {
            navigationService.navigateToEvaluationPage();
        } catch (Exception navError) {
            System.err.println("   ✗ 重新导航失败");
        }
    }
}
```

### 9.3 最大尝试次数

防止因异常导致死循环：

```java
// AutoEvaluationMain.java:141
final int MAX_ATTEMPTS = 100;

while (totalAttempts < MAX_ATTEMPTS) {
    totalAttempts++;
    // 主逻辑...
}
```

达到上限后强制退出并输出统计结果。

### 9.4 页面异常状态检测（Phase 2 新增）

当表格定位失败且非"全部完成"状态时，程序会扫描页面是否显示了已知的异常提示（如"当前不是评教时间"），若能识别则给出友好提示并正常退出，而非笼统报"列表解析失败"。

**配置**（SystemConfig.java）：

```java
public record PageErrorPattern(String xpath, String friendlyMessage) {}

public static final PageErrorPattern[] PAGE_ERROR_PATTERNS = {
    new PageErrorPattern(
        "//*[@id='contentArea' or @id='Questionnaire']//*[contains(., '当前不是评教时间')]",
        "当前不在评教时间内，请等待评教开放后再运行"
    ),
};
```

XPath 限定在页面主要容器内，避免全局误匹配；使用 `contains(., ...)` 能正确处理 `<span>` 等标签打断文本的情况。

**检测逻辑**（DataExtractor.java）：

```java
private String detectPageError() {
    if (SystemConfig.PAGE_ERROR_PATTERNS == null) return null;
    driver.manage().timeouts().implicitlyWait(Duration.ZERO);  // 临时关隐式等待
    try {
        for (var pattern : SystemConfig.PAGE_ERROR_PATTERNS) {
            if (!driver.findElements(By.xpath(pattern.xpath())).isEmpty()) {
                return pattern.friendlyMessage();
            }
        }
    } finally {
        driver.manage().timeouts().implicitlyWait(SystemConfig.IMPLICIT_WAIT_TIMEOUT);
    }
    return null;
}
```

使用 `findElements`（不等待）做即时检测，临时关闭隐式等待确保零延迟，finally 中恢复。

**系统级与课程级异常分离**（AutoEvaluationMain.java）：

- `batchEvaluate()` 新增 `interruptedByPageError` 标志位
- `extractPendingCourses()` 抛出的 RuntimeException 被外层 try-catch 捕获 → 设置标志 → break 退出循环（正常走 cleanup）
- 课程级失败（单门评价异常）仍走原有 inner catch → failedCount++ → recover → continue
- `printSummary()` 新增 `interrupted` 参数，区分"异常中断"和"正常完成"

---

## 10. 配置管理

### 10.1 SystemConfig 集中配置

`SystemConfig` 是一个 `final` 工具类，所有配置集中管理：

```java
// SystemConfig.java:16-21
public final class SystemConfig {
    private SystemConfig() {
        throw new UnsupportedOperationException("Utility class");
    }
    ...
}
```

配置分类：
- 系统路径：`EDGE_PROFILE`；
- 业务 URL：`TARGET_URL`；
- 等待时间：`EXPLICIT_WAIT_TIMEOUT`、`IMPLICIT_WAIT_TIMEOUT`、`INITIAL_LOAD_DELAY`；
- 登录检测：`LOGIN_SUCCESS_INDICATORS`、`LOGIN_PAGE_INDICATORS`；
- 导航 XPath：`XPATH_EVALUATION_MENU`、`EVALUATION_PAGE_INDICATORS` 等；
- 列表提取：`XPATH_EVALUATION_TABLE`、`XPATH_ALL_COMPLETED_INDICATORS`、`XPATH_EVAL_BUTTON` 等；
- 问卷填写：`XPATH_QUESTIONNAIRE_TABLE`、`XPATH_ALL_OPTION_CELLS`、`XPATH_OPTION_VERY_SATISFIED`、`XPATH_COMMENT_TEXTAREA`、`XPATH_SUBMIT_BUTTON`；
- 行为开关：`AUTO_CLOSE_BROWSER`、`ENABLE_ASCII_PROFILE_REDIRECT`、`DEFAULT_COMMENT`、`SHORT_DELAY`；

### 10.2 可调整项说明

| 配置项 | 说明 | 修改建议 |
|---|---|---|
| `TARGET_URL` | 教务系统首页 URL | 适配其他学校时需修改 |
| `DEFAULT_COMMENT` | 默认评语 | 可改为自定义评语 |
| `AUTO_CLOSE_BROWSER` | 结束后是否关闭浏览器 | 调试时设为 `false` |
| `ENABLE_ASCII_PROFILE_REDIRECT` | 是否将非 ASCII user-data-dir 重定向到持久化 ASCII 目录 | 中文用户名场景必须保持 `true` |
| `PERSISTENT_ASCII_PROFILE_DIR` | 持久化 ASCII 配置目录路径 | 默认 `C:\Users\Public\...`，有需要可改到其他盘 |
| `LOGIN_POLL_MAX_FIRST_RUN_ATTEMPTS` | 首次运行登录轮询最大次数（×5秒） | 默认 60 次 = 5 分钟 |
| `LOGIN_POLL_MAX_FAST_ATTEMPTS` | 非首次运行登录快速检查次数 | 默认 10 次 = 50 秒 |
| `EDGE_SKIP_COMPAT_LAYER_RELAUNCH_ARG` | Edge 133+ AppCompat 兼容性层跳过参数 | 保持默认即可 |
| `EXPLICIT_WAIT_TIMEOUT` | 显式等待超时 | 网络慢时适当增大 |
| 各 XPath 数组 | 元素定位备用方案 | 页面结构变化时维护 |

---

## 11. 打包与运行

### 11.1 Maven Shade 打包

`pom.xml` 中配置 `maven-shade-plugin`，在 `package` 阶段生成可执行 Fat JAR：

```xml
<plugin>
    <groupId>org.apache.maven.plugins</groupId>
    <artifactId>maven-shade-plugin</artifactId>
    <version>3.6.1</version>
    <executions>
        <execution>
            <phase>package</phase>
            <goals><goal>shade</goal></goals>
            <configuration>
                <transformers>
                    <transformer implementation="org.apache.maven.plugins.shade.resource.ManifestResourceTransformer">
                        <mainClass>com.github.existed_name.courseevaluationautofiller.AutoEvaluationMain</mainClass>
                    </transformer>
                </transformers>
            </configuration>
        </execution>
    </executions>
</plugin>
```

构建产物包含：
- 项目字节码；
- `selenium-java`（含 `selenium-edge-driver`、`selenium-manager` 等）及所有传递依赖；
- `slf4j-simple` 等日志门面依赖；
- 运行时首次启动会自动下载 `msedgedriver.exe` 到 Selenium Manager 缓存目录。

### 11.2 运行 Fat JAR

```bash
java -jar target/Course-Evaluation-AutoFillerV1.0-1.0.jar
```

运行前需确保：
1. 已安装 Java 21；
2. 已在 Edge 中登录教务系统；
3. Edge 未开启“关闭时清理浏览数据”；
4. 若 Windows 用户名为非 ASCII 字符，建议预先设置环境变量 `SE_CACHE_PATH=C:\ProgramData\SeleniumCache`（避免 Selenium Manager 默认缓存路径含中文导致驱动下载异常）。

### 11.3 Windows 控制台 UTF-8 处理

Windows 默认控制台编码为 GBK，直接输出中文会乱码。`AutoEvaluationMain.setEncoding()` 做了双重处理：

```java
// AutoEvaluationMain.java:77-90
private static void setEncoding(){
    if (System.getProperty("os.name").toLowerCase().contains("windows")) {
        try {
            // 1、强制将当前控制台输出代码页改为 65001 (UTF-8)
            new ProcessBuilder("cmd", "/c" , "chcp 65001"
            ).inheritIO().start().waitFor();

            // 2. 关键：强制重置 Java 的标准输出/错误流为 UTF-8
            System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
            System.setErr(new PrintStream(System.err, true, StandardCharsets.UTF_8));
        } catch (Exception ignored) {}
    }
}
```

- `chcp 65001`：修改 Windows 控制台代码页为 UTF-8；
- `PrintStream(..., StandardCharsets.UTF_8)`：重置 `System.out` / `System.err`，确保后续中文输出使用 UTF-8。

---

## 12. 调试与最佳实践

### 12.1 调试技巧

**保持浏览器开启**

```java
// SystemConfig.java:196
public static boolean AUTO_CLOSE_BROWSER = false; // 调试时设为 false
```

**打印页面信息**

```java
// NavigationService.java:195-200
private void printCurrentPageInfo() {
    System.out.println("┌─────────────────────────────────");
    System.out.println("│ 标题: " + driver.getTitle());
    System.out.println("│ URL:  " + driver.getCurrentUrl());
    System.out.println("└─────────────────────────────────");
}
```

**在浏览器 Console 中验证 XPath**

```javascript
$x("//a[contains(normalize-space(.), '教学质量评价')]")
```

### 12.2 XPath 编写原则

✅ **推荐**：
- 优先使用稳定的 ID 或 `class`；
- 使用 `normalize-space(.)` 处理文本空格；
- 提供多个备用 XPath；
- 使用相对路径（`.//`）限定搜索范围。

❌ **避免**：
- 使用绝对路径（如 `/html/body/div[1]/...`）；
- 依赖动态生成的 ID；
- 过度嵌套的层级定位。

### 12.3 异常处理原则

✅ **具体异常 + 友好提示 + 备用方案**

```java
try {
    element.click();
} catch (StaleElementReferenceException e) {
    element = refindElement(); // 重新定位
} catch (ElementNotInteractableException e) {
    jsClick(element);          // JavaScript 备用方案
}
```

❌ **避免捕获所有异常并沉默失败**

```java
try {
    element.click();
} catch (Exception e) {
    // 什么都不做
}
```

---

## 13. 常见坑点

### 13.1 用户数据目录路径错误

```java
// ❌ 错误：单反斜杠（Java 转义问题）
"C:\Users\...\Edge\User Data"

// ✅ 正确：双反斜杠
"C:\\Users\\...\\Edge\\User Data"
```

### 13.2 隐式等待与显式等待叠加

本项目源码同时设置了两种等待，总有效超时可能接近两者之和：

```java
// BrowserManager.java:122-123
driver.manage().timeouts().implicitlyWait(IMPLICIT_WAIT_TIMEOUT); // 5秒
this.wait = new WebDriverWait(driver, EXPLICIT_WAIT_TIMEOUT);     // 10秒
```

- 隐式等待作为全局兜底；
- 显式等待用于关键条件；
- 若追求精确控制，可移除隐式等待，全部改用显式等待。

### 13.3 忘记关闭 Edge 导致用户数据目录被占用

若用户已在正常 Edge 中打开教务系统，Selenium 可能因 session 冲突无法正常操作。本项目使用独立 user-data-dir（持久化 ASCII 目录或默认目录），不与用户正常 Edge 冲突。启动前只清理孤儿 `msedgedriver.exe`，不杀用户 Edge 窗口。

### 13.4 元素在 iframe 内

若未来页面将问卷放入 iframe，需要先切换：

```java
driver.switchTo().frame("iframeName");
driver.findElement(By.id("element"));
driver.switchTo().defaultContent(); // 切回主文档
```

当前教务系统未使用 iframe，此坑点作为扩展提示。

---

## 14. 总结

本项目通过以下技术方案实现了稳定、高效的自动化评教：

1. **零配置分发**：Selenium Manager 自动管理 `msedgedriver.exe`，无需内嵌二进制；
2. **登录保持**：复用 Edge 用户数据目录，中文用户名下通过持久化 ASCII 目录绕过路径兼容性缺陷；
3. **浏览器适配**：Edge 反检测配置 + `ProcessCleaner` 精准进程清理（按 user-data-dir / 父 PID）+ `--edge-skip-compat-layer-relaunch` + `--no-sandbox` 默认启用 + 持久化 ASCII 目录方案；
4. **元素定位**：多 XPath 备用 + `normalize-space` + 文本/属性组合定位，适应动态页面；
5. **等待策略**：隐式等待兜底 + 显式等待精确控制，配合 URL/DOM 双重验证；
6. **数据模型**：Java 21 `record` 简化不可变课程信息模型；
7. **稳定性**：Stale Element 重定位、数据驱动的完成状态检测（先定位表格，失败后才 XPath 兜底）、页面异常状态识别（非评教时间等）、系统级/课程级异常分离、单课程失败恢复、最大尝试次数；
8. **表单填写**：批量点击 `data-opt="1"` + JS 移除 `disabled` + JS 备用点击。

核心思想：**防御式编程 + 多重保险 + 友好降级**。
