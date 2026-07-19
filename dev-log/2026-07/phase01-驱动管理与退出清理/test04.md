## 第 3 轮修复的效果

1. 编译不过
    * `ProcessCleaner` 226 行
    * `import SystemConfig` 即解决

    ```java
    return killProcessesByCommandLine(SystemConfig.EDGE_PROCESS_NAME, userDataDir);
    
    java: 找不到符号
      符号:   变量 SystemConfig
      位置: 类 com.github.existed_name.courseevaluationautofiller.core.ProcessCleaner
    ```

    * `ProcessCleaner` 237 行
   
    ```java
                Process process = new ProcessBuilder("taskkill", args)
                        .inheritIO()
                        .start();
   
    java: 无法将类 java.lang.ProcessBuilder中的构造器 ProcessBuilder应用到给定类型;
      需要: java.lang.String[]
      找到:    java.lang.String,java.lang.String[]
      原因: varargs 不匹配; java.lang.String[]无法转换为java.lang.String
   
   'ProcessBuilder(java.lang.String...)' in 'java.lang.ProcessBuilder' cannot be applied to '(java.lang.String, java.lang.String[])'
    ```
   
2. 再检查、修补

   ```java
   🚀 开始初始化自动化环境...
   👲 当前系统用户名: 我的用户名
      [系统] 正在结束使用 user-data-dir 的 msedge.exe: C:\Users\我的用户名\AppData\Local\Microsoft\Edge\User Data
      [系统] 正在结束进程: msedgedriver.exe
   ����: û���ҵ����� "msedgedriver.exe"��
      [系统] 进程处理完成: msedgedriver.exe
      [警告] 当前用户主目录包含非 ASCII 字符，Selenium Manager 默认缓存路径可能异常。
      [建议] 请手动设置环境变量：SE_CACHE_PATH=C:\ProgramData\SeleniumCache
      [建议] 设置后重新运行程序，可避免驱动下载/解压阶段的中文路径问题。
      [配置] 原始用户数据目录: C:\Users\我的用户名\AppData\Local\Microsoft\Edge\User Data
      [配置] 路径为纯 ASCII: false
      [配置] ASCII 临时目录复制开关: true
      [提示] 检测到用户数据目录包含非 ASCII 字符：C:\Users\我的用户名\AppData\Local\Microsoft\Edge\User Data
      [提示] 正在将必要配置复制到纯 ASCII 临时目录...
      [配置] 回退到 Windows 临时目录：C:\Windows\Temp
   
   # 还没有自动关 Edge 就炸了
   
   ❌ 程序执行异常: 复制文件失败: C:\Users\我的用户名\AppData\Local\Microsoft\Edge\User Data\Default\Network\Cookies -> C:\Windows\Temp\EdgeAutoFillerProfile_20260717_211656_0e5b59b6\Default\Network\Cookies
   java.io.UncheckedIOException: 复制文件失败: C:\Users\我的用户名\AppData\Local\Microsoft\Edge\User Data\Default\Network\Cookies -> C:\Windows\Temp\EdgeAutoFillerProfile_20260717_211656_0e5b59b6\Default\Network\Cookies
       at com.github.existed_name.courseevaluationautofiller.core.EdgeProfileResolver.lambda$copyDirectory$0(EdgeProfileResolver.java:282)
       at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
       at java.base/java.util.stream.ReferencePipeline$3$1.accept(ReferencePipeline.java:197)
       at java.base/java.util.Iterator.forEachRemaining(Iterator.java:133)
       at java.base/java.util.Spliterators$IteratorSpliterator.forEachRemaining(Spliterators.java:1939)
       at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:509)
       at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:499)
       at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:151)
       at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:174)
       at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
       at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:596)
       at com.github.existed_name.courseevaluationautofiller.core.EdgeProfileResolver.copyDirectory(EdgeProfileResolver.java:268)
       at com.github.existed_name.courseevaluationautofiller.core.EdgeProfileResolver.copyProfileEssentials(EdgeProfileResolver.java:226)
       at com.github.existed_name.courseevaluationautofiller.core.EdgeProfileResolver.doResolve(EdgeProfileResolver.java:125)
       at com.github.existed_name.courseevaluationautofiller.core.EdgeProfileResolver.resolve(EdgeProfileResolver.java:73)
       at com.github.existed_name.courseevaluationautofiller.core.BrowserManager.configureBrowser(BrowserManager.java:95)
       at com.github.existed_name.courseevaluationautofiller.core.BrowserManager.initEnvironment(BrowserManager.java:79)
       at com.github.existed_name.courseevaluationautofiller.AutoEvaluationMain.initializeEnvironment(AutoEvaluationMain.java:107)
       at com.github.existed_name.courseevaluationautofiller.AutoEvaluationMain.main(AutoEvaluationMain.java:54)
   Caused by: java.nio.file.FileSystemException: C:\Users\我的用户名\AppData\Local\Microsoft\Edge\User Data\Default\Network\Cookies -> C:\Windows\Temp\EdgeAutoFillerProfile_20260717_211656_0e5b59b6\Default\Network\Cookies: 另一个程序正在使用此文件，进程无法访问。
       at java.base/sun.nio.fs.WindowsException.translateToIOException(WindowsException.java:92)
       at java.base/sun.nio.fs.WindowsException.rethrowAsIOException(WindowsException.java:103)
       at java.base/sun.nio.fs.WindowsFileCopy.copy(WindowsFileCopy.java:220)
       at java.base/sun.nio.fs.WindowsFileSystemProvider.copy(WindowsFileSystemProvider.java:282)
       at java.base/java.nio.file.Files.copy(Files.java:1304)
       at com.github.existed_name.courseevaluationautofiller.core.EdgeProfileResolver.lambda$copyDirectory$0(EdgeProfileResolver.java:279)
       ... 18 more
   
   按回车键关闭程序...
   
   # 这里还要 2 个 Enter 才出来
   
   🔓 浏览器保持开启（手动关闭或设置 AUTO_CLOSE_BROWSER=true）
   
   Process finished with exit code 0
   ```




