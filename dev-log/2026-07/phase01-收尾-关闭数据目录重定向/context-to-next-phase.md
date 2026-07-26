# Phase 1 收尾 → Phase 3 上下文转移文档

## 1. 项目基本信息

- **名称**：Course-Evaluation-AutoFiller
- **版本**：v1.0.1
- **技术栈**：Java 21、Maven、Selenium 4.40.0、Microsoft Edge
- **主类**：`com.github.existed_name.courseevaluationautofiller.AutoEvaluationMain`
- **构建**：`mvn clean package`
- **运行**：`java -jar target/Course-Evaluation-AutoFillerV1.0-1.0.jar`
- **打包**：Maven Shade Plugin 生成可执行 Fat JAR

## 2. 当前阶段状态

**阶段**：Phase 1 收尾 —— 验证/关闭 ASCII 配置目录重定向

- **原定目标**：关闭 `ENABLE_ASCII_PROFILE_REDIRECT`，回退到直连用户默认 Edge 用户数据目录。
- **实际结果**：**未关闭**，开关保持 `true`，ASCII 重定向方案保留。
- **已完成内容**：
  - 验证关闭重定向后当前环境下 EdgeDriver 无法启动。
  - 恢复 `SystemConfig.ENABLE_ASCII_PROFILE_REDIRECT = true`。
  - 删除/修正 test07 相关过期注释。
  - `EdgeProfileResolver` 新增公共静态方法 `isProfileLocked(String userDataDir)`，统一 SingletonLock 检测。
  - `BrowserManager` 启动 EdgeDriver 前增加 profile 锁定检测。
  - 完善中文用户名启动失败提示（明确提示确认开关为 true）。
  - `SeleniumManagerCacheResolver` 区分"未设置 SE_CACHE_PATH 且主目录含中文"与"已设置但路径含非 ASCII"两种场景。
  - 同步 `CLAUDE.md`、`README.md`、`docs/Tech-Details.md`。
  - 归档测试记录 `test01-close-redirect.md`、`test02.md`、`test03.md`。
- **最近一次测试结果**：`test03.md`。使用 ASCII 持久目录可正常跑通主流程，成功评价 1 门课程后因**手动关闭浏览器窗口**导致问卷填写阶段中断。

## 3. 关键决策与约束

| 决策项 | 当前选择 |
|--------|----------|
| 驱动管理 | 使用 Selenium 内置 Selenium Manager，删除内嵌 `msedgedriver.exe` |
| 浏览器支持 | 仅 Edge；Chrome 支持延至 Phase 4 |
| 测试方式 | 人工在真实教务系统测试，不接受 JUnit 自动化测试 |
| 中文用户名处理 | **保留 ASCII 配置目录重定向**，不再尝试关闭 |
| 自动 commit | 否，阶段完成后由用户确认并手动 commit |
| 注释/日志/异常/commit message | 中文 |
| 架构原则 | 职责分离、高内聚低耦合；pom.xml 版本集中管理 |

## 4. 重要发现

1. **Edge 150 + Selenium Manager + 非 ASCII user-data-dir 启动失败**
   - 错误表现：`session not created: Chrome instance exited`
   - 触发条件：中文用户名用户将 `ENABLE_ASCII_PROFILE_REDIRECT` 设为 `false`，直接使用默认 `C:\Users\<中文用户名>\...\Edge\User Data`
   - 失败阶段：WebDriver 创建 session 阶段，**不是**此前假设的 DevToolsActivePort 阶段。

2. **test07 / v1.0.0 注释错误**
   - 旧注释声称"DevToolsActivePort 因中文路径失败"。
   - 实际情况：v1.0.0 正式版直连中文用户数据目录可正常工作。
   - 当前失败模式与旧假设不同，相关注释和提示已修正。

3. **ASCII 持久目录工作正常**
   - 路径：`C:\Users\Public\Course-Evaluation-AutoFiller-Edge-Profile`
   - 首次登录后 Cookie/登录态持久保留。

4. **手动关闭窗口会导致 StaleElement 中断**
   - `test03` 中在问卷填写时手动关闭 Edge 窗口，触发 `stale element reference: stale element not found`。
   - 属于异常中断场景，正常流程未出现。

## 5. 未解决问题 / TODO

- **Phase 3（下一阶段）**：日志框架迁移与编码修复
  - 用 SLF4J + Logback 替换 70+ 处 `System.out.println` / `System.err.println`。
  - 修复 PowerShell 输出乱码。
  - 增加文件日志 `app.log`。
- **Phase 4（后续可选）**：Chrome 浏览器支持。
- **当前无已知阻塞性 bug**。

## 6. 关键文件位置

| 用途 | 路径 |
|------|------|
| 全局规划 | `D:\Users\Programming\GitHub-Projects\Course-Evaluation-AutoFiller\CLAUDE_OVERALL_PLAN.md` |
| 开发约束 | `D:\Users\Programming\GitHub-Projects\Course-Evaluation-AutoFiller\CLAUDE_DEV.md` |
| 实现流程 | `D:\Users\Programming\GitHub-Projects\Course-Evaluation-AutoFiller\CLAUDE_IMPL.md` |
| 项目说明 | `D:\Users\Programming\GitHub-Projects\Course-Evaluation-AutoFiller\CLAUDE.md` |
| 核心配置 | `src/main/java/com/github/existed_name/courseevaluationautofiller/config/SystemConfig.java` |
| 浏览器生命周期 | `src/main/java/com/github/existed_name/courseevaluationautofiller/core/BrowserManager.java` |
| Profile 解析 | `src/main/java/com/github/existed_name/courseevaluationautofiller/core/EdgeProfileResolver.java` |
| 缓存路径检测 | `src/main/java/com/github/existed_name/courseevaluationautofiller/core/SeleniumManagerCacheResolver.java` |
| 主流程入口 | `src/main/java/com/github/existed_name/courseevaluationautofiller/AutoEvaluationMain.java` |
| Phase 1 收尾测试记录 | `dev-log/2026-07/phase01-收尾-关闭数据目录重定向/test03.md` |

## 7. 环境信息

- **JDK**：21.0.7
- **Edge 浏览器**：150.0.4078.83
- **msedgedriver**：150.0.4078.99（Selenium Manager 自动下载）
- **Selenium**：4.40.0
- **OS**：Windows 11 Home China 10.0.26200
- **用户名**：含中文（非 ASCII）

## 8. 下一步计划

按 `CLAUDE_OVERALL_PLAN.md` 进入 **Phase 3：日志框架迁移与编码修复**，实施要点：

1. `pom.xml`：移除 `slf4j-simple`，添加 `slf4j-api` + `logback-classic` + `logback-core`，版本集中管理。
2. 新增 `src/main/resources/logback.xml`：控制台 UTF-8 输出 + 文件 `app.log`。
3. 各业务类注入 `private static final Logger`，迁移 `System.out/err.println` → `logger.info/warn/error`。
4. 增强 `setEncoding()`：检测 PowerShell（`PSModulePath`）并设置 `[Console]::OutputEncoding = UTF8` / `$OutputEncoding = UTF8`；cmd 保持 `chcp 65001`。
5. `cleanup()` 中 `System.in.read()` 改为 `BufferedReader(new InputStreamReader(System.in, UTF-8))` 读取一行。
6. 在真实教务系统完成完整流程验证后，由用户手动 commit。
