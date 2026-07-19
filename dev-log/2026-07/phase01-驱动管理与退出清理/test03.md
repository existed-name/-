## 第 2 轮修复的效果

```shell
Active code page: 65001
╔═══════════════════════════════════════════════╗
║                 课程评价收割机                ║
║         https://github.com/existed-name       ║
╚═══════════════════════════════════════════════╝

🚀 开始初始化自动化环境...
   [系统] 正在结束进程: msedge.exe
����: û���ҵ����� "msedge.exe"��
   [系统] 进程处理完成: msedge.exe
   [系统] 正在结束进程: msedgedriver.exe
����: û���ҵ����� "msedgedriver.exe"��
   [系统] 进程处理完成: msedgedriver.exe
   [警告] 当前用户主目录包含非 ASCII 字符，Selenium Manager 默认缓存路径可能异常。
   [建议] 请手动设置环境变量：SE_CACHE_PATH=C:\SeleniumCache
   [建议] 设置后重新运行程序，可避免驱动下载/解压阶段的中文路径问题。
👲 当前系统用户名: 我的用户名

   ############## 还是只打开了 Edge 首页, 没进入教务系统 #############

   ############## 这里卡了几十秒才出来 #############

❌ 程序执行异常: Could not start a new session. Response code 500. Message: session not created: DevToolsActivePort file doesn't exist 
Host info: host: '我的用户名', ip: 'My-IP'
Build info: version: '4.40.0', revision: 'b3333f1'
System info: os.name: 'Windows 11', os.arch: 'amd64', os.version: '10.0', java.version: '21.0.7'
Driver info: org.openqa.selenium.edge.EdgeDriver
Command: [null, newSession {capabilities=[Capabilities {browserName: MicrosoftEdge, ms:edgeOptions: {args: [--disable-blink-features=Au..., --disable-infobars, --start-maximized, --remote-allow-origins=*, --edge-skip-compat-layer-re..., user-data-dir=C:\Users\我的用户名..., profile-directory=Default], binary: C:\Program Files (x86)\Micr..., excludeSwitches: [enable-automation], extensions: []}}]}]
org.openqa.selenium.SessionNotCreatedException: Could not start a new session. Response code 500. Message: session not created: DevToolsActivePort file doesn't exist 
Host info: host: '我的用户名', ip: 'My-IP'
Build info: version: '4.40.0', revision: 'b3333f1'
System info: os.name: 'Windows 11', os.arch: 'amd64', os.version: '10.0', java.version: '21.0.7'
Driver info: org.openqa.selenium.edge.EdgeDriver
Command: [null, newSession {capabilities=[Capabilities {browserName: MicrosoftEdge, ms:edgeOptions: {args: [--disable-blink-features=Au..., --disable-infobars, --start-maximized, --remote-allow-origins=*, --edge-skip-compat-layer-re..., user-data-dir=C:\Users\我的用户名..., profile-directory=Default], binary: C:\Program Files (x86)\Micr..., excludeSwitches: [enable-automation], extensions: []}}]}]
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
	at com.github.existed_name.courseevaluationautofiller.core.BrowserManager.startEdgeDriver(BrowserManager.java:145)
	at com.github.existed_name.courseevaluationautofiller.core.BrowserManager.configureBrowser(BrowserManager.java:82)
	at com.github.existed_name.courseevaluationautofiller.core.BrowserManager.initEnvironment(BrowserManager.java:60)
	at com.github.existed_name.courseevaluationautofiller.AutoEvaluationMain.initializeEnvironment(AutoEvaluationMain.java:107)
	at com.github.existed_name.courseevaluationautofiller.AutoEvaluationMain.main(AutoEvaluationMain.java:54)

按回车键关闭程序...

🔓 浏览器保持开启（手动关闭或设置 AUTO_CLOSE_BROWSER=true）
   [系统] 正在结束进程: msedgedriver.exe
����: û���ҵ����� "msedgedriver.exe"��
   [系统] 进程处理完成: msedgedriver.exe

Process finished with exit code 0
```


