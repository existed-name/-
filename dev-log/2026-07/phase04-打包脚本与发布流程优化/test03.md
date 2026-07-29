# 第 3 轮测试

* 基本都是一样的报错信息

1. IDEA Terminal

    ```shell
    Active code page: 65001                                                                                                            
    ========================================                                                                                           
       课程评价收割机 - 全自动打包脚本                                                                                                 
    ========================================                                                                                           
                                                                                                                                       
    [INFO] 工作目录: D:\Users\Programming\GitHub-Projects\Course-Evaluation-AutoFiller                                                 
                                                                                                                                       
    '�复运行' is not recognized as an internal or external command,                                                                    
    operable program or batch file.                                                                                                    
                                                                                                                                       
    [STEP 0/5] 环境准备...                                                                                                             
                                                                                                                                       
    '从' is not recognized as an internal or external command,                                                                         
    operable program or batch file.                                                                                                    
    [WARN] Maven 版本提取失败，尝试从 pom.xml 直接提取...                                                                              
    [WARN] Maven artifactId 提取失败，尝试从 pom.xml 直接提取...                                                                       
    [OK] JAR 版本: [ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/LifecyclePhaseNotFoundException, 发布版本: 1.0.1
    [OK] Fat JAR: target/[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/LifecyclePhaseNotFoundException-[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/LifecyclePhaseNotFoundException.jar
    
    [INFO] 检测到旧脚本 docs/Auto-Packaging.bat（已标记废弃）
    '��用项目根目录的' is not recognized as an internal or external command,
    operable program or batch file.
    
    [STEP 1/5] Maven 构建 Fat JAR...
    [INFO] 正在执行 mvn clean package（首次运行需下载依赖，耗时较长）...
    | was unexpected at this time.
    
    D:\Users\Programming\GitHub-Projects\Course-Evaluation-AutoFiller>
    ```

2. 文件资源管理器直接点击运行脚本

    ```shell
    同上, 但是最后一闪而过关了窗口
    ```

3. cmd

    ```shell
    Active code page: 65001
    ========================================
       课程评价收割机 - 全自动打包脚本
    ========================================
    
    [INFO] 工作目录: D:\Users\Programming\GitHub-Projects\Course-Evaluation-AutoFiller
    
    '�复运行' is not recognized as an internal or external command,
    operable program or batch file.
    
    [STEP 0/5] 环境准备...
    
    '从' is not recognized as an internal or external command,
    operable program or batch file.
    [WARN] Maven 版本提取失败，尝试从 pom.xml 直接提取...
    [WARN] Maven artifactId 提取失败，尝试从 pom.xml 直接提取...
    [OK] JAR 版本: [ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/LifecyclePhaseNotFoundException, 发布版本: 1.0.1
    [OK] Fat JAR: target/[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/LifecyclePhaseNotFoundException-[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/LifecyclePhaseNotFoundException.jar
    
    [INFO] 检测到旧脚本 docs/Auto-Packaging.bat（已标记废弃）
    '��用项目根目录的' is not recognized as an internal or external command,
    operable program or batch file.
    
    [STEP 1/5] Maven 构建 Fat JAR...
    [INFO] 正在执行 mvn clean package（首次运行需下载依赖，耗时较长）...
    | was unexpected at this time.
    
    D:\Users\Programming\GitHub-Projects\Course-Evaluation-AutoFiller>
    ```

4. Powershell

    ```shell
    Active code page: 65001
    ========================================
       课程评价收割机 - 全自动打包脚本
    ========================================
    
    [INFO] 工作目录: D:\Users\Programming\GitHub-Projects\Course-Evaluation-AutoFiller
    
    '�复运行' is not recognized as an internal or external command,
    operable program or batch file.
    
    [STEP 0/5] 环境准备...
    
    '从' is not recognized as an internal or external command,
    operable program or batch file.
    [WARN] Maven 版本提取失败，尝试从 pom.xml 直接提取...
    [WARN] Maven artifactId 提取失败，尝试从 pom.xml 直接提取...
    [OK] JAR 版本: [ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/LifecyclePhaseNotFoundException, 发布版本: 1.0.1
    [OK] Fat JAR: target/[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/LifecyclePhaseNotFoundException-[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/LifecyclePhaseNotFoundException.jar
    
    [INFO] 检测到旧脚本 docs/Auto-Packaging.bat（已标记废弃）
    '��用项目根目录的' is not recognized as an internal or external command,
    operable program or batch file.
    
    [STEP 1/5] Maven 构建 Fat JAR...
    [INFO] 正在执行 mvn clean package（首次运行需下载依赖，耗时较长）...
    | was unexpected at this time.
    PS D:\Users\Programming\GitHub-Projects\Course-Evaluation-AutoFiller>
    ```

