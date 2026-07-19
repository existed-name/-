## 第 8 轮修复的效果
* 关键转折点!

1. SubTest-1
    * Terminal 正常输出, 无任何警告
    * 然后打开了 Edge 新窗口( 严谨的说应该是 Edge 实例? )
    * 我一看, 遭了, 还是教务系统登录界面
    * 然而我侥幸心理/死马心理, 点击登录, 直接就过去了, 还没让我用 aTrust VPN 登录
    * 于是我再把登录界面刷新, 进入了教务系统
    * 突然发现, Terminal 有了反应, 它一直等、发现我进入了教务系统, 于是脚本控制进入教学质量评价界面
    * 我再给这个窗口点击返回操作, 回到教务系统首页, 于是 Terminal 输出 `✅ 所有课程已评价完成！` 并撤退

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
    7月 19, 2026 4:21:51 下午 org.openqa.selenium.devtools.CdpVersionFinder findNearestMatch
    警告: Unable to find CDP implementation matching 150
    7月 19, 2026 4:21:51 下午 org.openqa.selenium.chromium.ChromiumDriver lambda$new$4
    警告: Unable to find version of CDP to use for 150.0.4078.65. You may need to include a dependency on a specific version of the CDP using something similar to `org.seleniumhq.selenium:selenium-devtools-v86:4.40.0` where the version ("v86") matches the version of the chromium-based browser you're using and the version number of the artifact is the same as Selenium's.
       [配置] 浏览器已启动(配置: Default)
    ✅ 环境初始化完成
    
    🌐 正在访问目标页面...
       [信息] 当前页面: 西南科技大学一站式网上服务大厅
       [信息] URL: https://cas.swust.edu.cn/authserver/login?service=https%3A%2F%2Fmatrix%2Edean%2Eswust%2Eedu%2Ecn%2FacadmicManager%2Findex%2Ecfm%3Fevent%3DstudentPortal%3ADEFAULT%5FEVENT
    
    🔍 正在验证登录状态...
       [成功] 检测到登录标识
    ✅ 登录状态验证通过
    
    === 开始导航到教学质量评价页面 ===
    ┌─────────────────────────────────
    │ 标题: 西南科技大学教务管理系统 - 学生门户
    │ URL:  https://matrix.dean.swust.edu.cn/acadmicManager/index.cfm?event=studentPortal:DEFAULT_EVENT&ticket=ST-4310-OPsH5sHx2dqz6KZp1GCamEt-nOc-localhost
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
    
    # 这里按了 2 次 Enter
    
    🔓 浏览器保持开启（手动关闭或设置 AUTO_CLOSE_BROWSER=true）
       [系统] 正在结束进程 PID: 3476
       [系统] 成功: 已终止 PID 为 3476 的进程。
    
    Process finished with exit code 0
    ```

2. SubTest-2
    * 我关掉这个 Edge 窗口, 重新启动脚本
    * 它这次新开的 Edge 窗口直接进入了教务系统首页, 然后进入 `教学质量评价` 界面
    * 我跟上次一样, 点击返回, 退回到首页, Terminal 情况同 SubTest-1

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
    7月 19, 2026 4:26:53 下午 org.openqa.selenium.devtools.CdpVersionFinder findNearestMatch
    警告: Unable to find CDP implementation matching 150
    7月 19, 2026 4:26:53 下午 org.openqa.selenium.chromium.ChromiumDriver lambda$new$4
    警告: Unable to find version of CDP to use for 150.0.4078.65. You may need to include a dependency on a specific version of the CDP using something similar to `org.seleniumhq.selenium:selenium-devtools-v86:4.40.0` where the version ("v86") matches the version of the chromium-based browser you're using and the version number of the artifact is the same as Selenium's.
       [配置] 浏览器已启动(配置: Default)
    ✅ 环境初始化完成
    
    🌐 正在访问目标页面...
       [信息] 当前页面: 西南科技大学教务管理系统 - 学生门户
       [信息] URL: https://matrix.dean.swust.edu.cn/acadmicManager/index.cfm?event=studentPortal:DEFAULT_EVENT&ticket=ST-4353-3GB563IOPqiAUq-oLLkmHiqt54U-localhost
    
    🔍 正在验证登录状态...
       [成功] 检测到登录标识
    ✅ 登录状态验证通过
    
    === 开始导航到教学质量评价页面 ===
    ┌─────────────────────────────────
    │ 标题: 西南科技大学教务管理系统 - 学生门户
    │ URL:  https://matrix.dean.swust.edu.cn/acadmicManager/index.cfm?event=studentPortal:DEFAULT_EVENT&ticket=ST-4353-3GB563IOPqiAUq-oLLkmHiqt54U-localhost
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
    # 只按了 1 次 Enter
    🔓 浏览器保持开启（手动关闭或设置 AUTO_CLOSE_BROWSER=true）
       [系统] 正在结束进程 PID: 24284
       [系统] 成功: 已终止 PID 为 24284 的进程。
    
    Process finished with exit code 0
    ```

3. SubTest-3
    * 我在想是不是新的数据目录 `C:\Users\Public\Course-Evaluation-AutoFiller-Edge-Profile` 起作用了
    * 并且是不是打开 Edge、登录界面后, 直接刷新就能进入教务系统(因为我已经在其他 Edge 实例登录过了)
    * 于是我删除这个文件夹, 重新启动脚本
      - 还好没有提示文件夹被占用, 可能是因为我关掉了 Edge 实例
    * 发现登录界面刷新并不能进入教务系统, 但是可以手动登录、然后刷新该登录界面
    * 脚本继续运作
    * 我依然点击返回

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
    7月 19, 2026 4:48:22 下午 org.openqa.selenium.devtools.CdpVersionFinder findNearestMatch
    警告: Unable to find CDP implementation matching 150
    7月 19, 2026 4:48:22 下午 org.openqa.selenium.chromium.ChromiumDriver lambda$new$4
    警告: Unable to find version of CDP to use for 150.0.4078.65. You may need to include a dependency on a specific version of the CDP using something similar to `org.seleniumhq.selenium:selenium-devtools-v86:4.40.0` where the version ("v86") matches the version of the chromium-based browser you're using and the version number of the artifact is the same as Selenium's.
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
    │ URL:  https://matrix.dean.swust.edu.cn/acadmicManager/index.cfm?event=studentPortal:DEFAULT_EVENT&ticket=ST-4521-N9bF9vRy9-M93MZd7Fl6JI-F7w4-localhost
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
       [系统] 正在结束进程 PID: 2688
       [系统] 成功: 已终止 PID 为 2688 的进程。
    
    Process finished with exit code 0
    ```
   
4. SubTest-4
    * 删除数据目录
    * 测试一下他的核心功能还在不在
    * 好的, 核心功能丢失, 登录、刷新界面、自动进入 `教学质量评价` 界面, 然后就不动了
    * 脚本停在 `教学质量评价` 界面, 这里是待评价的课程列表, 但是脚本没有像 v1.0.0 一样点击课程的评价按钮、评价

   ```shell
   Active code page: 65001
   ╔═══════════════════════════════════════════════╗
   ║                  课程评价收割机                 ║
   ║         https://github.com/existed-name       ║
   ╚═══════════════════════════════════════════════╝
   
   🚀 开始初始化自动化环境...
   👲 当前系统用户名: 我的用户名
      [系统] 正在结束进程: msedgedriver.exe
      [系统] 成功: 已终止进程 "msedgedriver.exe"，其 PID 为 40820。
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
   7月 19, 2026 5:13:05 下午 org.openqa.selenium.devtools.CdpVersionFinder findNearestMatch
   警告: Unable to find CDP implementation matching 150
   7月 19, 2026 5:13:05 下午 org.openqa.selenium.chromium.ChromiumDriver lambda$new$4
   警告: Unable to find version of CDP to use for 150.0.4078.65. You may need to include a dependency on a specific version of the CDP using something similar to `org.seleniumhq.selenium:selenium-devtools-v86:4.40.0` where the version ("v86") matches the version of the chromium-based browser you're using and the version number of the artifact is the same as Selenium's.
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
   │ URL:  https://matrix.dean.swust.edu.cn/acadmicManager/index.cfm?event=studentPortal:DEFAULT_EVENT&ticket=ST-3655-7AkYKrvIGIvDhlJb1FUsdEIf4-E-cas_38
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
      [系统] 正在结束进程 PID: 36404
      [系统] 成功: 已终止 PID 为 36404 的进程。
   
   Process finished with exit code 0
   ```



