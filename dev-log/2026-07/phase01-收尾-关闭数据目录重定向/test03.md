# 第 3 轮测试
* 行, 跑通
* 新开 Edge 实例 → 进入教务系统登录界面, 看样子没有复用到数据目录 → 登录、刷新 → 进去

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
 
 # 奇怪, 我从 test01 ~ 03 都没有手动删这个目录, 但它说是首次使用         
          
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
7月 26, 2026 4:10:19 下午 org.openqa.selenium.devtools.CdpVersionFinder findNearestMatch
警告: Unable to find CDP implementation matching 150
7月 26, 2026 4:10:19 下午 org.openqa.selenium.chromium.ChromiumDriver lambda$new$4
警告: Unable to find version of CDP to use for 150.0.4078.83. You may need to include a dependency on a specific version of the CDP using something similar to `org.seleniumhq.selenium:selenium-devtools-v86:4.40.0` where the version ("v86") matches the version of the chromium-based browser you're using and the version number of the artifact is the same as Selenium's.
   [配置] 浏览器已启动(配置: Default)
✅ 环境初始化完成

🌐 正在访问目标页面...
   [信息] 当前页面: 某大学一站式网上服务大厅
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
│ 标题: 某大学教务管理系统 - 学生门户
│ URL:  https://matrix.dean.swust.edu.cn/acadmicManager/index.cfm?event=studentPortal:DEFAULT_EVENT&ticket=ST-XXXX-XXXXXXXXXXXXXXXXXXXX-localhost
└─────────────────────────────────
正在定位评价菜单...
   [成功] 使用XPath: //*[@id='navItem_app_evaluateOnline']/a/div[2]/div
✓ 找到评价菜单，准备点击...
✓ 菜单已点击
正在等待页面跳转...
✓ 检测到URL变化
┌─────────────────────────────────
│ 标题: 某大学教务管理系统 - 教学质量评价
│ URL:  https://matrix.dean.swust.edu.cn/acadmicManager/index.cfm?event=evaluateOnline:DEFAULT_EVENT
└─────────────────────────────────
=== 导航成功完成 ===

╔═══════════════════════════════════════════════╗
║                   开始批量评价                ║
╚═══════════════════════════════════════════════╝

>>> 重新检查待评价列表...
=== 开始解析评价列表 ===
正在定位评价表格...
   [成功] 使用XPath: //*[@id='Questionnaire']/table
✓ 成功定位到评价表格
✓ 表格共有 16 行数据
  [1] [1] 计算机图形学原理 - 老师（3.00学分，第01-16周）
  [2] [2] 人工智能基础 - 老师（3.00学分，第01-10周）
  [3] [3] 人工智能与信息社会（网） - 老师（1.00学分，第01-01周）
  [4] [4] 软件项目开发与实践 - 老师（2.00学分，第01-16周）
  [5] [5] 需求工程与UML建模 - 老师（2.50学分，第01-10周）
  [6] [6] 马克思主义基本原理 - 老师（3.00学分，第01-12周）
  [7] [7] 社会主义发展史（网） - 老师（1.00学分，第01-01周）
  [8] [8] 形势与政策4(四年制） - 老师（0.25学分，第05-08周）
  [9] [9] 大学物理实验B2 - 老师（1.00学分，第01-16周）
  [10] [10] 篮球俱乐部4 - 老师（0.50学分，第06-09周）
  [11] [11] 排舞新势力：从零基础到团体展示（网） - 老师（1.00学分，第01-01周）
  [12] [12] 仪态礼仪与形体训练（网） - 老师（1.00学分，第01-01周）
  [13] [13] 文化差异与跨文化交际（网） - 老师（1.00学分，第01-01周）
  [14] [14] 综合英语4 - 老师（2.00学分，第01-16周）
  [15] [15] 创新创业基础 - 老师/老师（2.00学分，第01-16周）
  [16] [16] 巧克毕业论文（网） - 老师（1.00学分，第01-01周）

┌─────────────────────────────────
│ 发现 16 门待评价课程
└─────────────────────────────────

待评价课程清单：
  1. 计算机图形学原理 - 老师（计科）
  2. 人工智能基础 - 老师（计科）
  3. 人工智能与信息社会（网） - 老师（计科）
  4. 软件项目开发与实践 - 老师（计科）
  5. 需求工程与UML建模 - 老师（计科）
  6. 马克思主义基本原理 - 老师（马院）
  7. 社会主义发展史（网） - 老师（马院）
  8. 形势与政策4(四年制） - 老师（马院）
  9. 大学物理实验B2 - 老师（数理）
  10. 篮球俱乐部4 - 老师（体健）
  11. 排舞新势力：从零基础到团体展示（网） - 老师（体健）
  12. 仪态礼仪与形体训练（网） - 老师（体健）
  13. 文化差异与跨文化交际（网） - 老师（外语）
  14. 综合英语4 - 老师（外语）
  15. 创新创业基础 - 老师/老师（校团委）
  16. 巧克毕业论文（网） - 老师（信息）

=== 列表解析完成 ===

【进度: 已完成 0 门】正在处理: [1] 计算机图形学原理 - 老师（3.00学分，第01-16周）
>>> 准备进入问卷: [1] 计算机图形学原理 - 老师（3.00学分，第01-16周）
   ✓ 已点击"网上评价"按钮
   ✓ 问卷页面加载完成

>>> 开始填写问卷: [1] 计算机图形学原理 - 老师（3.00学分，第01-16周）
   [1/4] 等待问卷表格加载...
   ✓ 问卷表格已加载
   [2/4] 开始填写选择题...
   发现 8 道题目
   ✓ 已填写 8/8 道题目
   [3/4] 填写评语...
   ✓ 评语已填写: "无"
   [4/4] 提交问卷...
   ✓ 已点击提交按钮
   等待返回列表页...
   ✓ 问卷提交成功，已返回列表页

✅ 完成

>>> 重新检查待评价列表...
=== 开始解析评价列表 ===
正在定位评价表格...
   [成功] 使用XPath: //*[@id='Questionnaire']/table
✓ 成功定位到评价表格
✓ 表格共有 15 行数据
  [1] [1] 人工智能基础 - 老师（3.00学分，第01-10周）
  [2] [2] 人工智能与信息社会（网） - 老师（1.00学分，第01-01周）
  [3] [3] 软件项目开发与实践 - 老师（2.00学分，第01-16周）
  [4] [4] 需求工程与UML建模 - 老师（2.50学分，第01-10周）
  [5] [5] 马克思主义基本原理 - 老师（3.00学分，第01-12周）
  [6] [6] 社会主义发展史（网） - 老师（1.00学分，第01-01周）
  [7] [7] 形势与政策4(四年制） - 老师（0.25学分，第05-08周）
  [8] [8] 大学物理实验B2 - 老师（1.00学分，第01-16周）
  [9] [9] 篮球俱乐部4 - 老师（0.50学分，第06-09周）
  [10] [10] 排舞新势力：从零基础到团体展示（网） - 老师（1.00学分，第01-01周）
  [11] [11] 仪态礼仪与形体训练（网） - 老师（1.00学分，第01-01周）
  [12] [12] 文化差异与跨文化交际（网） - 老师（1.00学分，第01-01周）
  [13] [13] 综合英语4 - 老师（2.00学分，第01-16周）
  [14] [14] 创新创业基础 - 老师/老师（2.00学分，第01-16周）
  [15] [15] 巧克毕业论文（网） - 老师（1.00学分，第01-01周）

┌─────────────────────────────────
│ 发现 15 门待评价课程
└─────────────────────────────────

待评价课程清单：
  1. 人工智能基础 - 老师（计科）
  2. 人工智能与信息社会（网） - 老师（计科）
  3. 软件项目开发与实践 - 老师（计科）
  4. 需求工程与UML建模 - 老师（计科）
  5. 马克思主义基本原理 - 老师（马院）
  6. 社会主义发展史（网） - 老师（马院）
  7. 形势与政策4(四年制） - 老师（马院）
  8. 大学物理实验B2 - 老师（数理）
  9. 篮球俱乐部4 - 老师（体健）
  10. 排舞新势力：从零基础到团体展示（网） - 老师（体健）
  11. 仪态礼仪与形体训练（网） - 老师（体健）
  12. 文化差异与跨文化交际（网） - 老师（外语）
  13. 综合英语4 - 老师（外语）
  14. 创新创业基础 - 老师/老师（校团委）
  15. 巧克毕业论文（网） - 老师（信息）

=== 列表解析完成 ===

【进度: 已完成 1 门】正在处理: [1] 人工智能基础 - 老师（3.00学分，第01-10周）
>>> 准备进入问卷: [1] 人工智能基础 - 老师（3.00学分，第01-10周）
   ✓ 已点击"网上评价"按钮
   ✓ 问卷页面加载完成

# 这里我就关掉窗口、关掉这个 Edge 实例了

>>> 开始填写问卷: [1] 人工智能基础 - 老师（3.00学分，第01-10周）
   [1/4] 等待问卷表格加载...
   ✓ 问卷表格已加载
   [2/4] 开始填写选择题...
   发现 8 道题目
   ⚠ 第 3 题填写失败: stale element reference: stale element not found
  (Session info: MicrosoftEdge=150.0.4078.83)
For documentation on this error, please visit: https://www.selenium.dev/documentation/webdriver/troubleshooting/errors#staleelementreferenceexception
Build info: version: '4.40.0', revision: 'b3333f1'
System info: os.name: 'Windows 11', os.arch: 'amd64', os.version: '10.0', java.version: '21.0.7'
Driver info: org.openqa.selenium.edge.EdgeDriver
Command: [229114564e051e62fb597b09ca62f4fa, findChildElement {using=xpath, value=.//a[@data-opt='1'], id=f.5391E105743BC830E73BA5E722AF8258.d.50E66BEF031E8D09E784F852A1545C79.e.396}]
Capabilities {acceptInsecureCerts: false, browserName: MicrosoftEdge, browserVersion: 150.0.4078.83, fedcm:accounts: true, goog:processID: 20040, ms:edgeOptions: {debuggerAddress: localhost:56049}, msedge: {msedgedriverVersion: 150.0.4078.99 (a975820f5d56..., userDataDir: C:\Users\Public\Course-Eval...}, networkConnectionEnabled: false, pageLoadStrategy: normal, platformName: windows, proxy: Proxy(), se:cdp: ws://localhost:56049/devtoo..., se:cdpVersion: 150.0.4078.83, setWindowRect: true, strictFileInteractability: false, timeouts: {implicit: 0, pageLoad: 300000, script: 30000}, unhandledPromptBehavior: dismiss and notify, webauthn:extension:credBlob: true, webauthn:extension:largeBlob: true, webauthn:extension:minPinLength: true, webauthn:extension:prf: true, webauthn:virtualAuthenticators: true}
Session ID: 229114564e051e62fb597b09ca62f4fa
   ⚠ 第 4 题填写失败: stale element reference: stale element not found
  (Session info: MicrosoftEdge=150.0.4078.83)
For documentation on this error, please visit: https://www.selenium.dev/documentation/webdriver/troubleshooting/errors#staleelementreferenceexception
Build info: version: '4.40.0', revision: 'b3333f1'
System info: os.name: 'Windows 11', os.arch: 'amd64', os.version: '10.0', java.version: '21.0.7'
Driver info: org.openqa.selenium.edge.EdgeDriver
Command: [229114564e051e62fb597b09ca62f4fa, findChildElement {using=xpath, value=.//a[@data-opt='1'], id=f.5391E105743BC830E73BA5E722AF8258.d.50E66BEF031E8D09E784F852A1545C79.e.397}]
Capabilities {acceptInsecureCerts: false, browserName: MicrosoftEdge, browserVersion: 150.0.4078.83, fedcm:accounts: true, goog:processID: 20040, ms:edgeOptions: {debuggerAddress: localhost:56049}, msedge: {msedgedriverVersion: 150.0.4078.99 (a975820f5d56..., userDataDir: C:\Users\Public\Course-Eval...}, networkConnectionEnabled: false, pageLoadStrategy: normal, platformName: windows, proxy: Proxy(), se:cdp: ws://localhost:56049/devtoo..., se:cdpVersion: 150.0.4078.83, setWindowRect: true, strictFileInteractability: false, timeouts: {implicit: 0, pageLoad: 300000, script: 30000}, unhandledPromptBehavior: dismiss and notify, webauthn:extension:credBlob: true, webauthn:extension:largeBlob: true, webauthn:extension:minPinLength: true, webauthn:extension:prf: true, webauthn:virtualAuthenticators: true}
Session ID: 229114564e051e62fb597b09ca62f4fa
   ⚠ 第 5 题填写失败: stale element reference: stale element not found
  (Session info: MicrosoftEdge=150.0.4078.83)
For documentation on this error, please visit: https://www.selenium.dev/documentation/webdriver/troubleshooting/errors#staleelementreferenceexception
Build info: version: '4.40.0', revision: 'b3333f1'
System info: os.name: 'Windows 11', os.arch: 'amd64', os.version: '10.0', java.version: '21.0.7'
Driver info: org.openqa.selenium.edge.EdgeDriver
Command: [229114564e051e62fb597b09ca62f4fa, findChildElement {using=xpath, value=.//a[@data-opt='1'], id=f.5391E105743BC830E73BA5E722AF8258.d.50E66BEF031E8D09E784F852A1545C79.e.398}]
Capabilities {acceptInsecureCerts: false, browserName: MicrosoftEdge, browserVersion: 150.0.4078.83, fedcm:accounts: true, goog:processID: 20040, ms:edgeOptions: {debuggerAddress: localhost:56049}, msedge: {msedgedriverVersion: 150.0.4078.99 (a975820f5d56..., userDataDir: C:\Users\Public\Course-Eval...}, networkConnectionEnabled: false, pageLoadStrategy: normal, platformName: windows, proxy: Proxy(), se:cdp: ws://localhost:56049/devtoo..., se:cdpVersion: 150.0.4078.83, setWindowRect: true, strictFileInteractability: false, timeouts: {implicit: 0, pageLoad: 300000, script: 30000}, unhandledPromptBehavior: dismiss and notify, webauthn:extension:credBlob: true, webauthn:extension:largeBlob: true, webauthn:extension:minPinLength: true, webauthn:extension:prf: true, webauthn:virtualAuthenticators: true}
Session ID: 229114564e051e62fb597b09ca62f4fa
   ⚠ 第 6 题填写失败: stale element reference: stale element not found
  (Session info: MicrosoftEdge=150.0.4078.83)
For documentation on this error, please visit: https://www.selenium.dev/documentation/webdriver/troubleshooting/errors#staleelementreferenceexception
Build info: version: '4.40.0', revision: 'b3333f1'
System info: os.name: 'Windows 11', os.arch: 'amd64', os.version: '10.0', java.version: '21.0.7'
Driver info: org.openqa.selenium.edge.EdgeDriver
Command: [229114564e051e62fb597b09ca62f4fa, findChildElement {using=xpath, value=.//a[@data-opt='1'], id=f.5391E105743BC830E73BA5E722AF8258.d.50E66BEF031E8D09E784F852A1545C79.e.399}]
Capabilities {acceptInsecureCerts: false, browserName: MicrosoftEdge, browserVersion: 150.0.4078.83, fedcm:accounts: true, goog:processID: 20040, ms:edgeOptions: {debuggerAddress: localhost:56049}, msedge: {msedgedriverVersion: 150.0.4078.99 (a975820f5d56..., userDataDir: C:\Users\Public\Course-Eval...}, networkConnectionEnabled: false, pageLoadStrategy: normal, platformName: windows, proxy: Proxy(), se:cdp: ws://localhost:56049/devtoo..., se:cdpVersion: 150.0.4078.83, setWindowRect: true, strictFileInteractability: false, timeouts: {implicit: 0, pageLoad: 300000, script: 30000}, unhandledPromptBehavior: dismiss and notify, webauthn:extension:credBlob: true, webauthn:extension:largeBlob: true, webauthn:extension:minPinLength: true, webauthn:extension:prf: true, webauthn:virtualAuthenticators: true}
Session ID: 229114564e051e62fb597b09ca62f4fa
   ⚠ 第 7 题填写失败: stale element reference: stale element not found
  (Session info: MicrosoftEdge=150.0.4078.83)
For documentation on this error, please visit: https://www.selenium.dev/documentation/webdriver/troubleshooting/errors#staleelementreferenceexception
Build info: version: '4.40.0', revision: 'b3333f1'
System info: os.name: 'Windows 11', os.arch: 'amd64', os.version: '10.0', java.version: '21.0.7'
Driver info: org.openqa.selenium.edge.EdgeDriver
Command: [229114564e051e62fb597b09ca62f4fa, findChildElement {using=xpath, value=.//a[@data-opt='1'], id=f.5391E105743BC830E73BA5E722AF8258.d.50E66BEF031E8D09E784F852A1545C79.e.400}]
Capabilities {acceptInsecureCerts: false, browserName: MicrosoftEdge, browserVersion: 150.0.4078.83, fedcm:accounts: true, goog:processID: 20040, ms:edgeOptions: {debuggerAddress: localhost:56049}, msedge: {msedgedriverVersion: 150.0.4078.99 (a975820f5d56..., userDataDir: C:\Users\Public\Course-Eval...}, networkConnectionEnabled: false, pageLoadStrategy: normal, platformName: windows, proxy: Proxy(), se:cdp: ws://localhost:56049/devtoo..., se:cdpVersion: 150.0.4078.83, setWindowRect: true, strictFileInteractability: false, timeouts: {implicit: 0, pageLoad: 300000, script: 30000}, unhandledPromptBehavior: dismiss and notify, webauthn:extension:credBlob: true, webauthn:extension:largeBlob: true, webauthn:extension:minPinLength: true, webauthn:extension:prf: true, webauthn:virtualAuthenticators: true}
Session ID: 229114564e051e62fb597b09ca62f4fa
   ✓ 已填写 2/8 道题目
   [3/4] 填写评语...
   ⚠ 第 8 题填写失败: stale element reference: stale element not found
  (Session info: MicrosoftEdge=150.0.4078.83)
For documentation on this error, please visit: https://www.selenium.dev/documentation/webdriver/troubleshooting/errors#staleelementreferenceexception
Build info: version: '4.40.0', revision: 'b3333f1'
System info: os.name: 'Windows 11', os.arch: 'amd64', os.version: '10.0', java.version: '21.0.7'
Driver info: org.openqa.selenium.edge.EdgeDriver
Command: [229114564e051e62fb597b09ca62f4fa, findChildElement {using=xpath, value=.//a[@data-opt='1'], id=f.5391E105743BC830E73BA5E722AF8258.d.50E66BEF031E8D09E784F852A1545C79.e.401}]
Capabilities {acceptInsecureCerts: false, browserName: MicrosoftEdge, browserVersion: 150.0.4078.83, fedcm:accounts: true, goog:processID: 20040, ms:edgeOptions: {debuggerAddress: localhost:56049}, msedge: {msedgedriverVersion: 150.0.4078.99 (a975820f5d56..., userDataDir: C:\Users\Public\Course-Eval...}, networkConnectionEnabled: false, pageLoadStrategy: normal, platformName: windows, proxy: Proxy(), se:cdp: ws://localhost:56049/devtoo..., se:cdpVersion: 150.0.4078.83, setWindowRect: true, strictFileInteractability: false, timeouts: {implicit: 0, pageLoad: 300000, script: 30000}, unhandledPromptBehavior: dismiss and notify, webauthn:extension:credBlob: true, webauthn:extension:largeBlob: true, webauthn:extension:minPinLength: true, webauthn:extension:prf: true, webauthn:virtualAuthenticators: true}
Session ID: 229114564e051e62fb597b09ca62f4fa
   ✗ 问卷填写失败: 评语填写失败
❌ 失败: 无法完成问卷填写
   继续处理下一门课程...

   ⚠ 无法返回列表页，尝试重新导航...
   ✗ 重新导航失败
=== 开始导航到教学质量评价页面 ===
┌─────────────────────────────────
>>> 重新检查待评价列表...
=== 开始解析评价列表 ===
正在定位评价表格...
   [跳过] XPath无效: //*[@id='Questionnaire']/table
   [跳过] XPath无效: //*[@id='Questionnaire']//table
   [跳过] XPath无效: //*[@id='contentArea']//table
   [跳过] XPath无效: //table[.//th[contains(text(), '课程')]]
╔═══════════════════════════════════════════════╗
║   任务执行完成                                ║
╠═══════════════════════════════════════════════╣
║   成功: 1 门                                  ║
║   失败: 1 门                                  ║
║   总计: 2 门                                  ║
╚═══════════════════════════════════════════════╝

⚠️ 因故中断，已成功评价 1 门课程
   请查看上方提示信息，确认评教系统状态后重试

按回车键关闭程序...

🔓 浏览器保持开启（手动关闭或设置 AUTO_CLOSE_BROWSER=true）
   [系统] 正在结束进程 PID: 27076
   [系统] 成功: 已终止 PID 为 27076 的进程。

Process finished with exit code 0
```



