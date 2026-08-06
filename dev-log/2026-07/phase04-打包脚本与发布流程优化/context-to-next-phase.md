# Phase 4 打包脚本与发布流程优化 → 下一阶段上下文转移文档

## 1. 项目基本信息

- **名称**：Course-Evaluation-AutoFiller（课程评价收割机）
- **版本**：v1.0.1（Edge 优化版，已发布）
- **技术栈**：Java 21、Maven（单模块）、Selenium 4.40.0、Microsoft Edge、jlink + jpackage
- **主类**：`com.github.existed_name.courseevaluationautofiller.AutoEvaluationMain`
- **构建**：`mvn clean package`
- **运行**：`java -jar target/Course-Evaluation-AutoFiller-1.0.1.jar`
- **一键打包**：项目根目录 `.\Auto-Packaging.bat`（全自动：mvn → jlink → app-image → exe）

## 2. 当前阶段状态

**阶段**：Phase 4 —— 打包脚本与发布流程优化

**结果**：✅ **已实现，全链路跑通**

**目标**：将打包脚本 `Auto-Packaging.bat` 从 `docs/` 移到项目根目录，实现"一条命令全自动打包发布"。

**实际完成**：
- 脚本位于项目根目录（与 `pom.xml` 同层），直接 `.\Auto-Packaging.bat` 运行。
- 内嵌 `mvn clean package` → `jlink` 剪裁 JRE → `jpackage app-image` → `jpackage exe` 全链路，输出统一到 `Packaging/{jre, app-image, exe}/`。
- 版本号自动提取：`findstr` 从 pom.xml 解析为主方案，`mvn help:evaluate` 兜底；`APP_VERSION`（发布版本号）与 pom.xml `<version>` 统一为 `1.0.1`（原设计曾解耦 pom=1.0 / APP_VERSION=1.0.1，后为版本统一改为一致）。
- WiX Toolset 自动检测（`where candle.exe` + 公共安装路径兜底），无 WiX 时跳过 exe 步骤并输出提示。
- 错误处理全面升级：每步检查 `errorlevel`，失败输出中文 `[ERROR]` + 可能原因 + 解决方法。
- 旧脚本过渡：`docs/Auto-Packaging.bat` 顶部加 `REM [DEPRECATED]` 标记并检测提示。

**本阶段后续收尾项（均已提交完成）**：
- **pom.xml 改名**：artifactId `Course-Evaluation-AutoFillerV1.0` → `Course-Evaluation-AutoFiller`（去掉 V1.0，消除 JAR 命名混乱）；version `1.0` → `1.0.1`（与分支/发布版本对齐，slf4j 注释同步更新）。
- **dependency-reduced-pom.xml**：停止版本库跟踪（Shade 构建产物，回归 .gitignore）。
- **README / Release-Notes 最终修订**：资产命名统一、移除过期 EdgeDriver 144 版本说明、数据目录中文/英文场景说明、安装器"散装复制不建子文件夹"用法说明——已通过 Final Review。
- **v1.0.1 发布完成**：已 push / merge / release，分支状态为 main。

**测试轮次**：test01 ~ test08 全部完成，最终 test07（打包脚本增补回归）与 test08（人工全流程验收）均通过。

### v1.0.1 各阶段总览（CLAUDE_OVERALL_PLAN.md）

```
v1.0.1 (已发布，已合并至 main)
  ├── Phase 1: 驱动管理与退出清理            ✅ 已实现
  ├── Phase 1 收尾: ASCII 重定向              ✅ 已实现（保留开关，不关闭）
  ├── Phase 2: 页面状态识别增强                ✅ 已实现
  ├── Phase 3: 日志框架迁移                    ⛔ 已跳过（ROI 为负）
  └── Phase 4: 打包脚本与发布流程优化          ✅ 已实现并发布

v1.1.0 (下一版本规划)
  └── Chrome 浏览器支持                        📋 待 v1.0.1 发布稳定后启动
```

## 3. 关键决策与约束

| 决策项 | 当前选择 |
|--------|----------|
| 打包脚本位置 | 项目根目录 `./Auto-Packaging.bat`，与 pom.xml 同层 |
| 版本号来源 | `findstr` 解析 pom.xml 为主，`mvn help:evaluate` 仅作兜底（见发现 4/7） |
| APP_VERSION（发布版本号） | 与 pom.xml `<version>` 统一为 `1.0.1`（不再解耦）。原设计曾让 pom=`1.0`、APP_VERSION=`1.0.1` 解耦，后为版本统一改为一致 |
| JRE 模块列表 | 脚本顶部固定 `MODULES` 变量（由 v1.0 环境 `jdeps --print-module-deps` 生成），避免反复跑 jdeps |
| EXE 生成 | 依赖 WiX Toolset，自动检测；未安装时跳过 Step 4 不报错 |
| 安装器 | jpackage `--type exe`，含 `--win-dir-chooser`（用户可选安装目录）、`--win-shortcut`、`--win-menu` |
| 输出目录 | `Packaging/{jre, app-image, exe}/`，不再使用 jpackage_input/jpackage_output |
| 中间产物 | `Packaging/jre/`、`Packaging/app-image/` 在脚本末尾提示用户可手动删除；最终发布仅需 `target/*.jar` + `Packaging/exe/` |
| .gitignore | 已添加 `Packaging/` 排除打包产物误提交 |
| 编码 | 批处理用 `chcp 65001` + `-Dfile.encoding=UTF-8` 系列 java-options |
| 测试方式 | 人工在真实教务系统测试（每轮用户验收），不接受 JUnit 自动化测试 |
| 注释/日志/异常/commit message | 中文 |

## 4. 重要发现（本阶段踩坑经验，务必记录）

以下为本阶段在 Windows cmd.exe 批处理 + UTF-8 中文环境下积累的关键经验，Phase 5 及以后涉及批处理时请直接复用，避免重蹈覆辙。

1. **cmd.exe 批处理文件必须 CRLF 换行，LF 会导致解析错乱**
   - test01 中脚本被 Git Bash/ImplAgent 以 LF（Unix 行尾）写入，cmd.exe 将整行解析错乱，出现 `'LE' 不是内部或外部命令` 等断行报错。
   - 修复：LF → CRLF 转换（`sed -i 's/$/\r/'`）。
   - 教训：任何由跨平台工具（Git Bash、WSL）写入的 `.bat` 文件，提交/运行前必须确认 CRLF。

2. **`::` 是标签（label）不是注释，中文内容会被当作命令执行；`REM` 参数同样被令牌化**
   - test02：`::` 后跟 UTF-8 中文，被 GBK 误读后标签语法断裂，中文内容被当作命令执行（`'复运行' is not recognized`）。
   - test03：把 `::` 全换为 `REM` 后仍报错——因为 `REM` 的**参数同样经过令牌化**，UTF-8 中文被 GBK 误读后令牌断裂。
   - 结论：`REM` 注释一律使用英文（或纯 ASCII），不要写中文。

3. **echo 参数是透传的，中文正常显示（chcp 65001 下）**
   - 与 `REM`/`::` 不同，`echo` 的参数是直接透传输出，不经过令牌化/命令解析，因此 `echo 中文` 在 `chcp 65001` 下能正常显示。
   - 结论：面向用户的中文提示全部用 `echo`，注释用英文 `REM`。

4. **Maven 3.9.11 在 cmd `for /f` 管道中抛 `LifecyclePhaseNotFoundException`，且退出码 0 不传播**
   - `mvn help:evaluate` 在 `for /f ... in ('mvn ...')` 管道上下文里会输出 `[ERROR] ... LifecyclePhaseNotFoundException`，而 `errorlevel` 仍为 0，无法通过退出码判断失败。
   - 表现：`[OK] JAR 版本: [ERROR] [Help 1] ...LifecyclePhaseNotFoundException, 发布版本: 1.0.1`——`[ERROR]` 串入版本号。

5. **全角字符（`：`、`）`）紧贴行尾会导致下一行 echo 解析失败 → 行尾加 ASCII 空格**
   - test06 汇总区 `[3] 应用镜像（绿色免安装版）：` 行末为全角冒号 `：` 且紧贴 CRLF，cmd.exe 将 `Packaging` 截断为 `ckaging` 当命令执行。
   - 修复：这些 echo 行行尾补一个半角空格（`： `）。
   - 教训：批处理中全角标点结尾的 echo 行，行尾加 ASCII 空格兜底。

6. **echo 中 `^|` 在 if 块内 + chcp 65001 下转义失败 → 用 `-` 替代**
   - test04：`if (...)` 块内 `echo   ^| - ...` 在 chcp 65001 + UTF-8 组合下 `^|` 转义失效，报 `| was unexpected at this time`。
   - 修复：`^|` 一律改为 `-`（如 `echo   - 可能原因：`）。

7. **`mvn help:evaluate` 不靠谱，`findstr` 提取 pom.xml 更稳定**
   - 因发现 4，版本/artifactId 提取改为 `findstr /r "<version>[0-9]" pom.xml`（`tokens=3 delims=^<^>`，XML 标签内容在第 3 个令牌）。
   - artifactId 提取额外用 `findstr /v /l "selenium"` 过滤依赖中的 selenium 条目，取第一个匹配。
   - `mvn help:evaluate` 仅作为 fallback，并加 `if not "%%i"=="null"` 防护。

8. **其他测试过程中补充的发现**
   - test05：教务系统"不是评教时间"时，Phase 2 的 `PAGE_ERROR_PATTERNS` 因 XPath 文本多写了"当前"二字未命中，脚本只报"列表解析失败"，暴露了 XPath 缺失问题（test08 已修复）。
   - test07：**LF vs CRLF 行尾问题再次出现**（Git Bash 写入 LF），以及 Step 4 首次运行因上一轮 `Packaging/exe/课程评价收割机-1.0.1.exe` 文件被进程锁住而报 `AccessDeniedException`——清理后重试成功；EXE 约 60 MB（含剪裁 JRE）。
   - test07 三项修复（均已合入当前工作区，未提交）：① 汇总区 echo 行尾补半角空格（Fix 1）；② Step 4 jpackage 新增 `--win-dir-chooser`（Fix 2）；③ 末尾新增 `[提示] 首次启动可能需要等待 30-60 秒`（Fix 3）。
   - test08：脚本已能识别"不是评教时间"并提前退出；`PAGE_ERROR_PATTERNS` 的 XPath 由 `'当前不是评教时间'` 宽松为 `'不是评教时间'`（SystemConfig 工作区改动）；`DataExtractor` 新增页面正文片段提取（`document.body.innerText` 前 300 字符）作为列表解析失败的 catch-all 调试兜底（DataExtractor 工作区改动）。

## 5. 未解决问题 / TODO

1. **Selenium CDP 版本警告**：Edge 151（`151.0.4129.59`）已超出 Selenium 4.40.0 支持的 CDP 150，启动时持续打印 `Unable to find CDP implementation matching 151` 警告。**功能不受影响**（脚本仍正常运行），但警告信息易让用户困惑，可考虑在代码中静默或升级 Selenium。
2. **安装器复制文件到指定目录但不建子文件夹**：`--win-dir-chooser` 让用户自选安装目录后，jpackage 直接把 `app`、`runtime` 两个文件夹 + `课程评价收割机.exe` 复制到所选目录，不会自动建 `课程评价收割机` 子文件夹。README 需向用户说明：建议单独建一个 `课程评价收割机` 文件夹存放。
3. **用户建议（已基本覆盖）**：先检测是否存在待评价课程、无则提前退出以减少等待时间。test08 验证表明脚本已能在"不是评教时间"时提前退出；如需进一步在"有列表但无待评价课程"场景提前退出，可在 `batchEvaluate` 首轮列表为空时输出更明确提示。
4. **批处理行尾/注释规约**：尚无自动化检查保证 `Auto-Packaging.bat` 始终 CRLF 行尾、`REM` 注释为英文。建议后续在 CLAUDE_DEV.md 或 skill 中固化此规约，防止跨平台工具重写脚本时再次踩坑。

## 6. 关键文件位置

| 用途 | 路径 |
|------|------|
| 全局规划 | `CLAUDE_OVERALL_PLAN.md` |
| 开发约束 | `CLAUDE_DEV.md` |
| 调试记录引用 | `CLAUDE_DEBUG.md` |
| 提交规范 | `CLAUDE_COMMIT.md` |
| 一键打包脚本 | `Auto-Packaging.bat`（项目根目录，本阶段核心产物） |
| 旧脚本（已废弃） | `docs/Auto-Packaging.bat` |
| 打包产物目录 | `Packaging/{jre, app-image, exe}/`（已被 .gitignore 排除） |
| 阶段测试记录 | `dev-log/2026-07/phase04-打包脚本与发布流程优化/test01~test08*.md` |
| 核心配置 | `src/main/java/.../config/SystemConfig.java` |
| 列表解析 | `src/main/java/.../core/DataExtractor.java` |
| 浏览器生命周期 | `src/main/java/.../core/BrowserManager.java` |
| Maven 配置 | `pom.xml` |
| Shade 产物（忽略） | `dependency-reduced-pom.xml`（构建生成，已被 .gitignore 排除） |

## 7. 环境信息

- **JDK**：21.0.7
- **Edge 浏览器**：150.0.4078.99 → 151.0.4129.59（CDP 版本已超出 Selenium 4.40 支持范围，见未解决问题 1）
- **msedgedriver**：由 Selenium Manager 自动下载（150/151 对应版本）
- **Selenium**：4.40.0
- **Maven**：3.9.11（在 cmd `for /f` 管道中 `help:evaluate` 存在兼容问题，见发现 4/7）
- **OS**：Windows 11 Home China 10.0.26200
- **用户名**：含中文（非 ASCII），依赖 Phase 1 的 ASCII 持久化目录重定向（`C:\Users\Public\Course-Evaluation-AutoFiller-Edge-Profile`）

## 8. 下一步计划

1. **v1.0.1 发布 — ✅ 已完成**
   - v1.0.1 已 push / merge / release，分支状态为 main。
   - 原列出的未提交改动已全部按主题提交完成：Auto-Packaging.bat 三项修复（汇总区行尾空格、`--win-dir-chooser`、首次启动提示）、pagedetect 页面状态识别（SystemConfig `PAGE_ERROR_PATTERNS` XPath 宽松化 + DataExtractor 正文片段调试兜底）、test05 / test07 / test08 测试记录归档。
   - README / Release-Notes 已补安装器"复制文件到指定目录不建子文件夹"用法说明，并通过 Final Review。
   - 下一步直接进入 v1.1.0。
2. **v1.1.0 — Chrome 浏览器支持（v1.0.1 已发布，可直接启动）**
   - 新增 `BrowserType` 枚举（EDGE / CHROME）；`SystemConfig` 增加 `BROWSER_TYPE` 与 Chrome 用户数据目录配置。
   - 重构 `BrowserManager` 提取浏览器层抽象，按类型创建 `EdgeDriver` / `ChromeDriver`；Selenium Manager 自动处理驱动下载。
   - `pom.xml` 按需添加 `selenium-chrome-driver` 依赖。
   - 建议 commit：`feat: 支持 Google Chrome 浏览器`。
3. **可选增强（视需求）**
   - 处理 Selenium CDP 版本警告（升级 Selenium 或静默）。
   - 补充"有列表但无待评价课程"的提前退出提示。
   - 在开发约束/skill 中固化批处理 CRLF 行尾 + 英文 REM 注释规约。
