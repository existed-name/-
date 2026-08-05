# 文档说明

* 该文档用于通过 功能/阶段 测试后由 claude code 编写 commit message

## BEFORE_COMMIT

* 在 commit 之前进行最后一轮检查, 主要检查流程是否齐全
1. 功能实现流程见 @CLAUDE_IMPL.md
2. bug 修复流程见 @CLAUDE_DEBUG.md
3. 确保我们完整走了每一步
   * 如果忽略了 Review 等等可以交给 Agent 完成的步骤, 则分配 subAgent 补充步骤
   * 理论上我应该手动 Test、告诉你们测试结果, 但如果我确实没有 Test, 需要你提醒我
4. 整理上下文
   * 内容要求已在 SKILL `multi-agent-strategy` 说明
   * 上下文放在 `dev-log/2026-07/当前phase/context-to-next-phase.md`
   * 记得派 ReviewAgent 检查
5. 然后就可以进行下一步的 commit 准备


## COMMIT

1. 首先 `git status` 确认修改了哪些文件
2. commit 分批策略
   * 每批 commit 之间为单向依赖
   1. 基础设施: 实体类/常量/工具/依赖/封装 sdk /公用设施
   2. 功能核心
   3. 技术文档
       * docs/Tech-Details
       * plan
       * CLAUDE.md
       * AI-Prompt/ 中的文档( 如 skill )
   4. 过程记录
       * dev-log
       * 其他 CLAUDE 系列文档
3. message 位置
   * 放在项目根目录的 `dev-log/2026-07/当前phase/commit-message.txt`
4. commit 排除内容
   * 即使 git status 显示修改也不要包含进来
   * Release-Notes 发布说明, 等我确认可以发布后才编辑
   * README 同上
5. message 要求
   * 应当清晰、易懂, 几句话讲清楚 where( 哪个地方 )、what( 干了什么 )、why( 为什么这样干 )
   * 语义连贯、不缩写字词、字词顺序符合人类阅读习惯
   * 遵循我的格式风格, 具体内容交给你编写

    ```text
    # 列举文件路径
    文件: ...
    # type( {版本号}_phase{当前阶段}_{本次变动主题} ): 摘要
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

6. 最后, 再次 `git status` 确认待提交文件是否完全包含

