# 第 8 轮测试

* 总结: 
  - 完全可以用
  - 可能唯一的优化点是脚本先检测界面信息、判断是否继续, 减少等待时间
  - 当然我的简单思路就是先找有没有待评价课程, 没有就输出信息

## 直接编译运行

1. 删掉 `"C:\Users\Public\Course-Evaluation-AutoFiller-Edge-Profile"`
2. 打开 aTrust( 甚至不需要登录 aTrust )
3. 启动主类
4. 打开 Edge 新实例, 进入教务系统登录界面, 微信登录, 刷新旧的登录界面
5. 进入教务系统首页
6. 脚本操控进入 `教学质量评价` 界面, 界面内容 

    ```text
    不是评教时间
    目前尚未开展网上课程评价工作, 谢谢您的关注
    ```

7. 它首先检查有没有出现课程评价表格, 没检查到再输出红字提醒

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
    8月 05, 2026 8:06:56 上午 org.openqa.selenium.devtools.CdpVersionFinder findNearestMatch
    警告: Unable to find CDP implementation matching 151
    8月 05, 2026 8:06:56 上午 org.openqa.selenium.chromium.ChromiumDriver lambda$new$4
    警告: Unable to find version of CDP to use for 151.0.4129.59. You may need to include a dependency on a specific version of the CDP using something similar to `org.seleniumhq.selenium:selenium-devtools-v86:4.40.0` where the version ("v86") matches the version of the chromium-based browser you're using and the version number of the artifact is the same as Selenium's.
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
    │ URL:  https://matrix.dean.swust.edu.cn/acadmicManager/index.cfm?event=studentPortal:DEFAULT_EVENT&ticket=ST-68-0Rd1azWi1-8jC7UoGXS9k7pa2vs-cas_32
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
    
    ⚠ 当前不在评教时间内，请等待评教开放后再运行
       程序无法继续，请稍后再试。
    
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
    
    
    🔓 浏览器保持开启（手动关闭或设置 AUTO_CLOSE_BROWSER=true）
       [系统] 正在结束进程 PID: 47136
       [系统] 成功: 已终止 PID 为 47136 的进程。
    ```


## 绿色安装包

* 同上的操作、输出


## 安装器安装

1. 指定安装目录确实爽
    * 不过他这个是直接把 app、runtime 2 个文件夹 + `课程评价收割机.exe` 运行 app 装进指定的目录
    * 类似把绿色安装包里面的东西直接复制过去
    * 建议用户单独创建 1 个 `课程评价收割机` 文件夹放他们
2. 体验还可

