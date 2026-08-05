# 第 7 轮测试 — 增补改动回归验证

## 测试目标

验证 `Auto-Packaging.bat` (v1.0.1 版本) 的三项修复：

1. **Fix 1**：汇总区不再出现 `'ckaging' is not recognized` 错误
2. **Fix 2**：Step 4 jpackage 命令包含 `--win-dir-chooser`
3. **Fix 3**：末尾提示包含 `[提示] 首次启动可能需要等待 30-60 秒`

## 修复内容回顾 (git diff HEAD -- Auto-Packaging.bat)

- **Fix 1**：Step 5 汇总区的 echo 命令末尾补回半角空格，防止 cmd.exe 将中文全角冒号后的内容误解析为命令，从而消除路径片段被截断的错误。
- **Fix 2**：Step 4 jpackage 参数中新增 `--win-dir-chooser`，允许用户在安装时选择目标目录。
- **Fix 3**：Step 5 末尾新增 `[提示] 首次启动可能需要等待 30-60 秒（Selenium Manager 首次需下载驱动）`。

## 测试环境

- 系统：Windows 11 Home China 10.0.26200
- JDK: Java 21
- 用户名包含中文（"我的用户名"）
- WD: `D:\Users\Programming\GitHub-Projects\Course-Evaluation-AutoFiller`

## 测试方法

运行打包脚本，完整执行全部 5 个步骤：

```bash
powershell.exe -Command "Start-Process -NoNewWindow -FilePath 'D:\...\Auto-Packaging.bat' -RedirectStandardOutput 'ps-output.txt' -RedirectStandardError 'ps-error.txt' -Wait"
```

> 注：首次运行时因脚本文件缺少 CRLF 行尾（仅 LF），cmd.exe 无法正确解析中文内容，导致脚本完全失败。经 `sed -i 's/$/\r/'` 修正行尾后正常运行。

## 完整输出

```text
Active code page: 65001
========================================
   课程评价收割机 - 全自动打包脚本
========================================

[INFO] 工作目录: D:\Users\Programming\GitHub-Projects\Course-Evaluation-AutoFiller


[STEP 0/5] 环境准备...

[INFO] 从 pom.xml 提取版本号...
[OK] JAR 版本: 1.0, 发布版本: 1.0.1
[OK] Fat JAR: target/Course-Evaluation-AutoFillerV1.0-1.0.jar

[INFO] 检测到旧脚本 docs/Auto-Packaging.bat[已标记废弃]
  - 请使用项目根目录的 Auto-Packaging.bat

[STEP 1/5] Maven 构建 Fat JAR...
[INFO] 正在执行 mvn clean package（首次运行需下载依赖，耗时较长）...
[OK] Fat JAR 构建完成：target/Course-Evaluation-AutoFillerV1.0-1.0.jar

[STEP 2/5] 剪裁 JRE（jlink）...
[INFO] 使用模块：java.base,java.compiler,java.desktop,java.instrument,java.logging,java.net.http,java.xml,jdk.httpserver,jdk.unsupported
[INFO] 清理旧的 JRE 目录...
[OK] JRE 剪裁完成：Packaging/jre/

[STEP 3/5] 打包应用镜像（app-image）...
[INFO] 清理旧的 app-image 目录...
[OK] 应用镜像打包完成：Packaging/app-image/课程评价收割机/

[STEP 4/5] 打包 EXE 安装程序...
[INFO] 清理旧的 exe 目录...
[OK] EXE 安装程序打包完成：Packaging/exe/

========================================
        打包完成 - 产物汇总
========================================

[1] Fat JAR（可直接运行）： 
    路径：target/Course-Evaluation-AutoFillerV1.0-1.0.jar
    大小：27708 KB

[2] 剪裁 JRE（中间产物，供 app-image/exe 使用）： 
    路径：Packaging/jre/

[3] 应用镜像（绿色免安装版）： 
    路径：Packaging/app-image/课程评价收割机/
    运行：直接执行 Packaging/app-image/课程评价收割机/课程评价收割机.exe

[4] EXE 安装包： 
    路径：Packaging/exe/

------------------------------
[提示] 中间产物（Packaging/jre/、Packaging/app-image/）如不再需要可手动删除
[提示] 最终发布仅需：target/*.jar + Packaging/exe/
[提示] 首次启动可能需要等待 30-60 秒（Selenium Manager 首次需下载驱动）
------------------------------

Press any key to continue . . .
```

## 三项验证结果

### Fix 1: ✅ 汇总区不再有 `'ckaging' is not recognized` 错误

- 输出中 `[3] 应用镜像（绿色免安装版）：` 后紧接 `路径：Packaging/app-image/...`，路径完整显示
- 未见任何 `'ckaging' is not recognized` 或其变体错误
- 所有 echo 行（含中文括号和全角冒号）均正确输出，无截断

### Fix 2: ✅ Step 4 jpackage 命令包含 `--win-dir-chooser`

脚本第 220 行包含 `--win-dir-chooser` 参数：

```
jpackage ^
    --type exe ^
    --name "课程评价收割机" ^
    --app-version %APP_VERSION% ^
    --icon assets\images\logo.ico ^
    --input target ^
    --main-jar "%JAR_NAME%" ^
    --main-class com.github.existed_name.courseevaluationautofiller.AutoEvaluationMain ^
    --runtime-image Packaging\jre ^
    --win-shortcut ^
    --win-menu ^
    --win-dir-chooser ^
    --win-console ^
    --java-options "-Dfile.encoding=UTF-8" ^
    --java-options "-Dsun.stdout.encoding=UTF-8" ^
    --java-options "-Dsun.stderr.encoding=UTF-8" ^
    --dest Packaging\exe
```

### Fix 3: ✅ 末尾提示包含 `[提示] 首次启动可能需要等待 30-60 秒`

输出末尾行（第 56 行）：

```
[提示] 首次启动可能需要等待 30-60 秒（Selenium Manager 首次需下载驱动）
```

## 额外发现

1. **LF vs CRLF 行尾问题**：脚本文件被 Git Bash 写入时使用了 LF 行尾而非 Windows 标准的 CRLF，导致 cmd.exe 无法正确解析。需要确保脚本文件始终使用 CRLF 行尾。
2. **Step 4 首次运行失败**：因 `Packaging/exe/课程评价收割机-1.0.1.exe` 文件被上一轮运行的进程锁定，jpackage 写入时报 `AccessDeniedException`。清理后重试成功。
3. **产出的 EXE 大小**：约 60 MB（含剪裁 JRE）。
