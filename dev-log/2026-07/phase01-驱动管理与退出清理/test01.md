## 运行效果

1. IDEA Terminal 逐步输出(感觉有点慢)
2. 已打开的 Edge 被关闭
3. 过一会儿 Edge 被打开, 但是停在主页面, 没打开教务系统
4. 最后报错了
5. 全程的 Terminal 输出如下

    ```shell
    Active code page: 65001
    ╔═══════════════════════════════════════════════╗
    ║                 课程评价收割机                ║
    ║         https://github.com/existed-name       ║
    ╚═══════════════════════════════════════════════╝
    
    🚀 开始初始化自动化环境...
       [系统] 正在结束进程: msedge.exe
    �ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 28404��
    �ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 8300��
    �ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 35676��
    �ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 37736��
    �ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 33824��
    �ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 7688��
    �ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 33028��
    �ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 2196��
    �ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 20728��
    �ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 35624��
    �ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 27616��
       [系统] 进程处理完成: msedge.exe
       [系统] 正在结束进程: msedgedriver.exe
    ����: û���ҵ����� "msedgedriver.exe"��
       [系统] 进程处理完成: msedgedriver.exe
    👲 当前系统用户名: User-Name
    
    ❌ 程序执行异常: Could not start a new session. Response code 500. Message: session not created: DevToolsActivePort file doesn't exist 
    Host info: host: 'User-Name', ip: 'My-IP'
    Build info: version: '4.40.0', revision: 'b3333f1'
    System info: os.name: 'Windows 11', os.arch: 'amd64', os.version: '10.0', java.version: '21.0.7'
    Driver info: org.openqa.selenium.edge.EdgeDriver
    Command: [null, newSession {capabilities=[Capabilities {browserName: MicrosoftEdge, ms:edgeOptions: {args: [--disable-blink-features=Au..., --disable-infobars, --start-maximized, --remote-allow-origins=*, user-data-dir=C:\Users\User-Name..., profile-directory=Default], binary: C:\Program Files (x86)\Micr..., excludeSwitches: [enable-automation], extensions: []}}]}]
    org.openqa.selenium.SessionNotCreatedException: Could not start a new session. Response code 500. Message: session not created: DevToolsActivePort file doesn't exist 
    Host info: host: 'User-Name', ip: 'My-IP'
    Build info: version: '4.40.0', revision: 'b3333f1'
    System info: os.name: 'Windows 11', os.arch: 'amd64', os.version: '10.0', java.version: '21.0.7'
    Driver info: org.openqa.selenium.edge.EdgeDriver
    Command: [null, newSession {capabilities=[Capabilities {browserName: MicrosoftEdge, ms:edgeOptions: {args: [--disable-blink-features=Au..., --disable-infobars, --start-maximized, --remote-allow-origins=*, user-data-dir=C:\Users\User-Name..., profile-directory=Default], binary: C:\Program Files (x86)\Micr..., excludeSwitches: [enable-automation], extensions: []}}]}]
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
        at com.github.existed_name.courseevaluationautofiller.core.BrowserManager.configureBrowser(BrowserManager.java:75)
        at com.github.existed_name.courseevaluationautofiller.core.BrowserManager.initEnvironment(BrowserManager.java:48)
        at com.github.existed_name.courseevaluationautofiller.AutoEvaluationMain.initializeEnvironment(AutoEvaluationMain.java:107)
        at com.github.existed_name.courseevaluationautofiller.AutoEvaluationMain.main(AutoEvaluationMain.java:54)
        
    按回车键关闭程序...
    ```

6. 我再试一次

    ```shell
    🚀 开始初始化自动化环境...
       [系统] 正在结束进程: msedge.exe
    �ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 26916��
    �ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 6908��
    �ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 27788��
    �ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 14060��
    �ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 10436��
    �ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 4340��
    �ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 23420��
    �ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 27544��
    �ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 23000��
    �ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 36628��
    �ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 21488��
    �ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 27876��
    �ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 34056��
    �ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 12188��
    �ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 18804��
    �ɹ�: ����ֹ���� "msedge.exe"���� PID Ϊ 2024��
       [系统] 进程处理完成: msedge.exe
       [系统] 正在结束进程: msedgedriver.exe
    ����: û���ҵ����� "msedgedriver.exe"��
       [系统] 进程处理完成: msedgedriver.exe
    👲 当前系统用户名: User-Name    # 就是在这里, 打开了 Edge 主页面, 但是一直卡在那里, 然后就报错了
    
    ❌ 程序执行异常: Could not start a new session. Response code 500. Message: session not created: DevToolsActivePort file doesn't exist 
    Host info: host: 'User-Name', ip: 'My-IP'
    Build info: version: '4.40.0', revision: 'b3333f1'
    System info: os.name: 'Windows 11', os.arch: 'amd64', os.version: '10.0', java.version: '21.0.7'
    Driver info: org.openqa.selenium.edge.EdgeDriver
    Command: [null, newSession {capabilities=[Capabilities {browserName: MicrosoftEdge, ms:edgeOptions: {args: [--disable-blink-features=Au..., --disable-infobars, --start-maximized, --remote-allow-origins=*, user-data-dir=C:\Users\User-Name..., profile-directory=Default], binary: C:\Program Files (x86)\Micr..., excludeSwitches: [enable-automation], extensions: []}}]}]
    org.openqa.selenium.SessionNotCreatedException: Could not start a new session. Response code 500. Message: session not created: DevToolsActivePort file doesn't exist 
    Host info: host: 'User-Name', ip: 'My-IP'
    Build info: version: '4.40.0', revision: 'b3333f1'
    System info: os.name: 'Windows 11', os.arch: 'amd64', os.version: '10.0', java.version: '21.0.7'
    Driver info: org.openqa.selenium.edge.EdgeDriver
    Command: [null, newSession {capabilities=[Capabilities {browserName: MicrosoftEdge, ms:edgeOptions: {args: [--disable-blink-features=Au..., --disable-infobars, --start-maximized, --remote-allow-origins=*, user-data-dir=C:\Users\User-Name..., profile-directory=Default], binary: C:\Program Files (x86)\Micr..., excludeSwitches: [enable-automation], extensions: []}}]}]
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
        at com.github.existed_name.courseevaluationautofiller.core.BrowserManager.configureBrowser(BrowserManager.java:75)
        at com.github.existed_name.courseevaluationautofiller.core.BrowserManager.initEnvironment(BrowserManager.java:48)
        at com.github.existed_name.courseevaluationautofiller.AutoEvaluationMain.initializeEnvironment(AutoEvaluationMain.java:107)
        at com.github.existed_name.courseevaluationautofiller.AutoEvaluationMain.main(AutoEvaluationMain.java:54)
    
    按回车键关闭程序...     # 这次我按了
    
    🔓 浏览器保持开启（手动关闭或设置 AUTO_CLOSE_BROWSER=true）
       [系统] 正在结束进程: msedgedriver.exe
    ����: û���ҵ����� "msedgedriver.exe"��
       [系统] 进程处理完成: msedgedriver.exe
    
    Process finished with exit code 0
    ```







