
# 计划：Course-Evaluation-AutoFiller 多阶段优化
* 该文档是 v1.0.1 的多阶段实施方案, 由 claude code Plan 制成, 尚有不足、后续优化

## 上下文

用户希望分阶段优化这个基于 Java + Selenium 的教务系统自动评教脚本。用户坚持通过真实教务系统进行人工测试，不接受 JUnit 自动化测试。优化需求集中在浏览器驱动管理、兼容性、退出清理、异常场景处理、浏览器支持扩展、输出编码和日志质量等方面。

用户要求：
- 先规划各阶段任务
- 逐个 Phase 实现
- 每个 Phase 完成后由用户 commit，再进入下一个 Phase
- 所有注释、日志、异常信息使用中文
- 职责分离、高内聚低耦合
- pom.xml 版本集中管理
- 不绕过用户直接 commit

## 关键决策

| 决策项 | 选择 |
|--------|------|
| 驱动管理 | 使用 Selenium 内置 Selenium Manager，删除内嵌 `msedgedriver.exe` |
| 浏览器支持 | Phase 1-3 先只优化 Edge；Phase 4 再抽象浏览器层支持 Chrome |
| 日志框架 | 引入 SLF4J + Logback，替换 70+ 处 `System.out.println` |
| 退出清理 | 退出时始终结束 `msedgedriver.exe`；仅当 `AUTO_CLOSE_BROWSER=true` 时结束 `msedge.exe` |

## 已列出的优化点

1. `Temp` 目录大量缓存 EdgeDriver（当前使用内嵌二进制，应改用 Maven 依赖管理）
2. Edge 浏览器出现 `--no-sandbox` 相关警告
3. 控制台提示找不到匹配驱动版本，需要切换到 Selenium Manager 依赖管理
4. 退出时需要清理后台 Edge/WebDriver 进程
5. 教学质量评价页面可能出现“当前不是评教时间”等未处理的提示内容
6. 目前仅支持 Edge，希望支持 Google Chrome
7. PowerShell 输出乱码（cmd 正常）
8. 评估 `System.out.println` 是否合适，需要更正式的日志框架

## 当前问题梳理

### 1. 驱动管理（影响最大）
- `BrowserManager.loadEdgeDriverPath()` 每次启动都把内嵌的 `msedgedriver.exe` 复制到 `%TEMP%` 的新随机文件，残留多份驱动。
- 内嵌驱动版本固定，用户 Edge 自动升级后容易版本不匹配。
- Selenium 4.40 自带 Selenium Manager，本可以自动下载/管理驱动，项目却额外内嵌二进制。
- `--no-sandbox` 警告与启动参数有关，可优化。

### 2. 退出时进程清理不足
- `FORCE_KILL_EDGE_PROCESS` 只在初始化时杀进程，退出时不清理。
- `AUTO_CLOSE_BROWSER = false` 时连 `driver.quit()` 都不调用，浏览器窗口和 `msedgedriver.exe` 可能残留。
- `taskkill` 调用后不等待、不检查结果。

### 3. 页面状态识别不完整
- 已处理：评价完成提示、空表格。
- 未处理：“当前不是评教时间”、系统维护、登录态中途失效、权限不足等。这些场景会被统一报错为“页面加载超时”或“列表解析失败”。

### 4. 仅支持 Edge
- 代码硬编码 `EdgeDriver`、`EdgeOptions`、Windows Edge 用户数据目录。
- 无 Chrome / ChromeDriver 支持。

### 5. 控制台编码与日志
- `setEncoding()` 只处理 cmd 的 `chcp 65001`，PowerShell 会全乱码。
- 项目已依赖 `slf4j-simple` 但代码里完全没使用，70 多处直接 `System.out/err.println`。
- jpackage 打包后双击运行，控制台代码页可能是 GBK，仍可能乱码。

## 分阶段实施计划

### Phase 1：驱动管理与退出清理 ✅ 已实现（v1.0.1）

**已实现**：
- 删除内嵌 `msedgedriver.exe`，改由 Selenium Manager 自动管理
- 退出清理（`msedgedriver.exe` 按父 PID 结束）
- 首次运行登录轮询（`waitForLogin`）
- `--no-sandbox` 默认启用

**test07 关键发现**：v1.0.0 正式版直连 `C:\Users\我的用户名\...\Edge\User Data`（中文路径）**正常工作**，"DevToolsActivePort 因中文路径失败"的假设从未被验证。

**尚未收尾**：`ENABLE_ASCII_PROFILE_REDIRECT` 仍为 `true`，`EdgeProfileResolver` / `PathUtils` / `SeleniumManagerCacheResolver` 等 ASCII 重定向相关代码尚未清理。

---

### Phase 1 收尾（建议下一步）

**目标**：验证并清理 ASCII 重定向相关代码，回退到直连用户默认 Edge 配置目录。

**Step 1：关开关测试（2 处改动，SystemConfig.java）**
1. `ENABLE_ASCII_PROFILE_REDIRECT` → `false`
2. 将非 ASCII 路径警告改为中性提醒（去掉"浏览器启动可能因中文路径失败"等已被证伪的提示）

**测试**：
```bash
mvn clean package
java -jar target/Course-Evaluation-AutoFillerV1.0-1.0.jar
```
预期：复用自己的 Edge 登录态，不弹登录页，直接进入评价流程。

**Step 2：若测试通过，清理无用代码**
- `EdgeProfileResolver` 中的重定向分支
- `PathUtils`
- `SeleniumManagerCacheResolver`
- `SystemConfig` 中 `PERSISTENT_ASCII_PROFILE_DIR`、`SELENIUM_MANAGER_CACHE_ENV_VAR` 等不再需要的常量
- 删除 `BrowserManager` 中对上述工具类的引用

**建议 commit**：
1. `config: 关闭 ASCII profile 重定向开关`
2. `refactor: 删除 ASCII 重定向相关无用代码`

---

### Phase 2：页面状态识别增强 ✅ 已实现（v1.0.1）

**目标**：优雅处理”当前不是评教时间”等非列表、非完成提示的页面状态。

**实际改动文件**（精简为 3 个，放弃了原计划的 PageState 枚举和 NavigationService 改动）：
- `src/main/java/.../config/SystemConfig.java`
- `src/main/java/.../core/DataExtractor.java`
- `src/main/java/.../AutoEvaluationMain.java`

**实际实现**（极简方案，无新文件/新类）：

1. **修复 TODO-01 Bug**（`isAllCompleted()` 在课程列表页误判为”全部完成”）：
   - 根因：`isAllCompleted()` 在表格定位前做前置门禁，XPath 过于宽松，`isDisplayed()` 对 CSS 隐藏方式不可靠
   - 修复：删除前置预检查，改为”先定位表格 → 失败后才用 XPath 兜底”（回归 v0.3 的数据驱动方式）
   - XPath 从 5 个收紧为 2 个严格 XPath（同时要求 `#Questionnaire` + `systemNotice` + 专属文本）

2. **新增页面异常状态检测**：
   - `PageErrorPattern` 嵌套 record（SystemConfig）：XPath + 友好提示
   - `PAGE_ERROR_PATTERNS` 数组：初版含”当前不是评教时间”
   - `detectPageError()`（DataExtractor）：用 `findElements` + 临时关隐式等待搜索已知异常文本
   - 检测到已知状态 → 抛 RuntimeException（含友好消息）→ batchEvaluate 捕获 → 标记中断 → break

3. **系统级/课程级异常分离**（AutoEvaluationMain）：
   - `interruptedByPageError` 标志位区分”系统级中断”和”课程级失败”
   - `printSummary()` 新增 `interrupted` 参数，区分输出

**测试记录**：
- test01（第 1 轮）：仅删 XPath 不够，bug 仍存在
- test02（第 2 轮）：删除前置预检查 + 收紧 XPath → 核心功能完整，成功评价 2 门课程 ✅

**建议 commit**：
1. `fix: 修复课程列表页误判为”全部完成”的 bug（TODO-01）`
2. `feat: 新增页面异常状态识别（非评教时间等）`

---

### Phase 3：日志框架迁移与编码修复

**目标**：用 SLF4J + Logback 替换 `System.out.println`，并修复 PowerShell 乱码。

**涉及文件**：
- `pom.xml`
- `src/main/java/.../AutoEvaluationMain.java`
- `src/main/java/.../core/BrowserManager.java`
- `src/main/java/.../core/NavigationService.java`
- `src/main/java/.../core/DataExtractor.java`
- `src/main/java/.../core/FormFiller.java`
- 新增 `src/main/resources/logback.xml`

**具体改动**：
1. `pom.xml`：
 - 移除 `slf4j-simple`。
 - 添加 `slf4j-api` + `logback-classic` + `logback-core`（版本集中管理）。
2. 新增 `src/main/resources/logback.xml`：
 - 控制台输出：UTF-8，可选 emoji。
 - 文件输出：`app.log`，UTF-8，按时间格式化。
3. 各业务类中新增 `private static final Logger logger = LoggerFactory.getLogger(...)`。
4. 将 70 多处 `System.out.println` / `System.err.println` 迁移为：
 - `logger.info(...)` — 普通进度
 - `logger.warn(...)` — 可恢复异常/跳过
 - `logger.error(...)` — 严重错误
5. 增强 `setEncoding()`：
 - 检测是否在 PowerShell 环境（通过 `PSModulePath` 环境变量）。
 - PowerShell：执行 `[Console]::OutputEncoding = UTF8` 和 `$OutputEncoding = UTF8`。
 - cmd：执行 `chcp 65001`。
 - 异常不再静默吞掉，打印提示。
6. `cleanup()` 中 `System.in.read()` 改为 `BufferedReader(new InputStreamReader(System.in, UTF-8))` 读取一行。
7. 可选：在 `SystemConfig` 增加 `USE_EMOJI` 开关，旧版 Windows 控制台可关闭 emoji。

**验证方式**：
- `mvn clean package` 成功。
- 在 cmd 运行：中文和 emoji 正常。
- 在 PowerShell 运行：中文正常（emoji 取决于字体）。
- 程序目录下生成 `app.log` 文件，内容可读。
- 真实教务系统运行完整流程，日志输出完整。

**建议 commit**：`refactor: 迁移到 SLF4J + Logback 并修复 PowerShell 编码`

---

### Phase 4（后续可选）：Chrome 浏览器支持

**目标**：在 Edge 优化完成的基础上，抽象浏览器层，支持 Google Chrome。

**涉及文件**：
- `src/main/java/.../config/SystemConfig.java`
- `src/main/java/.../core/BrowserManager.java`
- 新增 `src/main/java/.../core/BrowserType.java` 或相关工厂类

**具体改动**：
1. 新增 `BrowserType` 枚举：`EDGE`、`CHROME`。
2. `SystemConfig` 中增加 `BROWSER_TYPE` 配置和 Chrome 用户数据目录路径。
3. 重构 `BrowserManager`：
 - 提取浏览器配置接口/抽象。
 - 根据 `BROWSER_TYPE` 创建 `EdgeDriver` 或 `ChromeDriver`。
 - Selenium Manager 会自动处理对应驱动下载。
4. `pom.xml` 按需添加 `selenium-chrome-driver` 依赖。

**验证方式**：
- 配置 `BROWSER_TYPE = EDGE` 时，真实教务系统流程正常。
- 配置 `BROWSER_TYPE = CHROME` 时，使用 Chrome 能完成相同流程。

**建议 commit**：`feat: 支持 Google Chrome 浏览器`

## 说明

- 前三个阶段按顺序进行，每个阶段完成后由用户在真实教务系统验证并 commit。
- Phase 1 收尾可在 Phase 3 之前或之后进行，不影响主要流程。
- Phase 4 是可选增强，可在前三个阶段稳定后再做。
- 每个阶段内部若发现问题，可拆分成更小的 commit，但建议按阶段主题合并。









