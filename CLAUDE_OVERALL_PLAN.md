# 计划：Course-Evaluation-AutoFiller 多阶段优化

*该文档是 v1.0.1 / v1.1.0 的分版本实施方案，由 Claude Code Plan 制成，尚有不足、后续优化*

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
| 浏览器支持 | v1.0.1 只优化 Edge；v1.1.0 再抽象浏览器层支持 Chrome |
| 日志框架 | 跳过迁移（ROI 为负），保留 `System.out.println` |
| 退出清理 | 退出时始终结束 `msedgedriver.exe`；仅当 `AUTO_CLOSE_BROWSER=true` 时结束 `msedge.exe` |
| 打包脚本 | 移至项目根目录，内嵌 Maven 构建 + jlink + jpackage 全链路，输出到 `Packaging/` 目录 |

## 版本规划总览

```
v1.0.1 (当前分支，即将发布)
  ├── Phase 1: 驱动管理与退出清理            ✅ 已实现
  ├── Phase 1 收尾: ASCII 重定向              ✅ 已实现（保留开关，不关闭）
  ├── Phase 2: 页面状态识别增强                ✅ 已实现
  ├── Phase 3: 日志框架迁移                    ⛔ 已跳过（ROI 为负）
  └── Phase 4: 打包脚本与发布流程优化          🏗️ 本次实现

v1.1.0 (下一版本规划)
  └── Chrome 浏览器支持                        📋 待 v1.0.1 发布稳定后启动
```

---

## v1.0.1 — Edge 优化版（当前分支）

### Phase 1：驱动管理与退出清理 ✅ 已实现

**已实现**：
- 删除内嵌 `msedgedriver.exe`，改由 Selenium Manager 自动管理
- 退出清理（`msedgedriver.exe` 按父 PID 结束）
- 首次运行登录轮询（`waitForLogin`）
- `--no-sandbox` 默认启用

**test07 关键发现**：v1.0.0 正式版直连 `C:\Users\我的用户名\...\Edge\User Data`（中文路径）**正常工作**，"DevToolsActivePort 因中文路径失败"的假设从未被验证。

**尚未收尾**：`ENABLE_ASCII_PROFILE_REDIRECT` 仍为 `true`，`EdgeProfileResolver` / `PathUtils` / `SeleniumManagerCacheResolver` 等 ASCII 重定向相关代码尚未清理。

---

### Phase 1 收尾：ASCII 重定向 ✅ 已实现

**当前决定**：保留 ASCII 重定向开关为 `true`（不关闭），避免引入回归风险。相关代码保留不动。

---

### Phase 2：页面状态识别增强 ✅ 已实现

**实际改动文件**（精简为 3 个）：
- `src/main/java/.../config/SystemConfig.java`
- `src/main/java/.../core/DataExtractor.java`
- `src/main/java/.../AutoEvaluationMain.java`

**实际实现**（极简方案，无新文件/新类）：

1. **修复 TODO-01 Bug**（`isAllCompleted()` 在课程列表页误判为"全部完成"）：
   - 根因：`isAllCompleted()` 在表格定位前做前置门禁，XPath 过于宽松，`isDisplayed()` 对 CSS 隐藏方式不可靠
   - 修复：删除前置预检查，改为"先定位表格 → 失败后才用 XPath 兜底"（回归 v0.3 的数据驱动方式）
   - XPath 从 5 个收紧为 2 个严格 XPath（同时要求 `#Questionnaire` + `systemNotice` + 专属文本）

2. **新增页面异常状态检测**：
   - `PageErrorPattern` 嵌套 record（SystemConfig）：XPath + 友好提示
   - `PAGE_ERROR_PATTERNS` 数组：初版含"当前不是评教时间"
   - `detectPageError()`（DataExtractor）：用 `findElements` + 临时关隐式等待搜索已知异常文本
   - 检测到已知状态 → 抛 RuntimeException（含友好消息）→ batchEvaluate 捕获 → 标记中断 → break

3. **系统级/课程级异常分离**（AutoEvaluationMain）：
   - `interruptedByPageError` 标志位区分"系统级中断"和"课程级失败"
   - `printSummary()` 新增 `interrupted` 参数，区分输出

---

### ~~Phase 3：日志框架迁移与编码修复~~ ⛔ 已跳过

> **跳过原因（2026-07-26 评估）**：
> - `System.out.println` 对于 CLI 工具完全够用——控制台输出就是 UI，日志框架（文件日志、级别过滤）在一次性脚本上价值极低。
> - PowerShell 乱码 Java 侧无法根治（`chcp` 子进程改不了父进程），Logback 也无能为力，依赖用户手动设 `[Console]::OutputEncoding`。
> - 改 7+ 文件 ~95 处打印语句 → 换来约 400KB JAR 膨胀 + SPI 冲突风险，ROI 为负。
>
> **替代方案**：此阶段提出的 `setEncoding()` 缺陷分析已归档到 `dev-log/2026-07/phase03-日志框架迁移与编码修复/`，编码问题以文档说明方式处理，不做代码改造。

---

### Phase 4：打包脚本与发布流程优化 🏗️ 本次实现

**目标**：将打包脚本 `Auto-Packaging.bat` 从 `docs/` 移到项目根目录，实现"一条命令全自动打包发布"。

#### Final Impl Plan（GrillAgent 拷打后整合）

##### 一、脚本位置

项目根目录 `./Auto-Packaging.bat`，和 `pom.xml` 同层，直接 `.\Auto-Packaging.bat` 运行。
不再使用 `cd /d "%~dp0"` 切目录。

##### 二、输入来源

| 输入项 | 路径 | 说明 |
|--------|------|------|
| Fat JAR | `target/Course-Evaluation-AutoFillerV{version}-{version}.jar` | Maven Shade 插件产出的带依赖 JAR（~28MB），直接读取 |
| Original JAR | `target/original-Course-Evaluation-AutoFillerV{version}-{version}.jar` | 纯项目 JAR（~43KB），**不使用** |
| Logo | `assets/images/logo.ico` | jpackage 图标 |

不需要手动创建 `jpackage_input/` 目录，不再复制 JAR 到中间目录。

##### 三、输出目录结构

```
Packaging/
├── jre/           ← jlink 剪裁 JRE（被 app-image/exe 工序消费）
├── app-image/     ← jpackage --type app-image 产物
└── exe/           ← jpackage --type exe 安装包（需要 WiX Toolset）
```

##### 四、版本号管理

**JAR 版本从 pom.xml 自动提取**，不硬编码：

```bat
:: 从 pom.xml 自动提取版本，避免与 <version> 不同步
for /f "delims=" %%i in ('mvn help:evaluate -Dexpression=project.version -q -DforceStdout') do set JAR_VERSION=%%i
:: JAR 命名规则：artifactId（含 V1.0）-版本号
set JAR_NAME=Course-Evaluation-AutoFillerV%JAR_VERSION%-%JAR_VERSION%.jar

:: APP_VERSION 是发布版本号，与 pom.xml 版本不同时可独立指定
set APP_VERSION=1.0.1
```

##### 五、全自动化流程

```
Step 0: 环境准备
  ├── 检测 WiX Toolset（where candle.exe）
  │   └── 存在 → 后续执行 exe 步骤
  │   └── 不存在 → 跳过 exe 步骤，提示"如需 EXE 安装包请安装 WiX Toolset 后重试"
  ├── 检测旧脚本（docs/Auto-Packaging.bat 存在）
  │   └── 首次运行时主动提示用户清理
  └── 自动提取 JAR 版本号（mvn help:evaluate）

Step 1: Maven 构建
  └── mvn clean package
  └── 错误处理：[ERROR] Maven 构建失败 → 提示网络/编译/Maven 安装方向

Step 2: jlink 剪裁 JRE（使用固定模块列表，避免 jdeps 对 Fat JAR 误判风险）
  └── 模块列表首次运行后用 jdeps -—print-module-deps 生成，后续固定到脚本变量
  └── 输出 → Packaging/jre/
  └── 错误处理：[ERROR] JRE 剪裁失败 → 提示模块列表/磁盘空间方向

Step 3: jpackage app-image
  └── --input target/ --main-jar %JAR_NAME% --runtime-image Packaging/jre/
  └── --icon assets/images/logo.ico
  └── 输出 → Packaging/app-image/
  └── 错误处理：[ERROR] 应用镜像打包失败 → 提示检查 JAR/图标路径

Step 4: jpackage exe（仅在 WiX 存在时执行）
  └── 在 Step 3 的 app-image 基础上生成安装包
  └── 输出 → Packaging/exe/
  └── 错误处理：[ERROR] EXE 安装包打包失败 → 提示 WiX 版本/权限方向

Step 5: 汇总输出
  ├── 显示所有产物的路径与大小
  └── 提示：中间产物（jre/、app-image/）如不需要可手动删除
```

##### 六、旧脚本过渡方案

- `docs/Auto-Packaging.bat` 不再维护，顶部添加 `REM [DEPRECATED] 请使用项目根目录的 Auto-Packaging.bat`
- 新旧分支切换时两边脚本独立，互不影响

##### 七、验收标准

- [ ] 在项目根目录执行 `.\Auto-Packaging.bat`，自动完成全流程
- [ ] 版本号从 pom.xml 自动提取，无需手动同步
- [ ] 无 WiX 时 exe 步骤跳过不报错，输出提示如何补全
- [ ] 安装包版本号为 `1.0.1`
- [ ] 任意步骤失败时，输出中文错误信息 + 可能原因 + 解决方法
- [ ] 中间产物（jre/、app-image/）在脚本末尾提示清理

##### 八、建议提交

1. `feat: 重构打包脚本至项目根目录，集成 Maven 构建与全自动发布流程`

---

## v1.1.0 — 多浏览器支持（下一版本规划）

**目标**：在 Edge 优化完成的基础上，抽象浏览器层，支持 Google Chrome。

**说明**：对应原规划中的 Chrome 支持，现移至 v1.1.0。待 v1.0.1 发布稳定后启动。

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

---

## 说明

- v1.0.1 各阶段按顺序进行，每个阶段完成后由用户在真实教务系统验证并 commit。
- v1.1.0 是可选增强，在 v1.0.1 发布稳定后再启动。
- 每个阶段内部若发现问题，可拆分成更小的 commit，但建议按阶段主题合并。
