# 文档说明
* 该文档用于通过 功能/阶段 测试后由 claude code 编写 commit message
* 确保已经进行了 @CLAUDE_BEFORE_COMMIT.md 检查

## Prompt
1. 当前开发阶段: @CLAUDE_OVERALL_PLAN.md 的 `phase01-驱动管理与退出清理`
2. 需要你参考 Plan 文档、上下文、我们本阶段改动的代码文件( `git status` )
    * 分批整理 commit message + files
      1. 基础设施: 常量/工具/依赖/封装 sdk /公用设施
      2. 功能核心
      3. 技术文档: docs/Tech-Details, CLAUDE 系列
      4. 过程记录: dev-log
    * 每批 commit 之间为单向依赖
    * 放在 @dev-log/2026-07/phase01-收尾-关闭数据目录重定向/commit-message.txt
    * 排除内容( 即使 git status 显示修改也不要包含进来 )
      - Release-Notes 发布说明, 等我确认可以发布后才编辑
      - README 同上
3. 示例
   * 遵循我的格式风格, 具体内容交给你编写

    ```text
    # 列举文件
    文件: ...
    # type( v{版本号}_phase{阶段编号}_{本次变动主题} )
    feat( v1.0.1_phase01_edge-driver ): 移除 edgedriver.exe, 改用 maven 依赖, 避免不兼容 Edge 版本、减少体积
    
    * 大点 1: 精简说明
      - 小点 1A
      
    * 大点 2: ...
      - 如果内容比较多, 可以分 `小点`
    
    * 测试发现 n 个问题
      - ..
        * 原因: ..
        * 解决方法: ..
    ...
    ```


