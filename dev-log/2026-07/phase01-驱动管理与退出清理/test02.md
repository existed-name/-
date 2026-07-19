## 第 1 轮修复的效果

```shell
Active code page: 65001
╔═══════════════════════════════════════════════╗
║                 课程评价收割机                ║
║         https://github.com/existed-name       ║
╚═══════════════════════════════════════════════╝

🚀 开始初始化自动化环境...
   [系统] 正在结束进程: msedge.exe
�ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 30392��
�ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 20244��
�ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 22916��
�ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 31456��
�ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 12004��
�ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 3696��
�ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 13572��
�ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 33372��
�ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 34264��
�ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 27564��
�ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 14056��
�ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 14876��
�ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 35972��
�ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 30968��
   [系统] 进程处理完成: msedge.exe
   [系统] 正在结束进程: msedgedriver.exe
����: û���ҵ����� "msedgedriver.exe"��
   [系统] 进程处理完成: msedgedriver.exe
👲 当前系统用户名: 我的用户名
   [提示] 检测到用户数据目录包含非 ASCII 字符：C:\Users\我的用户名\AppData\Local\Microsoft\Edge\User Data
   
   ############## 这里卡了几十秒才出来 #############
   
   [提示] 沙箱模式启动失败，尝试禁用沙箱后重新启动浏览器...
   [系统] 正在结束进程: msedge.exe
����: û���ҵ����� "msedge.exe"��
   [系统] 进程处理完成: msedge.exe
   [系统] 正在结束进程: msedgedriver.exe
����: û���ҵ����� "msedgedriver.exe"��
   [系统] 进程处理完成: msedgedriver.exe
   
   ############## 又卡了几十秒才出来 #############

❌ 程序执行异常: Could not start a new session. Response code 500. Message: session not created: DevToolsActivePort file doesn't exist 
Host info: host: '我的用户名', ip: 'My-IP'
Build info: version: '4.40.0', revision: 'b3333f1'
System info: os.name: 'Windows 11', os.arch: 'amd64', os.version: '10.0', java.version: '21.0.7'
Driver info: org.openqa.selenium.edge.EdgeDriver
Command: [null, newSession {capabilities=[Capabilities {browserName: MicrosoftEdge, ms:edgeOptions: {args: [--disable-blink-features=Au..., --disable-infobars, --start-maximized, --remote-allow-origins=*, user-data-dir=C:\Users\我的用户名..., profile-directory=Default, --no-sandbox], binary: C:\Program Files (x86)\Micr..., excludeSwitches: [enable-automation], extensions: []}}]}]
org.openqa.selenium.SessionNotCreatedException: Could not start a new session. Response code 500. Message: session not created: DevToolsActivePort file doesn't exist 
Host info: host: '我的用户名', ip: 'My-IP'
Build info: version: '4.40.0', revision: 'b3333f1'
System info: os.name: 'Windows 11', os.arch: 'amd64', os.version: '10.0', java.version: '21.0.7'
Driver info: org.openqa.selenium.edge.EdgeDriver
Command: [null, newSession {capabilities=[Capabilities {browserName: MicrosoftEdge, ms:edgeOptions: {args: [--disable-blink-features=Au..., --disable-infobars, --start-maximized, --remote-allow-origins=*, user-data-dir=C:\Users\我的用户名..., profile-directory=Default, --no-sandbox], binary: C:\Program Files (x86)\Micr..., excludeSwitches: [enable-automation], extensions: []}}]}]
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
	at com.github.existed_name.courseevaluationautofiller.core.BrowserManager.startEdgeDriver(BrowserManager.java:142)
	at com.github.existed_name.courseevaluationautofiller.core.BrowserManager.configureBrowser(BrowserManager.java:102)
	at com.github.existed_name.courseevaluationautofiller.core.BrowserManager.initEnvironment(BrowserManager.java:56)
	at com.github.existed_name.courseevaluationautofiller.AutoEvaluationMain.initializeEnvironment(AutoEvaluationMain.java:107)
	at com.github.existed_name.courseevaluationautofiller.AutoEvaluationMain.main(AutoEvaluationMain.java:54)

按回车键关闭程序...


🔓 浏览器保持开启（手动关闭或设置 AUTO_CLOSE_BROWSER=true）
   [系统] 正在结束进程: msedgedriver.exe
����: û���ҵ����� "msedgedriver.exe"��
   [系统] 进程处理完成: msedgedriver.exe

Process finished with exit code 0
```



