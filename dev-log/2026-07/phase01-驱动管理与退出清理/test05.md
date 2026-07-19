## 第 4 轮修复的效果

### 1. 直接测试

```shell
Active code page: 65001
╔═══════════════════════════════════════════════╗
║                 课程评价收割机                ║
║         https://github.com/existed-name       ║
╚═══════════════════════════════════════════════╝

🚀 开始初始化自动化环境...
👲 当前系统用户名: 我的用户名
   [系统] 正在结束使用 user-data-dir 的 msedge.exe: C:\Users\我的用户名\AppData\Local\Microsoft\Edge\User Data
   [系统] 正在结束进程: msedgedriver.exe
����: û���ҵ����� "msedgedriver.exe"��
   [系统] 进程处理完成: msedgedriver.exe
     
     # 这里等了一会儿
   
   [警告] 等待 Edge 进程释放超时，继续尝试启动...
 
    # 这里等了一会儿
 
   [警告] Cookies 文件锁未在超时时间内释放，将尝试复制（可能被跳过）。
   [警告] 当前用户主目录包含非 ASCII 字符，Selenium Manager 默认缓存路径可能异常。
   [建议] 请手动设置环境变量：SE_CACHE_PATH=C:\ProgramData\SeleniumCache
   [建议] 设置后重新运行程序，可避免驱动下载/解压阶段的中文路径问题。
   [配置] 原始用户数据目录: C:\Users\我的用户名\AppData\Local\Microsoft\Edge\User Data
   [配置] 路径为纯 ASCII: false
   [配置] ASCII 临时目录复制开关: true
   [提示] 检测到用户数据目录包含非 ASCII 字符：C:\Users\我的用户名\AppData\Local\Microsoft\Edge\User Data
   [提示] 正在将必要配置复制到纯 ASCII 临时目录...
   [配置] 回退到 Windows 临时目录：C:\Windows\Temp
   [警告] 复制文件失败，已跳过: Cookies，C:\Users\我的用户名\AppData\Local\Microsoft\Edge\User Data\Default\Network\Cookies -> C:\Windows\Temp\EdgeAutoFillerProfile_20260718_063057_3b818b12\Default\Network\Cookies: 另一个程序正在使用此文件，进程无法访问。
   [警告] 复制文件失败，已跳过: Cookies-journal，C:\Users\我的用户名\AppData\Local\Microsoft\Edge\User Data\Default\Network\Cookies-journal -> C:\Windows\Temp\EdgeAutoFillerProfile_20260718_063057_3b818b12\Default\Network\Cookies-journal: 另一个程序正在使用此文件，进程无法访问。
   [警告] 复制文件失败，已跳过: Session_13428800943336054，C:\Users\我的用户名\AppData\Local\Microsoft\Edge\User Data\Default\Sessions\Session_13428800943336054 -> C:\Windows\Temp\EdgeAutoFillerProfile_20260718_063057_3b818b12\Default\Sessions\Session_13428800943336054: 另一个程序正在使用此文件，进程无法访问。
   [警告] 复制文件失败，已跳过: Tabs_13428800943498235，C:\Users\我的用户名\AppData\Local\Microsoft\Edge\User Data\Default\Sessions\Tabs_13428800943498235 -> C:\Windows\Temp\EdgeAutoFillerProfile_20260718_063057_3b818b12\Default\Sessions\Tabs_13428800943498235: 另一个程序正在使用此文件，进程无法访问。
   [配置] 已复制可选会话状态：WidevineCdm
   [提示] 临时配置目录已创建：C:\Windows\Temp\EdgeAutoFillerProfile_20260718_063057_3b818b12
   [警告] Cookies 文件未能复制到临时目录，可能需要重新登录。
   [配置] Edge user-data-dir: C:\Windows\Temp\EdgeAutoFillerProfile_20260718_063057_3b818b12
   [配置] Edge profile-directory: Default
   
   # 这里又等了一会儿
   
7月 18, 2026 6:31:04 上午 org.openqa.selenium.devtools.CdpVersionFinder findNearestMatch
警告: Unable to find CDP implementation matching 150
7月 18, 2026 6:31:04 上午 org.openqa.selenium.chromium.ChromiumDriver lambda$new$4
警告: Unable to find version of CDP to use for 150.0.4078.65. You may need to include a dependency on a specific version of the CDP using something similar to `org.seleniumhq.selenium:selenium-devtools-v86:4.40.0` where the version ("v86") matches the version of the chromium-based browser you're using and the version number of the artifact is the same as Selenium's.
   [配置] 浏览器已启动(配置: Default)
✅ 环境初始化完成

  # 发现他没有想以前的 edgedriver.exe 一样关掉所有 Edge 窗口, 而是新开了 1 个 Edge 窗口
  # Profile 用的是我的常用 Profile
  # 然而我在另一个 Edge 窗口登录了教务系统, 但是新开的 Edge 窗口并没有访问到原来窗口的 cookie, 在登录界面被拦住了

🌐 正在访问目标页面...
   [信息] 当前页面: 西南科技大学一站式网上服务大厅
   [信息] URL: https://cas.swust.edu.cn/authserver/login?service=https%3A%2F%2Fmatrix%2Edean%2Eswust%2Eedu%2Ecn%2FacadmicManager%2Findex%2Ecfm%3Fevent%3DstudentPortal%3ADEFAULT%5FEVENT

🔍 正在验证登录状态...
   [警告] 未检测到明确的登录标识
═══════════════════════════════════════
🐛 调试信息:
URL: https://cas.swust.edu.cn/authserver/login?service=https%3A%2F%2Fmatrix%2Edean%2Eswust%2Eedu%2Ecn%2FacadmicManager%2Findex%2Ecfm%3Fevent%3DstudentPortal%3ADEFAULT%5FEVENT
标题: 西南科技大学一站式网上服务大厅
═══════════════════════════════════════


❌ 程序执行异常: 登录验证失败，请手动登录后重新运行
java.lang.RuntimeException: 登录验证失败，请手动登录后重新运行
	at com.github.existed_name.courseevaluationautofiller.AutoEvaluationMain.initializeEnvironment(AutoEvaluationMain.java:111)
	at com.github.existed_name.courseevaluationautofiller.AutoEvaluationMain.main(AutoEvaluationMain.java:54)

按回车键关闭程序...

🔓 浏览器保持开启（手动关闭或设置 AUTO_CLOSE_BROWSER=true）
   [系统] 正在结束进程 PID: 39780
�ɹ�: ����ֹ PID Ϊ 39780 �Ľ��̡�

Process finished with exit code 0
```


### 2. 测试时关掉新开的 Edge 窗口

```shell
🔍 正在验证登录状态...
   [警告] 未检测到明确的登录标识
═══════════════════════════════════════
🐛 调试信息:

❌ 程序执行异常: invalid session id
Build info: version: '4.40.0', revision: 'b3333f1'
System info: os.name: 'Windows 11', os.arch: 'amd64', os.version: '10.0', java.version: '21.0.7'
Driver info: org.openqa.selenium.edge.EdgeDriver
Command: [1b5becdcdc87d39d2defa714b4b6e417, getCurrentUrl {}]
Capabilities {acceptInsecureCerts: false, browserName: MicrosoftEdge, browserVersion: 150.0.4078.65, fedcm:accounts: true, goog:processID: 25796, ms:edgeOptions: {debuggerAddress: localhost:52912}, msedge: {msedgedriverVersion: 150.0.4078.65 (7e26d29c1de8..., userDataDir: C:\Windows\Temp\EdgeAutoFil...}, networkConnectionEnabled: false, pageLoadStrategy: normal, platformName: windows, proxy: Proxy(), se:cdp: ws://localhost:52912/devtoo..., se:cdpVersion: 150.0.4078.65, setWindowRect: true, strictFileInteractability: false, timeouts: {implicit: 0, pageLoad: 300000, script: 30000}, unhandledPromptBehavior: dismiss and notify, webauthn:extension:credBlob: true, webauthn:extension:largeBlob: true, webauthn:extension:minPinLength: true, webauthn:extension:prf: true, webauthn:virtualAuthenticators: true}
Session ID: 1b5becdcdc87d39d2defa714b4b6e417
org.openqa.selenium.NoSuchSessionException: invalid session id
Build info: version: '4.40.0', revision: 'b3333f1'
System info: os.name: 'Windows 11', os.arch: 'amd64', os.version: '10.0', java.version: '21.0.7'
Driver info: org.openqa.selenium.edge.EdgeDriver
Command: [1b5becdcdc87d39d2defa714b4b6e417, getCurrentUrl {}]
Capabilities {acceptInsecureCerts: false, browserName: MicrosoftEdge, browserVersion: 150.0.4078.65, fedcm:accounts: true, goog:processID: 25796, ms:edgeOptions: {debuggerAddress: localhost:52912}, msedge: {msedgedriverVersion: 150.0.4078.65 (7e26d29c1de8..., userDataDir: C:\Windows\Temp\EdgeAutoFil...}, networkConnectionEnabled: false, pageLoadStrategy: normal, platformName: windows, proxy: Proxy(), se:cdp: ws://localhost:52912/devtoo..., se:cdpVersion: 150.0.4078.65, setWindowRect: true, strictFileInteractability: false, timeouts: {implicit: 0, pageLoad: 300000, script: 30000}, unhandledPromptBehavior: dismiss and notify, webauthn:extension:credBlob: true, webauthn:extension:largeBlob: true, webauthn:extension:minPinLength: true, webauthn:extension:prf: true, webauthn:virtualAuthenticators: true}
Session ID: 1b5becdcdc87d39d2defa714b4b6e417
	at org.openqa.selenium.remote.ErrorCodec.decode(ErrorCodec.java:169)
	at org.openqa.selenium.remote.codec.w3c.W3CHttpResponseCodec.decode(W3CHttpResponseCodec.java:142)
	at org.openqa.selenium.remote.codec.w3c.W3CHttpResponseCodec.decode(W3CHttpResponseCodec.java:49)
	at org.openqa.selenium.remote.HttpCommandExecutor.execute(HttpCommandExecutor.java:223)
	at org.openqa.selenium.remote.service.DriverCommandExecutor.invokeExecute(DriverCommandExecutor.java:216)
	at org.openqa.selenium.remote.service.DriverCommandExecutor.execute(DriverCommandExecutor.java:174)
	at org.openqa.selenium.remote.RemoteWebDriver.execute(RemoteWebDriver.java:601)
	at org.openqa.selenium.remote.RemoteWebDriver.execute(RemoteWebDriver.java:678)
	at org.openqa.selenium.remote.RemoteWebDriver.execute(RemoteWebDriver.java:682)
	at org.openqa.selenium.remote.RemoteWebDriver.getCurrentUrl(RemoteWebDriver.java:381)
	at com.github.existed_name.courseevaluationautofiller.core.BrowserManager.printDebugInfo(BrowserManager.java:314)
	at com.github.existed_name.courseevaluationautofiller.core.BrowserManager.verifyLoginStatus(BrowserManager.java:304)
	at com.github.existed_name.courseevaluationautofiller.AutoEvaluationMain.initializeEnvironment(AutoEvaluationMain.java:110)
	at com.github.existed_name.courseevaluationautofiller.AutoEvaluationMain.main(AutoEvaluationMain.java:54)

按回车键关闭程序...

# 这里就需要 2 次 Enter

🔓 浏览器保持开启（手动关闭或设置 AUTO_CLOSE_BROWSER=true）
   [系统] 正在结束进程 PID: 25256
�ɹ�: ����ֹ PID Ϊ 25256 �Ľ��̡�

Process finished with exit code 0
```


### 3. 我以为是新开的 Edge 窗口没有用到旧窗口的 cookie, 就把所有窗口关掉, 但不行

```shell
🚀 开始初始化自动化环境...
👲 当前系统用户名: 我的用户名
   [系统] 正在结束使用 user-data-dir 的 msedge.exe: C:\Users\我的用户名\AppData\Local\Microsoft\Edge\User Data
   [系统] 正在结束进程: msedgedriver.exe
����: û���ҵ����� "msedgedriver.exe"��
   [系统] 进程处理完成: msedgedriver.exe
   [警告] 等待 Edge 进程释放超时，继续尝试启动...
   [警告] Cookies 文件锁未在超时时间内释放，将尝试复制（可能被跳过）。
   [警告] 当前用户主目录包含非 ASCII 字符，Selenium Manager 默认缓存路径可能异常。
   [建议] 请手动设置环境变量：SE_CACHE_PATH=C:\ProgramData\SeleniumCache
   [建议] 设置后重新运行程序，可避免驱动下载/解压阶段的中文路径问题。
   [配置] 原始用户数据目录: C:\Users\我的用户名\AppData\Local\Microsoft\Edge\User Data
   [配置] 路径为纯 ASCII: false
   [配置] ASCII 临时目录复制开关: true
   [提示] 检测到用户数据目录包含非 ASCII 字符：C:\Users\我的用户名\AppData\Local\Microsoft\Edge\User Data
   [提示] 正在将必要配置复制到纯 ASCII 临时目录...
   [配置] 回退到 Windows 临时目录：C:\Windows\Temp
   
   ######## 为什么要复制 cookie 文件, 不直接像之前的版本一样复用 ? ##########
   
   [警告] 复制文件失败，已跳过: Cookies，C:\Users\我的用户名\AppData\Local\Microsoft\Edge\User Data\Default\Network\Cookies -> C:\Windows\Temp\EdgeAutoFillerProfile_20260718_064119_15b2e601\Default\Network\Cookies: 另一个程序正在使用此文件，进程无法访问。
   [配置] 已复制可选会话状态：WidevineCdm
   [提示] 临时配置目录已创建：C:\Windows\Temp\EdgeAutoFillerProfile_20260718_064119_15b2e601
   [配置] Edge user-data-dir: C:\Windows\Temp\EdgeAutoFillerProfile_20260718_064119_15b2e601
   [配置] Edge profile-directory: Default
   [警告] Cookies 文件未能复制到临时目录，可能需要重新登录。
7月 18, 2026 6:41:27 上午 org.openqa.selenium.devtools.CdpVersionFinder findNearestMatch
警告: Unable to find CDP implementation matching 150
7月 18, 2026 6:41:27 上午 org.openqa.selenium.chromium.ChromiumDriver lambda$new$4
警告: Unable to find version of CDP to use for 150.0.4078.65. You may need to include a dependency on a specific version of the CDP using something similar to `org.seleniumhq.selenium:selenium-devtools-v86:4.40.0` where the version ("v86") matches the version of the chromium-based browser you're using and the version number of the artifact is the same as Selenium's.
   [配置] 浏览器已启动(配置: Default)
```


