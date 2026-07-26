# 第 2 轮测试

* 忘了提醒你, test01、02 均打开了新 Edge 窗口( 新的实例 ), 但是没有进入教务系统( 应该是新 bug, 上一阶段都完全可以跑通 )

```shell
D:\Users\Programming\Java-Development\JDK21\bin\java.exe "-javaagent:D:\Users\Programming\IDE\IntelliJ IDEA\lib\idea_rt.jar=60593" -Dfile.encoding=UTF-8 -Dsun.stdout.encoding=UTF-8 -Dsun.stderr.encoding=UTF-8 -classpath D:\Users\Programming\GitHub-Projects\Course-Evaluation-AutoFiller\target\classes;D:\Users\Programming\Project-Manager\Apache-Maven\MavenRepository\org\seleniumhq\selenium\selenium-java\4.40.0\selenium-java-4.40.0.jar;D:\Users\Programming\Project-Manager\Apache-Maven\MavenRepository\org\seleniumhq\selenium\selenium-api\4.40.0\selenium-api-4.40.0.jar;D:\Users\Programming\Project-Manager\Apache-Maven\MavenRepository\org\jspecify\jspecify\1.0.0\jspecify-1.0.0.jar;D:\Users\Programming\Project-Manager\Apache-Maven\MavenRepository\org\seleniumhq\selenium\selenium-chrome-driver\4.40.0\selenium-chrome-driver-4.40.0.jar;D:\Users\Programming\Project-Manager\Apache-Maven\MavenRepository\com\google\auto\service\auto-service-annotations\1.1.1\auto-service-annotations-1.1.1.jar;D:\Users\Programming\Project-Manager\Apache-Maven\MavenRepository\org\seleniumhq\selenium\selenium-chromium-driver\4.40.0\selenium-chromium-driver-4.40.0.jar;D:\Users\Programming\Project-Manager\Apache-Maven\MavenRepository\org\seleniumhq\selenium\selenium-json\4.40.0\selenium-json-4.40.0.jar;D:\Users\Programming\Project-Manager\Apache-Maven\MavenRepository\org\seleniumhq\selenium\selenium-manager\4.40.0\selenium-manager-4.40.0.jar;D:\Users\Programming\Project-Manager\Apache-Maven\MavenRepository\org\seleniumhq\selenium\selenium-devtools-v142\4.40.0\selenium-devtools-v142-4.40.0.jar;D:\Users\Programming\Project-Manager\Apache-Maven\MavenRepository\org\seleniumhq\selenium\selenium-devtools-v143\4.40.0\selenium-devtools-v143-4.40.0.jar;D:\Users\Programming\Project-Manager\Apache-Maven\MavenRepository\org\seleniumhq\selenium\selenium-devtools-v144\4.40.0\selenium-devtools-v144-4.40.0.jar;D:\Users\Programming\Project-Manager\Apache-Maven\MavenRepository\org\seleniumhq\selenium\selenium-edge-driver\4.40.0\selenium-edge-driver-4.40.0.jar;D:\Users\Programming\Project-Manager\Apache-Maven\MavenRepository\org\seleniumhq\selenium\selenium-firefox-driver\4.40.0\selenium-firefox-driver-4.40.0.jar;D:\Users\Programming\Project-Manager\Apache-Maven\MavenRepository\org\seleniumhq\selenium\selenium-http\4.40.0\selenium-http-4.40.0.jar;D:\Users\Programming\Project-Manager\Apache-Maven\MavenRepository\org\seleniumhq\selenium\selenium-ie-driver\4.40.0\selenium-ie-driver-4.40.0.jar;D:\Users\Programming\Project-Manager\Apache-Maven\MavenRepository\org\seleniumhq\selenium\selenium-remote-driver\4.40.0\selenium-remote-driver-4.40.0.jar;D:\Users\Programming\Project-Manager\Apache-Maven\MavenRepository\com\google\guava\guava\33.5.0-jre\guava-33.5.0-jre.jar;D:\Users\Programming\Project-Manager\Apache-Maven\MavenRepository\com\google\guava\failureaccess\1.0.3\failureaccess-1.0.3.jar;D:\Users\Programming\Project-Manager\Apache-Maven\MavenRepository\com\google\guava\listenablefuture\9999.0-empty-to-avoid-conflict-with-guava\listenablefuture-9999.0-empty-to-avoid-conflict-with-guava.jar;D:\Users\Programming\Project-Manager\Apache-Maven\MavenRepository\com\google\errorprone\error_prone_annotations\2.41.0\error_prone_annotations-2.41.0.jar;D:\Users\Programming\Project-Manager\Apache-Maven\MavenRepository\com\google\j2objc\j2objc-annotations\3.1\j2objc-annotations-3.1.jar;D:\Users\Programming\Project-Manager\Apache-Maven\MavenRepository\io\opentelemetry\opentelemetry-api\1.58.0\opentelemetry-api-1.58.0.jar;D:\Users\Programming\Project-Manager\Apache-Maven\MavenRepository\io\opentelemetry\opentelemetry-context\1.58.0\opentelemetry-context-1.58.0.jar;D:\Users\Programming\Project-Manager\Apache-Maven\MavenRepository\io\opentelemetry\opentelemetry-common\1.58.0\opentelemetry-common-1.58.0.jar;D:\Users\Programming\Project-Manager\Apache-Maven\MavenRepository\io\opentelemetry\opentelemetry-exporter-logging\1.58.0\opentelemetry-exporter-logging-1.58.0.jar;D:\Users\Programming\Project-Manager\Apache-Maven\MavenRepository\io\opentelemetry\opentelemetry-sdk-common\1.58.0\opentelemetry-sdk-common-1.58.0.jar;D:\Users\Programming\Project-Manager\Apache-Maven\MavenRepository\io\opentelemetry\opentelemetry-sdk-extension-autoconfigure-spi\1.58.0\opentelemetry-sdk-extension-autoconfigure-spi-1.58.0.jar;D:\Users\Programming\Project-Manager\Apache-Maven\MavenRepository\io\opentelemetry\opentelemetry-sdk-extension-autoconfigure\1.58.0\opentelemetry-sdk-extension-autoconfigure-1.58.0.jar;D:\Users\Programming\Project-Manager\Apache-Maven\MavenRepository\io\opentelemetry\opentelemetry-sdk-trace\1.58.0\opentelemetry-sdk-trace-1.58.0.jar;D:\Users\Programming\Project-Manager\Apache-Maven\MavenRepository\io\opentelemetry\opentelemetry-sdk\1.58.0\opentelemetry-sdk-1.58.0.jar;D:\Users\Programming\Project-Manager\Apache-Maven\MavenRepository\io\opentelemetry\opentelemetry-sdk-metrics\1.58.0\opentelemetry-sdk-metrics-1.58.0.jar;D:\Users\Programming\Project-Manager\Apache-Maven\MavenRepository\io\opentelemetry\opentelemetry-sdk-logs\1.58.0\opentelemetry-sdk-logs-1.58.0.jar;D:\Users\Programming\Project-Manager\Apache-Maven\MavenRepository\net\bytebuddy\byte-buddy\1.18.4\byte-buddy-1.18.4.jar;D:\Users\Programming\Project-Manager\Apache-Maven\MavenRepository\org\seleniumhq\selenium\selenium-os\4.40.0\selenium-os-4.40.0.jar;D:\Users\Programming\Project-Manager\Apache-Maven\MavenRepository\org\seleniumhq\selenium\selenium-safari-driver\4.40.0\selenium-safari-driver-4.40.0.jar;D:\Users\Programming\Project-Manager\Apache-Maven\MavenRepository\org\seleniumhq\selenium\selenium-support\4.40.0\selenium-support-4.40.0.jar;D:\Users\Programming\Project-Manager\Apache-Maven\MavenRepository\org\slf4j\slf4j-simple\2.0.17\slf4j-simple-2.0.17.jar;D:\Users\Programming\Project-Manager\Apache-Maven\MavenRepository\org\slf4j\slf4j-api\2.0.17\slf4j-api-2.0.17.jar com.github.existed_name.courseevaluationautofiller.AutoEvaluationMain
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
   [建议] 设置后重新运行程序，可避免驱动下载/解压阶段的中文路径问题。
   [配置] 原始用户数据目录: C:\Users\我的用户名\AppData\Local\Microsoft\Edge\User Data
   [配置] 路径为纯 ASCII: false
   [配置] ASCII 配置目录重定向开关: false
   [信息] 用户数据目录包含非 ASCII 字符，重定向已关闭，将直连原始目录。
   [配置] Edge user-data-dir: C:\Users\我的用户名\AppData\Local\Microsoft\Edge\User Data
   [配置] Edge profile-directory: Default

# 卡了一会儿, Edge 开启、不打开教务系统窗口

═══════════════════════════════════════════
❌ 浏览器启动失败
═══════════════════════════════════════════
  可能的原因：
  1. Microsoft Edge 版本过旧，请更新到最新版
  2. 杀毒软件/防火墙阻止了自动化程序
  3. Microsoft Edge 正在运行，导致 user-data-dir 被锁定（请关闭所有 Edge 窗口后重试）
  4. 系统环境异常（请重启电脑后重试）

  建议操作：
  • 更新 Edge: edge://settings/help
  • 以管理员身份运行本程序
  • 临时关闭杀毒软件后重试
  • 关闭所有 Edge 窗口后重试
  • 查阅文档: docs/Release-Notes.md
═══════════════════════════════════════════


❌ 程序执行异常: Could not start a new session. Response code 500. Message: session not created: Chrome instance exited. Examine ChromeDriver verbose log to determine the cause. 
Host info: host: '我的用户名', ip: 'My-IP'
Build info: version: '4.40.0', revision: 'b3333f1'
System info: os.name: 'Windows 11', os.arch: 'amd64', os.version: '10.0', java.version: '21.0.7'
Driver info: org.openqa.selenium.edge.EdgeDriver
Command: [null, newSession {capabilities=[Capabilities {browserName: MicrosoftEdge, ms:edgeOptions: {args: [--disable-blink-features=Au..., --disable-infobars, --start-maximized, --remote-allow-origins=*, --edge-skip-compat-layer-re..., --no-sandbox, --disable-dev-shm-usage, --user-data-dir=C:\Users\我的用户名..., --profile-directory=Default], binary: C:\Program Files (x86)\Micr..., excludeSwitches: [enable-automation], extensions: []}}]}]
org.openqa.selenium.SessionNotCreatedException: Could not start a new session. Response code 500. Message: session not created: Chrome instance exited. Examine ChromeDriver verbose log to determine the cause. 
Host info: host: '我的用户名', ip: 'My-IP'
Build info: version: '4.40.0', revision: 'b3333f1'
System info: os.name: 'Windows 11', os.arch: 'amd64', os.version: '10.0', java.version: '21.0.7'
Driver info: org.openqa.selenium.edge.EdgeDriver
Command: [null, newSession {capabilities=[Capabilities {browserName: MicrosoftEdge, ms:edgeOptions: {args: [--disable-blink-features=Au..., --disable-infobars, --start-maximized, --remote-allow-origins=*, --edge-skip-compat-layer-re..., --no-sandbox, --disable-dev-shm-usage, --user-data-dir=C:\Users\我的用户名..., --profile-directory=Default], binary: C:\Program Files (x86)\Micr..., excludeSwitches: [enable-automation], extensions: []}}]}]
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
	at com.github.existed_name.courseevaluationautofiller.core.BrowserManager.startEdgeDriver(BrowserManager.java:164)
	at com.github.existed_name.courseevaluationautofiller.core.BrowserManager.configureBrowser(BrowserManager.java:95)
	at com.github.existed_name.courseevaluationautofiller.core.BrowserManager.initEnvironment(BrowserManager.java:66)
	at com.github.existed_name.courseevaluationautofiller.AutoEvaluationMain.initializeEnvironment(AutoEvaluationMain.java:107)
	at com.github.existed_name.courseevaluationautofiller.AutoEvaluationMain.main(AutoEvaluationMain.java:54)

按回车键关闭程序...



Process finished with exit code 0
```
