# CLAUDE.md

本文件为 Claude Code (claude.ai/code) 操作本仓库时提供指导。

## 项目概览

一个仅在 Windows 上运行的 Java 21 桌面自动化工具，使用 Selenium WebDriver 自动填写西南科技大学教务系统（`matrix.dean.swust.edu.cn`）中的“教学质量评价”问卷。程序会启动 Microsoft Edge，复用用户已有的登录态，导航到评价列表页，然后对每门待评价课程自动勾选“非常满意”并填写默认评语。

- **构建工具**：Maven（单模块项目）
- **主类**：`com.github.existed_name.course.evaluation.autofiller.AutoEvaluationMain`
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

1. **环境初始化**（`initializeEnvironment`）——结束已有的 Edge 进程、将 `src/main/resources` 中内嵌的 `msedgedriver.exe` 解压到临时目录、使用用户自己的 Edge 用户数据目录启动浏览器并验证登录状态。
2. **导航到评价页**（`navigateToEvaluationPage`）——点击“教学质量评价”菜单并等待评价列表页加载完成。
3. **批量评价**（`batchEvaluate`）——循环提取待评价课程列表，逐个进入问卷、填写、提交并返回列表，直到列表为空或达到最大尝试次数 100 次。
4. **总结与清理**——输出成功/失败数量，并根据配置决定是否关闭浏览器。

### 核心组件

- **`config.SystemConfig`**——所有配置集中在此：目标 URL、等待超时时间、全部 XPath 表达式（以 `String[]` 形式提供多备用方案）、功能开关（`AUTO_CLOSE_BROWSER`、`FORCE_KILL_EDGE_PROCESS`）以及 `DEFAULT_COMMENT` 默认评语。
- **`core.BrowserManager`**——浏览器生命周期管理。它硬编码了 Windows Edge 用户数据目录 `C:\Users\<user.name>\AppData\Local\Microsoft\Edge\User Data` 和配置项 `Default`，以复用 Cookie 和登录态；启动前还会执行 `taskkill /F /IM msedge.exe` 与 `msedgedriver.exe` 清理占用进程。
- **`core.NavigationService`**——负责页面跳转。使用 `WebDriverWait` 配合多套 XPath / URL 检查，确认页面确实已完成跳转。
- **`core.DataExtractor`**——解析评价列表表格，生成 `CourseEvaluation` 记录。在查找表格之前，会先检测“全部完成”提示（“太棒了”），若检测到则直接返回空列表。
- **`core.FormFiller`**——填写单个问卷：点击每个 `data-opt="1"` 选项、在 `#CourseComment` 中填入默认评语、必要时通过 JavaScript 移除 `#postTrigger` 的 `disabled` 属性后提交，并等待返回列表页。
- **`model.CourseEvaluation`**——Java `record`，表示表格中的一行数据（序号、任课单位、课程名、教师名、学分、周次、评价按钮）。

### 关键设计模式

- **多 XPath 备用方案**：每个页面元素在 `SystemConfig` 中都有若干 XPath 变体，代码会依次尝试直到成功。
- **复用登录态而非重新登录**：工具本身不处理登录流程，而是依赖用户已在常规 Edge 配置文件中完成登录。
- **避免 Stale Element**：主循环每次都会重新提取课程列表，并根据课程名和教师名重新定位“网上评价”按钮，而不是持有跨页面刷新的 `WebElement` 引用。
- **错误恢复**：单门课程评价失败会被捕获并计数，随后通过 `driver.navigate().back()` 或重新导航回评价页，使循环继续处理下一门课程。
- **驱动内嵌**：`msedgedriver.exe` 作为 classpath 资源打包，运行时被拷贝到临时文件，因此 JAR 包可独立运行。

## 自定义说明

- 若需适配其他学校，请修改 `SystemConfig.TARGET_URL` 以及其中的 XPath / URL 特征常量。
- 修改默认评语请编辑 `SystemConfig.DEFAULT_COMMENT`。
- 调试时可将 `SystemConfig.AUTO_CLOSE_BROWSER` 设为 `true`，让浏览器在结束后自动关闭；默认保持开启。
- Edge 用户数据目录路径写死了 Windows 格式；若要在其他操作系统上运行，需修改 `BrowserManager.loadUserDataDir()`。

## 重要文件

- `pom.xml`——Maven 配置与 Shade 插件设置，指定了可执行 JAR 的主类。
- `src/main/resources/msedgedriver.exe`——内嵌的 Edge WebDriver 二进制文件。
- `docs/Tech-Details.md`——各项技术方案的详细说明（登录态复用、XPath 备用、Stale Element 处理等）。
- `README.md`——面向用户的安装与使用说明。
