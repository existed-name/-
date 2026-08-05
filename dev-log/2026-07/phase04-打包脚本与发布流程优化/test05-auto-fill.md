# 第 5 轮人工测试

* 让 claude code 自行跑脚本验证, 人只负责验收
* 总结: 恢复到了稳定版本, 不过遇到了教务系统关闭评教的问题 + 优化自选安装目录

1. 文件

    ```text
    Packaging/
    ├── jre/                    ← jlink 剪裁 JRE
    ├── app-image/课程评价收割机/  ← 绿色免安装版
    └── exe/                    ← EXE 安装包
    ```

2. 把 `"C:\Users\Public\"` 和 `C:\Users` 的 `Course-Evaluation-AutoFiller-Edge-Profile` 删掉
    * 后者应该是我之前移进去的, 正常情况是在 `C:\Users\Public`
    * 确认几个月前的 `课程评价收割机` 已经删掉

3. 先用 exe 安装器安装
    * `"C:\Program Files\课程评价收割机\课程评价收割机.exe"`
    * 忘了给这个 phase 优化 `安装路径可选`, 让用户自己选安装目录
    * 以前给这个 app 加了桌面图标, 还不错
    * 启动, 等了半分钟它才打开 Edge 实例
    * 然后来到教务系统登录界面, 点击登录、刷新初始窗口、进去
    * 然后脚本自动进入 `教学质量评价` 界面
    * 不过比较离谱, 今天 2026-07-29, 来晚了...

   ```text
   教学质量评价
   
   网上评教的课程 师生互动
   
   教学质量评价学生问卷
   💬 下面列出的是目前与您相关的课程教学质量调查问卷, 请花费少许时间, 帮助我们完成教学质量督察.
   
   【黄色提示区域】
   不是评教时间
   目前尚未开展网上课程评价工作, 谢谢您的关注
   ```
   
    * 脚本运行也正常、无乱码, 不过当时不知道还有这个提示, 没有加入脚本的识别功能

   ```shell
   Active code page: 65001
   ╔═══════════════════════════════════════════════╗
   ║                  课程评价收割机                 ║
   ║         https://github.com/existed-name       ║
   ╚═══════════════════════════════════════════════╝
   
   🚀 开始初始化自动化环境...
   👲 当前系统用户名: 我的用户名
      [系统] 正在结束进程: msedgedriver.exe
      [系统] 错误: 没有找到进程 "msedgedriver.exe"。
      [系统] 进程处理完成: msedgedriver.exe
      [警告] 当前用户主目录包含非 ASCII 字符，Selenium Manager 默认缓存路径可能异常。
      [建议] 请手动设置环境变量：SE_CACHE_PATH=C:\ProgramData\SeleniumCache
      [说明] 设置后重新运行程序，可避免驱动下载/解压阶段因中文路径导致的启动失败。
      [配置] 原始用户数据目录: C:\Users\我的用户名\AppData\Local\Microsoft\Edge\User Data
      [配置] 路径为纯 ASCII: false
      [配置] ASCII 配置目录重定向开关: true
      [提示] 用户名包含非 ASCII 字符（我的用户名），无法直接使用 Edge 默认配置目录。
      [配置] 已切换到持久化 ASCII 配置目录：
             C:\Users\Public\Course-Evaluation-AutoFiller-Edge-Profile
      ┌─────────────────────────────────────────────────────┐
      │ 这是首次使用 —— Edge 将以全新状态启动               │
      │                                                     │
      │ 请在打开的浏览器窗口中手动登录教务系统              │
      │ 程序将自动检测登录状态，您无需任何额外操作          │
      │                                                     │
      │ 登录成功后，下次运行无需再次登录                     │
      │ 登录态保留在持久化目录中，独立于您的正常 Edge        │
      │ 请勿手动删除此目录                                   │
      │                                                     │
      │ 💡 当前配置目录约 70 MB 是正常现象                   │
      │    Edge 初始化 Profile 文件不含 Cookie                │
      │    登录成功后 Cookie 将自动写入此目录                │
      └─────────────────────────────────────────────────────┘
      [配置] Edge user-data-dir: C:\Users\Public\Course-Evaluation-AutoFiller-Edge-Profile
      [配置] Edge profile-directory: Default
   Jul 29, 2026 1:40:58 PM org.openqa.selenium.devtools.CdpVersionFinder findNearestMatch
   警告: Unable to find CDP implementation matching 150
   Jul 29, 2026 1:40:58 PM org.openqa.selenium.chromium.ChromiumDriver lambda$new$4
   警告: Unable to find version of CDP to use for 150.0.4078.99. You may need to include a dependency on a specific version of the CDP using something similar to `org.seleniumhq.selenium:selenium-devtools-v86:4.40.0` where the version ("v86") matches the version of the chromium-based browser you're using and the version number of the artifact is the same as Selenium's.
      [配置] 浏览器已启动(配置: Default)
   ✅ 环境初始化完成
   
   🌐 正在访问目标页面...
      [信息] 当前页面: 西南科技大学一站式网上服务大厅
      [信息] URL: https://cas.swust.edu.cn/authserver/login?service=https%3A%2F%2Fmatrix%2Edean%2Eswust%2Eedu%2Ecn%2FacadmicManager%2Findex%2Ecfm%3Fevent%3DstudentPortal%3ADEFAULT%5FEVENT
   
   🔍 正在验证登录状态...
      ┌─────────────────────────────────────────────────────┐
      │ 检测到首次运行，Edge 当前为全新状态                  │
      │ 请在打开的浏览器窗口中手动登录教务系统              │
      │ 程序将自动检测登录状态，您无需任何额外操作          │
      │                                                     │
      │ 登录成功后，Cookie 将保存在以下目录：               │
      │   C:\Users\Public\Course-Evaluation-AutoFiller-Edge-Profile
      │ 下次运行将直接使用已保存的登录状态                  │
      └─────────────────────────────────────────────────────┘
      [成功] 检测到登录标识
   ✅ 登录状态验证通过
   
   === 开始导航到教学质量评价页面 ===
   ┌─────────────────────────────────
   │ 标题: 西南科技大学教务管理系统 - 学生门户
   │ URL:  https://matrix.dean.swust.edu.cn/acadmicManager/index.cfm?event=studentPortal:DEFAULT_EVENT&ticket=ST-1014-FgJYv7Vw23Tq2suswkxWP4FhXHA-localhost
   └─────────────────────────────────
   正在定位评价菜单...
      [成功] 使用XPath: //*[@id='navItem_app_evaluateOnline']/a/div[2]/div
   ✓ 找到评价菜单，准备点击...
   ✓ 菜单已点击
   正在等待页面跳转...
   ✓ 检测到URL变化
   ┌─────────────────────────────────
   │ 标题: 西南科技大学教务管理系统 - 教学质量评价
   │ URL:  https://matrix.dean.swust.edu.cn/acadmicManager/index.cfm?event=evaluateOnline:DEFAULT_EVENT
   └─────────────────────────────────
   === 导航成功完成 ===
   
   ╔═══════════════════════════════════════════════╗
   ║                   开始批量评价                ║
   ╚═══════════════════════════════════════════════╝
   
   >>> 重新检查待评价列表...
   === 开始解析评价列表 ===
   正在定位评价表格...
      [跳过] XPath无效: //*[@id='Questionnaire']/table
      [跳过] XPath无效: //*[@id='Questionnaire']//table
      [跳过] XPath无效: //*[@id='contentArea']//table
      [跳过] XPath无效: //table[.//th[contains(text(), '课程')]]
   ✗ 列表解析失败: 所有XPath方案均失败，未找到评价表格
   ┌─────────────────────────────────
   │ 调试信息:
   │ URL:  https://matrix.dean.swust.edu.cn/acadmicManager/index.cfm?event=evaluateOnline:DEFAULT_EVENT
   │ 标题: 西南科技大学教务管理系统 - 教学质量评价
   └─────────────────────────────────
   ╔═══════════════════════════════════════════════╗
   ║   任务执行完成                                ║
   ╠═══════════════════════════════════════════════╣
   ║   成功: 0 门                                  ║
   ║   失败: 0 门                                  ║
   ║   总计: 0 门                                  ║
   ╚═══════════════════════════════════════════════╝
   
   ⚠️ 因故中断，已成功评价 0 门课程
      请查看上方提示信息，确认评教系统状态后重试
   
   按回车键关闭程序...
   
   然后就关掉进程、自动退出命令行
   ```

4. 没有删除数据目录、exe 安装内容, 直接启动绿色安装包的 exe
    * `"D:\Users\Programming\GitHub-Projects\Course-Evaluation-AutoFiller\Packaging\app-image\课程评价收割机\课程评价收割机.exe"`
    * 可能因为已经有了数据目录 + 登录 cookie, 飞快就进去了

   ```shell
   Active code page: 65001
   ╔═══════════════════════════════════════════════╗
   ║                  课程评价收割机                 ║
   ║         https://github.com/existed-name       ║
   ╚═══════════════════════════════════════════════╝
   
   🚀 开始初始化自动化环境...
   👲 当前系统用户名: 我的用户名
      [系统] 正在结束进程: msedgedriver.exe
      [系统] 错误: 没有找到进程 "msedgedriver.exe"。
      [系统] 进程处理完成: msedgedriver.exe
      [警告] 当前用户主目录包含非 ASCII 字符，Selenium Manager 默认缓存路径可能异常。
      [建议] 请手动设置环境变量：SE_CACHE_PATH=C:\ProgramData\SeleniumCache
      [说明] 设置后重新运行程序，可避免驱动下载/解压阶段因中文路径导致的启动失败。
      [配置] 原始用户数据目录: C:\Users\我的用户名\AppData\Local\Microsoft\Edge\User Data
      [配置] 路径为纯 ASCII: false
      [配置] ASCII 配置目录重定向开关: true
      [提示] 用户名包含非 ASCII 字符（我的用户名），无法直接使用 Edge 默认配置目录。
      [配置] 已切换到持久化 ASCII 配置目录：
             C:\Users\Public\Course-Evaluation-AutoFiller-Edge-Profile
      [说明] 登录态已保持（使用持久化配置目录）。
      [配置] Edge user-data-dir: C:\Users\Public\Course-Evaluation-AutoFiller-Edge-Profile
      [配置] Edge profile-directory: Default
   Jul 29, 2026 1:59:31 PM org.openqa.selenium.devtools.CdpVersionFinder findNearestMatch
   警告: Unable to find CDP implementation matching 150
   Jul 29, 2026 1:59:31 PM org.openqa.selenium.chromium.ChromiumDriver lambda$new$4
   警告: Unable to find version of CDP to use for 150.0.4078.99. You may need to include a dependency on a specific version of the CDP using something similar to `org.seleniumhq.selenium:selenium-devtools-v86:4.40.0` where the version ("v86") matches the version of the chromium-based browser you're using and the version number of the artifact is the same as Selenium's.
      [配置] 浏览器已启动(配置: Default)
   ✅ 环境初始化完成
   
   🌐 正在访问目标页面...
      [信息] 当前页面: 西南科技大学教务管理系统 - 学生门户
      [信息] URL: https://matrix.dean.swust.edu.cn/acadmicManager/index.cfm?event=studentPortal:DEFAULT_EVENT&ticket=ST-1054-uWxVGCrCiYLf-lhmR-CGwmWJpHM-localhost
   
   🔍 正在验证登录状态...
      [成功] 检测到登录标识
   ✅ 登录状态验证通过
   
   === 开始导航到教学质量评价页面 ===
   ┌─────────────────────────────────
   │ 标题: 西南科技大学教务管理系统 - 学生门户
   │ URL:  https://matrix.dean.swust.edu.cn/acadmicManager/index.cfm?event=studentPortal:DEFAULT_EVENT&ticket=ST-1054-uWxVGCrCiYLf-lhmR-CGwmWJpHM-localhost
   └─────────────────────────────────
   正在定位评价菜单...
      [成功] 使用XPath: //*[@id='navItem_app_evaluateOnline']/a/div[2]/div
   ✓ 找到评价菜单，准备点击...
   ✓ 菜单已点击
   正在等待页面跳转...
   ✓ 检测到URL变化
   ┌─────────────────────────────────
   │ 标题: 西南科技大学教务管理系统 - 教学质量评价
   │ URL:  https://matrix.dean.swust.edu.cn/acadmicManager/index.cfm?event=evaluateOnline:DEFAULT_EVENT
   └─────────────────────────────────
   === 导航成功完成 ===
   
   ╔═══════════════════════════════════════════════╗
   ║                   开始批量评价                ║
   ╚═══════════════════════════════════════════════╝
   
   >>> 重新检查待评价列表...
   === 开始解析评价列表 ===
   正在定位评价表格...
      [跳过] XPath无效: //*[@id='Questionnaire']/table
      [跳过] XPath无效: //*[@id='Questionnaire']//table
      [跳过] XPath无效: //*[@id='contentArea']//table
      [跳过] XPath无效: //table[.//th[contains(text(), '课程')]]
   ✗ 列表解析失败: 所有XPath方案均失败，未找到评价表格
   ┌─────────────────────────────────
   │ 调试信息:
   │ URL:  https://matrix.dean.swust.edu.cn/acadmicManager/index.cfm?event=evaluateOnline:DEFAULT_EVENT
   │ 标题: 西南科技大学教务管理系统 - 教学质量评价
   └─────────────────────────────────
   ╔═══════════════════════════════════════════════╗
   ║   任务执行完成                                ║
   ╠═══════════════════════════════════════════════╣
   ║   成功: 0 门                                  ║
   ║   失败: 0 门                                  ║
   ║   总计: 0 门                                  ║
   ╚═══════════════════════════════════════════════╝
   
   ⚠️ 因故中断，已成功评价 0 门课程
      请查看上方提示信息，确认评教系统状态后重试
   
   按回车键关闭程序...
   ```
   
    * 如果在打开浏览器后、进入评价界面之前, 关掉浏览器, 报错内容不确定是否友好( 虽然感觉用的人都是学生开发者居多, 信息详细一点也方便排查.. )

   ```shell
      [配置] 浏览器已启动(配置: Default)
   ✅ 环境初始化完成
   
   🌐 正在访问目标页面...
   
   ❌ 程序执行异常: invalid session id: session deleted as the browser has closed the connection
   from disconnected: not connected to DevTools
     (Session info: MicrosoftEdge=150.0.4078.99)
   Build info: version: '4.40.0', revision: 'b3333f1'
   System info: os.name: 'Windows 11', os.arch: 'amd64', os.version: '10.0', java.version: '21.0.7'
   Driver info: org.openqa.selenium.edge.EdgeDriver
   Command: [fe65d7d3614cdc0e25f0532666b2fff0, getTitle {}]
   Capabilities {acceptInsecureCerts: false, browserName: MicrosoftEdge, browserVersion: 150.0.4078.99, fedcm:accounts: true, goog:processID: 41896, ms:edgeOptions: {debuggerAddress: localhost:60734}, msedge: {msedgedriverVersion: 150.0.4078.105 (a88426f15a5..., userDataDir: C:\Users\Public\Course-Eval...}, networkConnectionEnabled: false, pageLoadStrategy: normal, platformName: windows, proxy: Proxy(), se:cdp: ws://localhost:60734/devtoo..., se:cdpVersion: 150.0.4078.99, setWindowRect: true, strictFileInteractability: false, timeouts: {implicit: 0, pageLoad: 300000, script: 30000}, unhandledPromptBehavior: dismiss and notify, webauthn:extension:credBlob: true, webauthn:extension:largeBlob: true, webauthn:extension:minPinLength: true, webauthn:extension:prf: true, webauthn:virtualAuthenticators: true}
   Session ID: fe65d7d3614cdc0e25f0532666b2fff0
   org.openqa.selenium.NoSuchSessionException: invalid session id: session deleted as the browser has closed the connection
   from disconnected: not connected to DevTools
     (Session info: MicrosoftEdge=150.0.4078.99)
   Build info: version: '4.40.0', revision: 'b3333f1'
   System info: os.name: 'Windows 11', os.arch: 'amd64', os.version: '10.0', java.version: '21.0.7'
   Driver info: org.openqa.selenium.edge.EdgeDriver
   Command: [fe65d7d3614cdc0e25f0532666b2fff0, getTitle {}]
   Capabilities {acceptInsecureCerts: false, browserName: MicrosoftEdge, browserVersion: 150.0.4078.99, fedcm:accounts: true, goog:processID: 41896, ms:edgeOptions: {debuggerAddress: localhost:60734}, msedge: {msedgedriverVersion: 150.0.4078.105 (a88426f15a5..., userDataDir: C:\Users\Public\Course-Eval...}, networkConnectionEnabled: false, pageLoadStrategy: normal, platformName: windows, proxy: Proxy(), se:cdp: ws://localhost:60734/devtoo..., se:cdpVersion: 150.0.4078.99, setWindowRect: true, strictFileInteractability: false, timeouts: {implicit: 0, pageLoad: 300000, script: 30000}, unhandledPromptBehavior: dismiss and notify, webauthn:extension:credBlob: true, webauthn:extension:largeBlob: true, webauthn:extension:minPinLength: true, webauthn:extension:prf: true, webauthn:virtualAuthenticators: true}
   Session ID: fe65d7d3614cdc0e25f0532666b2fff0
           at org.openqa.selenium.remote.ErrorCodec.decode(ErrorCodec.java:169)
           at org.openqa.selenium.remote.codec.w3c.W3CHttpResponseCodec.decode(W3CHttpResponseCodec.java:142)
           at org.openqa.selenium.remote.codec.w3c.W3CHttpResponseCodec.decode(W3CHttpResponseCodec.java:49)
           at org.openqa.selenium.remote.HttpCommandExecutor.execute(HttpCommandExecutor.java:223)
           at org.openqa.selenium.remote.service.DriverCommandExecutor.invokeExecute(DriverCommandExecutor.java:216)
           at org.openqa.selenium.remote.service.DriverCommandExecutor.execute(DriverCommandExecutor.java:174)
           at org.openqa.selenium.remote.RemoteWebDriver.execute(RemoteWebDriver.java:601)
           at org.openqa.selenium.remote.RemoteWebDriver.execute(RemoteWebDriver.java:678)
           at org.openqa.selenium.remote.RemoteWebDriver.execute(RemoteWebDriver.java:682)
           at org.openqa.selenium.remote.RemoteWebDriver.getTitle(RemoteWebDriver.java:374)
           at com.github.existed_name.courseevaluationautofiller.core.BrowserManager.navigateToTarget(BrowserManager.java:193)
           at com.github.existed_name.courseevaluationautofiller.AutoEvaluationMain.initializeEnvironment(AutoEvaluationMain.java:108)
           at com.github.existed_name.courseevaluationautofiller.AutoEvaluationMain.main(AutoEvaluationMain.java:54)
   
   按回车键关闭程序...
   ```


