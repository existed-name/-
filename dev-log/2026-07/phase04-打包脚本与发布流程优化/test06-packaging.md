# 第 6 轮测试

* 发现 claude code 给的 commit-message.txt 有 1 行

    ```text
      - test05: 最终全链路验证通过
    ```
  
* 而我之前只有 test01 ~ 04 都是测试打包脚本的, test05 是我看他们跑出来了 app 就测试了一下
* 那么这个 test06 算是补测打包脚本的, 只不过按照时间顺序排在 06 而不是 05

* 不删 Packaging 文件夹直接跑脚本

  ```shell
  Active code page: 65001                                                                                                            
  ========================================                                                                                           
     课程评价收割机 - 全自动打包脚本                                                                                                 
  ========================================                                                                                           
                                                                                                                                     
  [INFO] 工作目录: D:\Users\Programming\GitHub-Projects\Course-Evaluation-AutoFiller                                                 
                                                                                                                                     
                                                                                                                                     
  [STEP 0/5] 环境准备...                                                                                                             
                                                                                                                                     
  [INFO] 从 pom.xml 提取版本号...                                                                                                    
  [OK] JAR 版本: 1.0, 发布版本: 1.0.1                                                                                                
  [OK] Fat JAR: target/Course-Evaluation-AutoFillerV1.0-1.0.jar                                                                      
                                                                                                                                     
  [INFO] 检测到旧脚本 docs/Auto-Packaging.bat[已标记废弃]                                                                            
    - 请使用项目根目录的 Auto-Packaging.bat                                                                                          
                                                                                                                                     
  [STEP 1/5] Maven 构建 Fat JAR...                                                                                                   
  [INFO] 正在执行 mvn clean package（首次运行需下载依赖，耗时较长）...                                                               
  [OK] Fat JAR 构建完成：target/Course-Evaluation-AutoFillerV1.0-1.0.jar                                                             
                                                                                                                                     
  [STEP 2/5] 剪裁 JRE（jlink）...                                                                                                    
  [INFO] 使用模块：java.base,java.compiler,java.desktop,java.instrument,java.logging,java.net.http,java.xml,jdk.httpserver,jdk.unsupported
  [INFO] 清理旧的 JRE 目录...
  [OK] JRE 剪裁完成：Packaging/jre/
  
  [STEP 3/5] 打包应用镜像（app-image）...
  [INFO] 清理旧的 app-image 目录...
  [OK] 应用镜像打包完成：Packaging/app-image/课程评价收割机/
  
  [STEP 4/5] 打包 EXE 安装程序...
  [INFO] 清理旧的 exe 目录...
  [OK] EXE 安装程序打包完成：Packaging/exe/
  
  ========================================
          打包完成 - 产物汇总
  ========================================
  
  [1] Fat JAR（可直接运行）：
      路径：target/Course-Evaluation-AutoFillerV1.0-1.0.jar
      大小：27708 KB
  
  [2] 剪裁 JRE（中间产物，供 app-image/exe 使用）：
      路径：Packaging/jre/
  
  [3] 应用镜像（绿色免安装版）：
  'ckaging' is not recognized as an internal or external command,
  operable program or batch file.
      运行：直接执行 Packaging/app-image/课程评价收割机/课程评价收割机.exe
  
  [4] EXE 安装包：
      路径：Packaging/exe/
  
  ------------------------------
  [提示] 中间产物（Packaging/jre/、Packaging/app-image/）如不再需要可手动删除
  [提示] 最终发布仅需：target/*.jar + Packaging/exe/
  ------------------------------
  
  Press any key to continue . . . 
  ```

* 简单测试打出来的 app
  1. 绿色安装包, 效果同 test05
  2. 没删已注册的 app , 直接跑 exe 安装器
      * 闪过安装界面, 还是原来的样子
      * 可能之后可以参考各种 app 补充安装覆盖, 新版本安装器询问用户、然后确认安装后覆盖旧版本


