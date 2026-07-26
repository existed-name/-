# Phase 3 日志框架迁移与编码修复 → 下一阶段上下文转移文档

## 1. 项目基本信息

- **名称**：Course-Evaluation-AutoFiller
- **版本**：v1.0.1
- **技术栈**：Java 21、Maven、Selenium 4.40.0、Microsoft Edge
- **主类**：`com.github.existed_name.courseevaluationautofiller.AutoEvaluationMain`
- **构建**：`mvn clean package`
- **运行**：`java -jar target/Course-Evaluation-AutoFillerV1.0-1.0.jar`

## 2. 当前阶段状态

**阶段**：Phase 3 —— 日志框架迁移与编码修复

**结果**：⛔ **已跳过**

原计划用 SLF4J + Logback 替换 95 处 `System.out/err.println`、增强 `setEncoding()` 修复 PowerShell 乱码、增加文件日志 `app.log`。经评估认为 ROI 极低：

| 原定目标 | 评估结论 |
|---------|---------|
| 日志分级 (info/warn/error) | `System.out` vs `System.err` 已满足 CLI 工具需求 |
| 文件日志 `app.log` | 一次性脚本（跑 2 分钟即退出），无人回读日志文件 |
| 修复 PowerShell 乱码 | Java 侧无法根治——`chcp` 子进程改不了父进程代码页，Logback 也无能为力 |
| 正式日志框架 | 短期脚本不需要框架开销；改 ~95 处换 ~400KB JAR 膨胀 + SPI 冲突风险，不值 |

## 3. 关键决策与约束

| 决策项 | 当前选择 |
|--------|----------|
| 输出方式 | 保持 `System.out/err.println`，不做日志框架迁移 |
| setEncoding() | 保留现状（已知 `chcp` 方案对 PowerShell 无效），编码问题以文档说明替代 |
| emoji/制表框 | 保持现状，不做开关化改造 |
| 驱动管理 | 使用 Selenium 内置 Selenium Manager |
| 浏览器支持 | 仅 Edge；Chrome 支持延至 Phase 4 |
| 测试方式 | 人工在真实教务系统测试，不接受 JUnit 自动化测试 |
| 注释/日志/异常/commit message | 中文 |
| 架构原则 | 职责分离、高内聚低耦合；pom.xml 版本集中管理 |

## 4. Phase 3 分析阶段发现

1. **`setEncoding()` 实际无效**（编码风险审查 Agent 确认）：
   - `chcp 65001` 启动的是**独立子进程**，其代码页更改不影响父 Java 进程的控制台。
   - `System.setOut(new PrintStream(..., UTF-8))` 仅改变 Java 写出方向编码，控制台仍按活动代码页（中文 Windows 默认 936）解释这些字节 → 乱码依旧。
   - 异常被 `catch (Exception ignored) {}` 完全吞噬，调试不可见。
   - 建议：不在代码侧修复，改由文档指引用户手动设 `[Console]::OutputEncoding`。

2. **`printf` → SLF4J `{}` 迁移有陷阱**：
   - `%n` 不会被 SLF4J 解释（会输出字面 `%n`）
   - 异常堆栈传入方式不同：`logger.error("msg", e)` vs `logger.error("msg" + e.getMessage())`
   - 这也佐证了跳过 Phase 3 的正确性——迁移风险不低。

3. **emoji/制表框兼容性**：
   - 文件日志中 emoji 可能导致旧版编辑器/日志分析工具异常
   - 不算阻止性风险，但增加了迁移复杂度

## 5. 下一阶段方向

按 `CLAUDE_OVERALL_PLAN.md`，可供选择的后续方向：

### Phase 4（推荐）：Chrome 浏览器支持
- 抽象浏览器层，支持 Google Chrome（新增 `BrowserType` 枚举、浏览器工厂）
- 改动文件：`SystemConfig.java`、`BrowserManager.java`，新增 `BrowserType.java`
- 真实价值：用户可用 Chrome 替代 Edge，覆盖面更广

### 其他可能性
- 若遇到新的页面结构变化，可继续补充 `PAGE_ERROR_PATTERNS`（当前仅 1 条"非评教时间"）

## 6. 关键文件位置

| 用途 | 路径 |
|------|------|
| 全局规划 | `CLAUDE_OVERALL_PLAN.md` |
| 开发约束 | `CLAUDE_DEV.md` |
| 实现流程 | `CLAUDE_IMPL.md` |
| 项目说明 | `CLAUDE.md` |
| 编码审查报告 | `dev-log/2026-07/phase03-日志框架迁移与编码修复/`（本目录） |
| 核心配置 | `src/main/java/.../config/SystemConfig.java` |
| 浏览器生命周期 | `src/main/java/.../core/BrowserManager.java` |

## 7. 环境信息

- **JDK**：21.0.7
- **Edge 浏览器**：150.0.4078.83
- **msedgedriver**：150.0.4078.99（Selenium Manager 自动下载）
- **Selenium**：4.40.0
- **OS**：Windows 11 Home China 10.0.26200
- **用户名**：含中文（非 ASCII）
