# CLAUDE.md

本文件由 `/init` 命令生成, 为 Claude Code (claude.ai/code) 操作本仓库时提供指导。

## 项目概览

一个仅在 Windows 上运行的 Java 21 桌面自动化工具，使用 Selenium WebDriver 自动填写西南科技大学教务系统（`matrix.dean.swust.edu.cn`）中的“教学质量评价”问卷。程序会启动 Microsoft Edge，复用用户已有的登录态，导航到评价列表页，然后对每门待评价课程自动勾选“非常满意”并填写默认评语。

- **构建工具**：Maven（单模块项目）
- **主类**：`com.github.existed_name.courseevaluationautofiller.AutoEvaluationMain`
- **JDK**：Java 21（`maven.compiler.source` / `target` = 21）
- **Selenium**：4.40.0
- **浏览器**：Microsoft Edge
- **测试**：无
- **打包方式**：Maven Shade Plugin 生成可执行 Fat JAR

## 常用命令

构建并打包：

```bash
mvn clean package
```

运行打包好的 JAR：

```bash
java -jar target/Course-Evaluation-AutoFillerV1.0-1.0.jar
```

仅编译：

```bash
mvn compile
```

## 高层架构

### 入口与主流程

`AutoEvaluationMain` 是唯一入口，按固定的四个阶段执行：

1. **环境初始化**（`initializeEnvironment`）——清理孤儿 `msedgedriver.exe`、检查 Selenium Manager 缓存路径、将非 ASCII 用户数据目录重定向到持久化 ASCII 目录、使用 Selenium Manager 自动发现/下载驱动、启动浏览器并轮询等待登录。`ENABLE_ASCII_PROFILE_REDIRECT` 默认 `true`，仅在纯 ASCII 用户名的特殊高级场景下可关闭。
2. **导航到评价页**（`navigateToEvaluationPage`）——点击“教学质量评价”菜单并等待评价列表页加载完成。
3. **批量评价**（`batchEvaluate`）——循环提取待评价课程列表，逐个进入问卷、填写、提交并返回列表，直到列表为空或达到最大尝试次数 100 次。
4. **总结与清理**——输出成功/失败数量，使用 `ProcessCleaner` 按父 PID 结束 `msedgedriver.exe`，根据配置决定是否关闭浏览器及对应 Edge 进程（持久化目录保留，不删除）。

### 核心组件

- **`config.SystemConfig`**——所有配置集中在此：目标 URL、等待超时时间、全部 XPath 表达式（以 `String[]` 形式提供多备用方案）、功能开关（`AUTO_CLOSE_BROWSER`、`ENABLE_ASCII_PROFILE_REDIRECT`）以及 `DEFAULT_COMMENT` 默认评语。
- **`core.BrowserManager`**——浏览器生命周期管理。它硬编码了 Windows Edge 用户数据目录 `C:\Users\<user.name>\AppData\Local\Microsoft\Edge\User Data` 和配置项 `Default`，以复用 Cookie 和登录态；使用 Selenium Manager 自动发现/下载 `msedgedriver.exe`，不再内嵌驱动；当用户数据目录包含非 ASCII 字符时，通过 `EdgeProfileResolver` 将 `user-data-dir` 重定向到持久化 ASCII 目录（不复制文件）；退出时结束本次 JVM 产生的 `msedgedriver.exe`（按父 PID），仅当 `AUTO_CLOSE_BROWSER=true` 时才关闭浏览器并结束对应 Edge 进程，持久化目录始终保留。
- **`core.EdgeProfileResolver`**——处理中文用户名导致的非 ASCII 路径问题：当用户名含中文时，将 `--user-data-dir` 重定向到持久化 ASCII 目录（`C:\Users\Public\Course-Evaluation-AutoFiller-Edge-Profile`），而非复制 profile。包含并发保护（SingletonLock 检测）。首次使用需手动登录一次，之后登录态持久保留。
- **`core.util.PathUtils`**——ASCII 路径判断、目录可写性检测等通用路径工具。
- **`core.SeleniumManagerCacheResolver`**——启动前检查 `SE_CACHE_PATH` 环境变量，若默认缓存路径可能含非 ASCII 字符则输出警告与设置建议。
- **`core.ProcessCleaner`**——封装 Windows `taskkill`，支持按进程名、PID、命令行标记、父 PID 结束进程，避免全局限杀无关 Edge/WebDriver。
- **`core.NavigationService`**——负责页面跳转。使用 `WebDriverWait` 配合多套 XPath / URL 检查，确认页面确实已完成跳转。
- **`core.DataExtractor`**——解析评价列表表格，生成 `CourseEvaluation` 记录。在查找表格之前，会先检测“全部完成”提示（“太棒了”），若检测到则直接返回空列表。
- **`core.FormFiller`**——填写单个问卷：点击每个 `data-opt="1"` 选项、在 `#CourseComment` 中填入默认评语、必要时通过 JavaScript 移除 `#postTrigger` 的 `disabled` 属性后提交，并等待返回列表页。
- **`model.CourseEvaluation`**——Java `record`，表示表格中的一行数据（序号、任课单位、课程名、教师名、学分、周次、评价按钮）。

### 关键设计模式

- **多 XPath 备用方案**：每个页面元素在 `SystemConfig` 中都有若干 XPath 变体，代码会依次尝试直到成功。
- **复用登录态而非重新登录**：工具本身不处理登录流程，而是依赖用户已在常规 Edge 配置文件中完成登录。
- **避免 Stale Element**：主循环每次都会重新提取课程列表，并根据课程名和教师名重新定位“网上评价”按钮，而不是持有跨页面刷新的 `WebElement` 引用。
- **错误恢复**：单门课程评价失败会被捕获并计数，随后通过 `driver.navigate().back()` 或重新导航回评价页，使循环继续处理下一门课程。
- **驱动管理**：`msedgedriver.exe` 不再内嵌，改由 Selenium Manager 自动下载/缓存；首次运行时需要联网下载对应版本驱动。

## 自定义说明

- 若需适配其他学校，请修改 `SystemConfig.TARGET_URL` 以及其中的 XPath / URL 特征常量。
- 修改默认评语请编辑 `SystemConfig.DEFAULT_COMMENT`。
- 默认 `AUTO_CLOSE_BROWSER = false`，浏览器在结束后保持开启；调试时如需自动关闭，可将其设为 `true`。
- Edge 用户数据目录路径写死了 Windows 格式；若要在其他操作系统上运行，需修改 `BrowserManager.loadUserDataDir()`。
- 默认在非 ASCII 用户名场景下启用 ASCII 持久目录方案（`ENABLE_ASCII_PROFILE_REDIRECT = true`，默认路径 `C:\Users\Public\Course-Evaluation-AutoFiller-Edge-Profile`），仅在用户名全为 ASCII 字符的高级场景下才可将其设为 `false` 以直连默认 Edge 配置目录。首次使用 ASCII 目录需在打开的 Edge 窗口中手动登录一次教务系统，之后登录态持久保留。如需更改路径，修改 `SystemConfig.PERSISTENT_ASCII_PROFILE_DIR`。
- 若 Selenium Manager 首次下载驱动失败，请手动设置环境变量 `SE_CACHE_PATH=C:\ProgramData\SeleniumCache` 后再运行。

## 重要文件

- `pom.xml`——Maven 配置与 Shade 插件设置，指定了可执行 JAR 的主类。
- `docs/Tech-Details.md`——各项技术方案的详细说明（Selenium Manager、非 ASCII 路径重定向、XPath 备用、Stale Element 处理等）。
- `README.md` + `docs/Release-Notes.md`——面向用户的安装与使用说明。


