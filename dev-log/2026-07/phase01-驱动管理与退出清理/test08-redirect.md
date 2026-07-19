## 第 7 轮修复的效果

* v1.0.0 直接用的本地数据目录
* v1.0.1 phase1 前几次测试都是把本地数据目录复制到非 ASCII 路径, 避免警告
* 但始终打开 Edge 都需要登录教务系统( cookie 丢了? )
* 这 1 轮测试 2 次, 打开了 2 个 Edge, 都没有保留教务系统的登录状态

```shell
Active code page: 65001
╔═══════════════════════════════════════════════╗
║                  课程评价收割机                 ║
║         https://github.com/existed-name       ║
╚═══════════════════════════════════════════════╝

🚀 开始初始化自动化环境...
👲 当前系统用户名: 我的用户名
   [系统] 正在结束进程: msedgedriver.exe
����: û���ҵ����� "msedgedriver.exe"��
   [系统] 进程处理完成: msedgedriver.exe
   [警告] 当前用户主目录包含非 ASCII 字符，Selenium Manager 默认缓存路径可能异常。
   [建议] 请手动设置环境变量：SE_CACHE_PATH=C:\ProgramData\SeleniumCache
   [建议] 设置后重新运行程序，可避免驱动下载/解压阶段的中文路径问题。
   [配置] 原始用户数据目录: C:\Users\我的用户名\AppData\Local\Microsoft\Edge\User Data
   [配置] 路径为纯 ASCII: false
   [配置] ASCII 配置目录重定向开关: false
   [信息] 用户数据目录包含非 ASCII 字符，重定向已关闭，将直连原始目录。
   [配置] Edge user-data-dir: C:\Users\我的用户名\AppData\Local\Microsoft\Edge\User Data
   [配置] Edge profile-directory: Default
   [提示] 浏览器首次启动失败：Could not start a new session. Response code 500. Message: session not created: Chrome instance exited. Examine ChromeDriver verbose log to determine the cause. 
Host info: host: '我的用户名', ip: 'My-IP'
Build info: version: '4.40.0', revision: 'b3333f1'
System info: os.name: 'Windows 11', os.arch: 'amd64', os.version: '10.0', java.version: '21.0.7'
Driver info: org.openqa.selenium.edge.EdgeDriver
Command: [null, newSession {capabilities=[Capabilities {browserName: MicrosoftEdge, ms:edgeOptions: {args: [--disable-blink-features=Au..., --disable-infobars, --start-maximized, --remote-allow-origins=*, --edge-skip-compat-layer-re..., --user-data-dir=C:\Users\春木..., --profile-directory=Default], binary: C:\Program Files (x86)\Micr..., excludeSwitches: [enable-automation], extensions: []}}]}]
   [提示] 正在清理残留进程并禁用沙箱后重试...
   [系统] 正在结束使用 user-data-dir 的 msedge.exe: C:\Users\我的用户名\AppData\Local\Microsoft\Edge\User Data
   [配置] Edge user-data-dir: C:\Users\我的用户名\AppData\Local\Microsoft\Edge\User Data
   [配置] Edge profile-directory: Default

❌ 程序执行异常: Could not start a new session. Response code 500. Message: session not created: Chrome instance exited. Examine ChromeDriver verbose log to determine the cause. 
Host info: host: '我的用户名', ip: 'My-IP'
Build info: version: '4.40.0', revision: 'b3333f1'
System info: os.name: 'Windows 11', os.arch: 'amd64', os.version: '10.0', java.version: '21.0.7'
Driver info: org.openqa.selenium.edge.EdgeDriver
Command: [null, newSession {capabilities=[Capabilities {browserName: MicrosoftEdge, ms:edgeOptions: {args: [--disable-blink-features=Au..., --disable-infobars, --start-maximized, --remote-allow-origins=*, --edge-skip-compat-layer-re..., --user-data-dir=C:\Users\春木..., --profile-directory=Default, --no-sandbox], binary: C:\Program Files (x86)\Micr..., excludeSwitches: [enable-automation], extensions: []}}]}]
org.openqa.selenium.SessionNotCreatedException: Could not start a new session. Response code 500. Message: session not created: Chrome instance exited. Examine ChromeDriver verbose log to determine the cause. 
Host info: host: '我的用户名', ip: 'My-IP'
Build info: version: '4.40.0', revision: 'b3333f1'
System info: os.name: 'Windows 11', os.arch: 'amd64', os.version: '10.0', java.version: '21.0.7'
Driver info: org.openqa.selenium.edge.EdgeDriver
Command: [null, newSession {capabilities=[Capabilities {browserName: MicrosoftEdge, ms:edgeOptions: {args: [--disable-blink-features=Au..., --disable-infobars, --start-maximized, --remote-allow-origins=*, --edge-skip-compat-layer-re..., --user-data-dir=C:\Users\春木..., --profile-directory=Default, --no-sandbox], binary: C:\Program Files (x86)\Micr..., excludeSwitches: [enable-automation], extensions: []}}]}]
	at org.openqa.selenium.remote.ProtocolHandshake.createSession(ProtocolHandshake.java:114)
	at org.openqa.selenium.remote.ProtocolHandshake.createSession(ProtocolHandshake.java:75)
	at org.openqa.selenium.remote.ProtocolHandshake.createSession(ProtocolHandshake.java:61)
	at org.openqa.selenium.remote.HttpCommandExecutor.execute(HttpCommandExecutor.java:195)
	at org.openqa.selenium.remote.service.DriverCommandExecutor.invokeExecute(DriverCommandExecutor.java:216)
	at org.openqa.selenium.remote.service.DriverCommandExecutor.execute(DriverCommandExecutor.java:174)
	at org.openqa.selenium.remote.RemoteWebDriver.execute(RemoteWebDriver.java:601)
	at org.openqa.selenium.remote.RemoteWebDriver.startSession(RemoteWebDriver.java:286)
	at org.openqa.selenium.remote.RemoteWebDriver.<init>(RemoteWebDriver.java:209)
	at org.openqa.selenium.chromium.ChromiumDriver.<init>(ChromiumDriver.java:115)
	at org.openqa.selenium.edge.EdgeDriver.<init>(EdgeDriver.java:64)
	at org.openqa.selenium.edge.EdgeDriver.<init>(EdgeDriver.java:52)
	at org.openqa.selenium.edge.EdgeDriver.<init>(EdgeDriver.java:48)
	at com.github.existed_name.courseevaluationautofiller.core.BrowserManager.startEdgeDriver(BrowserManager.java:167)
	at com.github.existed_name.courseevaluationautofiller.core.BrowserManager.configureBrowser(BrowserManager.java:115)
	at com.github.existed_name.courseevaluationautofiller.core.BrowserManager.initEnvironment(BrowserManager.java:66)
	at com.github.existed_name.courseevaluationautofiller.AutoEvaluationMain.initializeEnvironment(AutoEvaluationMain.java:107)
	at com.github.existed_name.courseevaluationautofiller.AutoEvaluationMain.main(AutoEvaluationMain.java:54)
	Suppressed: org.openqa.selenium.SessionNotCreatedException: Could not start a new session. Response code 500. Message: session not created: Chrome instance exited. Examine ChromeDriver verbose log to determine the cause. 
Host info: host: '我的用户名', ip: 'My-IP'
Build info: version: '4.40.0', revision: 'b3333f1'
System info: os.name: 'Windows 11', os.arch: 'amd64', os.version: '10.0', java.version: '21.0.7'
Driver info: org.openqa.selenium.edge.EdgeDriver
Command: [null, newSession {capabilities=[Capabilities {browserName: MicrosoftEdge, ms:edgeOptions: {args: [--disable-blink-features=Au..., --disable-infobars, --start-maximized, --remote-allow-origins=*, --edge-skip-compat-layer-re..., --user-data-dir=C:\Users\春木..., --profile-directory=Default], binary: C:\Program Files (x86)\Micr..., excludeSwitches: [enable-automation], extensions: []}}]}]
		at org.openqa.selenium.remote.ProtocolHandshake.createSession(ProtocolHandshake.java:114)
		at org.openqa.selenium.remote.ProtocolHandshake.createSession(ProtocolHandshake.java:75)
		at org.openqa.selenium.remote.ProtocolHandshake.createSession(ProtocolHandshake.java:61)
		at org.openqa.selenium.remote.HttpCommandExecutor.execute(HttpCommandExecutor.java:195)
		at org.openqa.selenium.remote.service.DriverCommandExecutor.invokeExecute(DriverCommandExecutor.java:216)
		at org.openqa.selenium.remote.service.DriverCommandExecutor.execute(DriverCommandExecutor.java:174)
		at org.openqa.selenium.remote.RemoteWebDriver.execute(RemoteWebDriver.java:601)
		at org.openqa.selenium.remote.RemoteWebDriver.startSession(RemoteWebDriver.java:286)
		at org.openqa.selenium.remote.RemoteWebDriver.<init>(RemoteWebDriver.java:209)
		at org.openqa.selenium.chromium.ChromiumDriver.<init>(ChromiumDriver.java:115)
		at org.openqa.selenium.edge.EdgeDriver.<init>(EdgeDriver.java:64)
		at org.openqa.selenium.edge.EdgeDriver.<init>(EdgeDriver.java:52)
		at org.openqa.selenium.edge.EdgeDriver.<init>(EdgeDriver.java:48)
		at com.github.existed_name.courseevaluationautofiller.core.BrowserManager.startEdgeDriver(BrowserManager.java:167)
		at com.github.existed_name.courseevaluationautofiller.core.BrowserManager.configureBrowser(BrowserManager.java:89)
		... 3 more

按回车键关闭程序...



Process finished with exit code 0
```





