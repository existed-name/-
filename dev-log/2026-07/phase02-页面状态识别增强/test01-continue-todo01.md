# 第 1 轮测试
* @dev-log/2026-07/todo/todo-01-误判没有需要评价的课程.md
* 启动 → Edge 新实例 → 没删数据目录, 就直接进入了教务系统首页 → 进入 `教学质量评价` 界面 → 核心功能( 评价 )依然没用到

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
   [建议] 设置后重新运行程序，可避免驱动下载/解压阶段的中文路径问题。
   [配置] 原始用户数据目录: C:\Users\我的用户名\AppData\Local\Microsoft\Edge\User Data
   [配置] 路径为纯 ASCII: false
   [配置] ASCII 配置目录重定向开关: true
   [提示] 用户名包含非 ASCII 字符（我的用户名），无法直接使用 Edge 默认配置目录。
   [配置] 已切换到持久化 ASCII 配置目录：
          C:\Users\Public\Course-Evaluation-AutoFiller-Edge-Profile
   [说明] 登录态已保持（使用持久化配置目录）。
   [配置] Edge user-data-dir: C:\Users\Public\Course-Evaluation-AutoFiller-Edge-Profile
   [配置] Edge profile-directory: Default
7月 20, 2026 2:46:59 下午 org.openqa.selenium.devtools.CdpVersionFinder findNearestMatch
警告: Unable to find CDP implementation matching 150
7月 20, 2026 2:46:59 下午 org.openqa.selenium.chromium.ChromiumDriver lambda$new$4
警告: Unable to find version of CDP to use for 150.0.4078.83. You may need to include a dependency on a specific version of the CDP using something similar to `org.seleniumhq.selenium:selenium-devtools-v86:4.40.0` where the version ("v86") matches the version of the chromium-based browser you're using and the version number of the artifact is the same as Selenium's.
   [配置] 浏览器已启动(配置: Default)
✅ 环境初始化完成

🌐 正在访问目标页面...
   [信息] 当前页面: 西南科技大学教务管理系统 - 学生门户
   [信息] URL: https://matrix.dean.swust.edu.cn/acadmicManager/index.cfm?event=studentPortal:DEFAULT_EVENT&ticket=ST-3119-9mim8AJuFoI8TpQtzVhm5C66zRo-localhost

🔍 正在验证登录状态...
   [成功] 检测到登录标识
✅ 登录状态验证通过

=== 开始导航到教学质量评价页面 ===
┌─────────────────────────────────
│ 标题: 西南科技大学教务管理系统 - 学生门户
│ URL:  https://matrix.dean.swust.edu.cn/acadmicManager/index.cfm?event=studentPortal:DEFAULT_EVENT&ticket=ST-3119-9mim8AJuFoI8TpQtzVhm5C66zRo-localhost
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
✓ 检测到完成提示，所有课程已评价完成
✅ 所有课程已评价完成！

╔═══════════════════════════════════════════════╗
║   任务执行完成                                ║
╠═══════════════════════════════════════════════╣
║   成功: 0 门                                  ║
║   失败: 0 门                                  ║
║   总计: 0 门                                  ║
╚═══════════════════════════════════════════════╝

🎉 所有课程评价已完成！

按回车键关闭程序...

🔓 浏览器保持开启（手动关闭或设置 AUTO_CLOSE_BROWSER=true）
   [系统] 正在结束进程 PID: 42780
   [系统] 成功: 已终止 PID 为 42780 的进程。

Process finished with exit code 0
```


