# 第 1 轮测试

* 总结: 都没过 + 乱码, 奇怪我原来的脚本运行应该也不是这个样子???

1. IDEA Terminal
    * Engine = reworked 2025
    * 用的 cmd.exe
    * 运行很奇怪, 明明有 `chcp 65001 还是乱码`

    ```shell
    Microsoft Windows [版本 10.0.26200.8655]
    (c) Microsoft Corporation。保留所有权利。
    
    D:\Users\Programming\GitHub-Projects\Course-Evaluation-AutoFiller>Auto-Packaging.bat
    'LE' 不是内部或外部命令，也不是可运行的程序
    或批处理文件。
      | - 缃戠粶闂瀵艰嚧 Maven 鏃犳硶瑙ｆ瀽琛ㄨ揪寮?    pause
    '渚濊禆' 不是内部或外部命令，也不是可运行的程序
    或批处理文件。
    系统找不到指定的路径。
    '5]' 不是内部或外部命令，也不是可运行的程序
    或批处理文件。
    'oding' 不是内部或外部命令，也不是可运行的程序
    或批处理文件。
    [OK] 搴旂敤闀滃儚鎵撳寘瀹屾垚锛歅ackaging/app-image/璇剧▼璇勪环鏀跺壊鏈?
    '-version' 不是内部或外部命令，也不是可运行的程序
    或批处理文件。
    [INFO] 濡傞渶鐢熸垚 EXE 瀹夎鍖咃紝璇峰畨瑁?WiX Toolset 鍚庨噸鏂拌繍琛屾鑴氭湰
    '細' 不是内部或外部命令，也不是可运行的程序
    或批处理文件。
    '璇剧▼璇勪环鏀跺壊鏈?' 不是内部或外部命令，也不是可运行的程序
    或批处理文件。
    '敹鍓叉満.exe' 不是内部或外部命令，也不是可运行的程序
    或批处理文件。
    'E' 不是内部或外部命令，也不是可运行的程序
    或批处理文件。
    '[鎻愮ず]' 不是内部或外部命令，也不是可运行的程序
    或批处理文件。
    '鏈€缁堝彂甯冧粎闇€锛歵arget' 不是内部或外部命令，也不是可运行的程序
    或批处理文件。
    ------------------------------
    
    请按任意键继续. . . 
    
    D:\Users\Programming\GitHub-Projects\Course-Evaluation-AutoFiller>  
    ```

2. 换成 windows cmd

   ```shell
   D:\Users\Programming\GitHub-Projects\Course-Evaluation-AutoFiller>./Auto-Packaging.bat
   '.' 不是内部或外部命令，也不是可运行的程序
   或批处理文件。
   
   D:\Users\Programming\GitHub-Projects\Course-Evaluation-AutoFiller>Auto-Packaging.bat
   'LE' 不是内部或外部命令，也不是可运行的程序
   或批处理文件。
     | - 缃戠粶闂瀵艰嚧 Maven 鏃犳硶瑙ｆ瀽琛ㄨ揪寮?    pause
   '渚濊禆' 不是内部或外部命令，也不是可运行的程序
   或批处理文件。
   系统找不到指定的路径。
   '5]' 不是内部或外部命令，也不是可运行的程序
   或批处理文件。
   'oding' 不是内部或外部命令，也不是可运行的程序
   或批处理文件。
   [OK] 搴旂敤闀滃儚鎵撳寘瀹屾垚锛歅ackaging/app-image/璇剧▼璇勪环鏀跺壊鏈?
   '-version' 不是内部或外部命令，也不是可运行的程序
   或批处理文件。
   [INFO] 濡傞渶鐢熸垚 EXE 瀹夎鍖咃紝璇峰畨瑁?WiX Toolset 鍚庨噸鏂拌繍琛屾鑴氭湰
   '細' 不是内部或外部命令，也不是可运行的程序
   或批处理文件。
   '璇剧▼璇勪环鏀跺壊鏈?' 不是内部或外部命令，也不是可运行的程序
   或批处理文件。
   '敹鍓叉満.exe' 不是内部或外部命令，也不是可运行的程序
   或批处理文件。
   'E' 不是内部或外部命令，也不是可运行的程序
   或批处理文件。
   '[鎻愮ず]' 不是内部或外部命令，也不是可运行的程序
   或批处理文件。
   '鏈€缁堝彂甯冧粎闇€锛歵arget' 不是内部或外部命令，也不是可运行的程序
   或批处理文件。
   ------------------------------
   
   请按任意键继续. . .
   
   D:\Users\Programming\GitHub-Projects\Course-Evaluation-AutoFiller>
   ```

3. powershell

    ```shell
    PS D:\Users\Programming\GitHub-Projects\Course-Evaluation-AutoFiller> Auto-Packaging.bat
    Auto-Packaging.bat : 无法将“Auto-Packaging.bat”项识别为 cmdlet、函数、脚本文件或可运行程序的名称。请检查名称的拼写，如果包括路径
    ，请确保路径正确，然后再试一次。
    所在位置 行:1 字符: 1
    + Auto-Packaging.bat
    + ~~~~~~~~~~~~~~~~~~
    + CategoryInfo          : ObjectNotFound: (Auto-Packaging.bat:String) [], CommandNotFoundException
    + FullyQualifiedErrorId : CommandNotFoundException
    
    
    Suggestion [3,General]: 找不到命令 Auto-Packaging.bat，但它确实存在于当前位置。默认情况下，Windows PowerShell 不会从当前位置加载命令。如果信任此命令，请改为键入“.\Auto-Packaging.bat”。有关详细信息，请参阅 "get-help about_Command_Precedence"。
    PS D:\Users\Programming\GitHub-Projects\Course-Evaluation-AutoFiller> D:\Users\Programming\GitHub-Projects\Course-Evaluation-AutoFiller\Auto-Packaging.bat
    'LE' 不是内部或外部命令，也不是可运行的程序
    或批处理文件。
    | - 缃戠粶闂瀵艰嚧 Maven 鏃犳硶瑙ｆ瀽琛ㄨ揪寮?    pause
    '渚濊禆' 不是内部或外部命令，也不是可运行的程序
    或批处理文件。
    系统找不到指定的路径。
    '5]' 不是内部或外部命令，也不是可运行的程序
    或批处理文件。
    'oding' 不是内部或外部命令，也不是可运行的程序
    或批处理文件。
    [OK] 搴旂敤闀滃儚鎵撳寘瀹屾垚锛歅ackaging/app-image/璇剧▼璇勪环鏀跺壊鏈?
    '-version' 不是内部或外部命令，也不是可运行的程序
    或批处理文件。
    [INFO] 濡傞渶鐢熸垚 EXE 瀹夎鍖咃紝璇峰畨瑁?WiX Toolset 鍚庨噸鏂拌繍琛屾鑴氭湰
    '細' 不是内部或外部命令，也不是可运行的程序
    或批处理文件。
    '璇剧▼璇勪环鏀跺壊鏈?' 不是内部或外部命令，也不是可运行的程序
    或批处理文件。
    '敹鍓叉満.exe' 不是内部或外部命令，也不是可运行的程序
    或批处理文件。
    'E' 不是内部或外部命令，也不是可运行的程序
    或批处理文件。
    '[鎻愮ず]' 不是内部或外部命令，也不是可运行的程序
    或批处理文件。
    '鏈€缁堝彂甯冧粎闇€锛歵arget' 不是内部或外部命令，也不是可运行的程序
    或批处理文件。
    ------------------------------
    
    请按任意键继续. . .
    PS D:\Users\Programming\GitHub-Projects\Course-Evaluation-AutoFiller>
    ```


