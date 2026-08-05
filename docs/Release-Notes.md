> [Releases 页面(点我)](https://github.com/existed-name/Course-Evaluation-AutoFiller/releases)

# 🤖课程评价收割机v1.0.1

---

<details>
<summary>
<h2>🚀 新增功能</h2>
</summary>

* 脚本不再关闭用户已打开的 Edge, 而是启动新的 Edge 实例, 无需担心已有的 Edge 工作进度丢失
* 安装器支持安装到指定目录

</details>


<details>
<summary>
<h2>🐞 修复问题</h2>
</summary>

* 检测不到评价表格时, 提取输出页面内容, 修复 `不是评教时间` 时报错 `未找到评价表格`
* 移除内嵌的 EdgeDriver, 改用 Selenium Manager 自动下载匹配用户 Edge 版本的驱动
  - 修复 `C:\Windows\Temp` 大量缓存 EdgeDriver 的问题
  - 修复控制台警告找不到匹配版本的 EdgeDriver
  - 注意: 当前 selenium 4.40.0 的 CDP 协议未覆盖最新的 Edge 151, 但不影响脚本使用
* 退出时清除脚本后台 EdgeDriver 进程, 修复进程堆积、删除脚本时报错文件正在使用
* 脚本一直使用 `--no-sandbox` 参数绕过浏览器的沙箱、增加稳定性, 2 月份的时候 Edge 会警告 `no sandbox`, 但之后就不会警告了, 应该是 Edge 更新的原因, 而不是改代码后修好了这个问题

</details>


<details>
<summary>
<h2>📃 文件说明</h2>
</summary>

* 见下面的`Assets`(只能用ASCII字符命名，不能用中文命名，可以下载后自己改名字：`课程评价收割机`)
* `Course-Evaluation-AutoFiller-1.0.1.zip`
  - 绿色安装包, 解压即可食用（运行里面的`.exe`）
  - 删除时直接删除整个文件夹即可
* `Course-Evaluation-AutoFiller-1.0.1.exe`
  - 安装器，由用户指定安装目录，会在桌面生成快捷方式、注册应用
  - 可在设置(Win + I) → 应用 → 安装的应用中找到、删除(同时清理注册表)
  - 注: **安装器不会自动创建子文件夹, 而是把内容散装到指定的文件夹**, 建议创建一个 `课程评价收割机` 文件夹专门放安装内容
* `Course-Evaluation-AutoFiller-1.0.1.jar`: 包含所有依赖的Jar包(`FatJar`)，可在**Java环境**上运行
* `Source code` 整个仓库

</details>


<details>
<summary>
<h2>🛠 使用教程</h2>
</summary>

1. 电脑端(推荐Win11) → 打开微信 → 打开并登录aTrust
2. 通过aTrust进入教务系统，这样可以让Edge保留教务系统登录状态
3. 打开下载好的`课程评价收割机.exe`
    * 脚本自动执行：打开命令行、打开Edge、进入教务系统、进入评价界面、填写各课程的评价
    * 注意: 首次使用可能比较慢( 30 ~ 60s ), 这是脚本在下载 Edge 驱动, 请耐心等待( 看网速其实 )
4. 下载Jar包的同学：
    * 打开cmd/Terminal( `win + R`输入`cmd` → 回车；或者Win → 搜索cmd/Terminal → 打开“命令提示符”)
    * 先输入`D:`切换到D盘(假设下载到D盘)
    * 输入`cd jar包安装目录`，切换目录
    * 输入`java -jar jar包名称`即可运行
5. **首次使用可能需要登录**
    * 如果开启的 Edge 窗口为教务系统登录界面( 通常是中文用户名 | 打开了但没登录 aTrust )
    * 点击登录, 会打开新的窗口、来到微信登录界面, 确认登录
    * 如果 Edge 左上角提示 `访问此设备上的其他应用和服务`, 点击允许
    * 在新的窗口登录进入教务系统后, 回到最开始的登录界面、刷新, 即可进入、由脚本接管

</details>


<details>
<summary>
<h2>⚠️ 注意事项</h2>
</summary>

1. 🚨 运行风险提示
   * 无, 脚本不再关闭之前的 Edge 进程
   * 程序运行结束后, 输入任意键继续、让程序清理进程, 直接关闭命令行会残留进程、需要手动清理
2. 🔑 环境与账号准备
   * 提前登录：**请提前登录电脑 aTrust，从 aTrust 登录教务系统**
   * **数据目录**：
     - 用户名为中文( 非 ASCII 字符 )时, 为了避免路径编码问题导致 WebDriver 创建失败, 脚本会新建纯 ASCII 字符路径专门储存教务系统登录状态, 位于 `C:\Users\Public\Course-Evaluation-AutoFiller-Edge-Profile`
     - 用户名为英文( 纯 ASCII 字符 )时, 脚本直接使用系统的 Edge 数据目录 `C:\Users\你的用户名\AppData\Local\Microsoft\Edge\User Data`
   * **Edge设置**：如果 Edge 打开了“`关闭浏览器后清理浏览数据`”，请**禁用**，避免清除登录状态
3. 🌐 网络与代理配置
   * 只打开aTrust，或者先开aTrust、后开梯子(并且确保梯子是 **“规则模式”** 而不是全局代理)；如果先打开梯子、后打开aTrust，教务系统会要求再次登录
   * 下载文件时若遇网络问题，请检查梯子状况、尝试重启梯子/切换节点
   * 脚本执行时请勿退出/重启梯子、aTrust，会导致网络代理中断
4. 🚑 故障排查与“清扫”
   * 如果启动脚本发现停留在教务系统登陆界面，需要手动登录、确保下次可以直接进去无需登录，再启动脚本
   * 退出脚本 (关闭命令行) 后可能有**进程残留**，导致移动文件夹时提醒“`正在使用`”：
       1. 首先确保脚本窗口、Edge 已关闭
       2. 若还是“正在使用”，可以 `Ctrl + Shift + Esc` 打开任务管理器 → 搜索脚本名称 `课程评价收割机` 以及 `Edge` 并停止相应进程 (比如 `Edge`、`Microsoft Edge WebDriver`)
       3. 如果还是提醒，那就 `Win + R` → 输入 `resmon` → 进入资源监视器 → 搜索句柄填写该文件夹的名字，关闭可疑的那个进程
5. 🛡️ 其他
   * 如果想通过 Windows 的设置 → 已安装应用 → 一键删除应用，则使用安装器安装脚本
     - 并且不建议移动安装好的应用文件夹，否则卸载会报错找不到位置( 不过也可以移回去😅 )
   * **驱动版本说明**：
     - 脚本会下载匹配用户 Edge 版本的驱动, 不过作者只测试过 Selenium 4.40、Edge 144、Edge 151, 其他 Edge / Selenium 版本如有问题可反馈
     - **版本核对**：浏览器地址栏搜索 `edge://version/` 可以查看 `Profile path` (数据储存目录) 和 Edge 版本号

</details>

---

欢迎<u>[提出问题](https://github.com/existed-name/Course-Evaluation-AutoFiller/issues)</u>和<u>[讨论](https://github.com/existed-name/Course-Evaluation-AutoFiller/discussions)</u>🤗




