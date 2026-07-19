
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

### Phase 1：驱动管理与退出清理 ✅ 返工中

**已实现并验证（v1.0.1 分支）**：
- 删除内嵌 `msedgedriver.exe`，改由 Selenium Manager 自动管理 ✅
- 退出清理（msedgedriver.exe 按父 PID 杀）✅
- 首次运行登录轮询（waitForLogin）✅

**test07 揭示的关键发现**：

v1.0.0 正式版直连 `C:\Users\春木秋水\...\Edge\User Data`（中文路径）**正常工作**。"DevToolsActivePort 因中文路径失败"的假设**从未被验证**，Phase 1 的 ASCII 重定向方案（`EdgeProfileResolver`、`PathUtils`、持久化目录）是在解决一个不存在的问题。

真正导致 test01-test06 启动问题的原因更可能是：Edge 144→150 升级 + 驱动从内嵌→Selenium Manager + 去掉默认 `--no-sandbox`。

---

#### 本轮改动：关掉 ASCII 重定向，回退直连

**目标**：和 v1.0.0 一样直连 `C:\Users\春木秋水\AppData\Local\Microsoft\Edge\User Data`，复用已有登录态。

**改动（2 处，仅 SystemConfig.java）**：

1. **`ENABLE_ASCII_PROFILE_REDIRECT`** → `false`
2. **修改非 ASCII 路径警告**：去掉"浏览器启动可能因中文路径失败"这类已被证伪的提示，改为中性提醒

**其他文件不动**：`EdgeProfileResolver`、`PathUtils`、`SeleniumManagerCacheResolver` 等先保留，测试通过后统一清理。

**测试**：

```bash
java -jar target/Course-Evaluation-AutoFillerV1.0-1.0.jar
```

预期：复用自己的 Edge 登录态 → 不弹登录页 → 直接进入评价流程。

**若测试不通过**：回退开关，重新排查。

**测试通过后**：commit + 删除无用代码（EdgeProfileResolver 重定向分支、PathUtils、SeleniumManagerCacheResolver 警告、SystemConfig 相关常量、PERSISTENT_ASCII_PROFILE_DIR 等）。

---

### Phase 2：页面状态识别增强

**目标**：优雅处理“当前不是评教时间”等非列表、非完成提示的页面状态。

**涉及文件**：
- `src/main/java/.../config/SystemConfig.java`
- `src/main/java/.../core/DataExtractor.java`
- `src/main/java/.../core/NavigationService.java`
- `src/main/java/.../AutoEvaluationMain.java`
- 新增 `src/main/java/.../model/PageState.java`（枚举）

**具体改动**：
1. 新增 `PageState` 枚举：
 - `ALL_COMPLETED`（全部完成）
 - `PENDING_LIST_AVAILABLE`（有待评价列表）
 - `NOT_EVALUATION_TIME`（当前不是评教时间）
 - `LOGIN_REQUIRED`（需要登录）
 - `SYSTEM_MAINTENANCE`（系统维护）
 - `UNKNOWN_ERROR`（未知错误）
2. 在 `SystemConfig` 中新增各类页面状态的 XPath/文本特征数组。
3. 在 `DataExtractor` 中：
 - 新增 `detectPageState()` 方法，在定位表格前统一识别页面状态。
 - `extractPendingCourses()` 返回 `PageStateResult`（状态 + 课程列表），或按状态抛出自定义异常。
4. 在 `NavigationService` 中：
 - 导航到评价页后调用状态检测，遇到非列表状态直接给出友好提示。
5. 在 `AutoEvaluationMain` 中：
 - 根据 `PageState` 决定继续执行、提示用户手动处理还是终止程序。

**验证方式**：
- 真实教务系统正常运行时：流程应完整执行。
- 若遇到非评教时间：程序应明确提示“当前不是评教时间”而不是“列表解析失败”。
- 若已登录过期：程序应提示“请先手动登录”。

**建议 commit**：`feat: 增加教学质量评价页面状态识别（含非评教时间）`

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
- Phase 4 是可选增强，可在前三个阶段稳定后再做。
- 每个阶段内部若发现问题，可拆分成更小的 commit，但建议按阶段主题合并。









