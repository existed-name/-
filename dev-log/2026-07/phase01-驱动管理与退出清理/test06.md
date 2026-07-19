## 第 5 轮修复的效果

* 它新开了 1 个 Edge 窗口, 但还是被拦在了教务系统登录界面
* `C:\Users\Public\Course-Evaluation-AutoFiller-Edge-Profile` 接近 70 MB 竟然没有包含 cookie ?

```shell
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
   [配置] ASCII 配置目录重定向开关: true
   [提示] 用户名包含非 ASCII 字符（我的用户名），无法直接使用 Edge 默认配置目录。
   [配置] 已切换到持久化 ASCII 配置目录：
          C:\Users\Public\Course-Evaluation-AutoFiller-Edge-Profile
   ┌─────────────────────────────────────────────────────┐
   │ 这是首次使用 —— Edge 将以全新状态启动               │
   │ 请在打开的浏览器中手动登录教务系统                   │
   │ 登录成功后，下次运行无需再次登录                     │
   │ 登录态保留在持久化目录中，独立于您的正常 Edge         │
   │ 请勿手动删除此目录                                   │
   └─────────────────────────────────────────────────────┘
   [配置] Edge user-data-dir: C:\Users\Public\Course-Evaluation-AutoFiller-Edge-Profile
   [配置] Edge profile-directory: Default
7月 18, 2026 7:21:18 上午 org.openqa.selenium.devtools.CdpVersionFinder findNearestMatch
警告: Unable to find CDP implementation matching 150
7月 18, 2026 7:21:18 上午 org.openqa.selenium.chromium.ChromiumDriver lambda$new$4
警告: Unable to find version of CDP to use for 150.0.4078.65. You may need to include a dependency on a specific version of the CDP using something similar to `org.seleniumhq.selenium:selenium-devtools-v86:4.40.0` where the version ("v86") matches the version of the chromium-based browser you're using and the version number of the artifact is the same as Selenium's.
   [配置] 浏览器已启动(配置: Default)
```






