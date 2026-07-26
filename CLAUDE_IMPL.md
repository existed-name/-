# claude code 实现流程

## 功能需求
* 新版本: v1.0.1
* 开发阶段: phase02-页面状态识别增强
* 方向: **轻量级、极简方案、体验友好**

## 实现流程
* Question/Plan → Impl → Review → Test → Debug → Docs → commit

1. Question/Plan
    * @CLAUDE_OVERALL_PLAN.md 记录了该版本全局规划、该阶段初步实施计划
    * 首先需要 QuestinAgent 质疑 @CLAUDE_OVERALL_PLAN.md 对该阶段的设计
    * 然后 DesignAgent 设计对应的解决方案
    * 你进行初步评估
    * PlanAgent 再规划具体实现方案
    * 然后 GrillAgent 分别从 `轻量程度, 可实现性, 方向正确性, 拓展维护性, 用户体验` 角度, 拷打 Plan
    * 你整合 Final Impl Plan
2. Impl
    * 多 ImplAgent 同步实现
    * 搭好需要的基础设施/公共组件
    * 实现该功能核心代码
    * 每个 ImplAgent 应当对自己负责的模块 Self-Check, 修复明显的语法/逻辑错误
3. Review
    * 多个 ReviewAgent 分别负责 1 个维度的 Code Review
    * 向你汇报检查结果
    * 你判断是否需要修改文件, 然后将需要修改的问题分配给 FixAgent
4. Test
    * 我来手动运行代码, 记录程序输出、浏览器运行情况
5. Debug
    * Test 后我们再来看, 现在不考虑
6. Docs
    * 完善相关文档
    * 比如
      - @docs/Tech-Details.md 技术文档
      - @CLAUDE_OVERALL_PLAN.md 规划文档
      - @docs/Project-Summary.md
    * 整理当前对话的上下文、重要信息
      - 用于阶段总结( 纯干货 ) + 衔接下一阶段
      - 放到 `dev-log/2026-07/phase{当前编号}-{phase主题}/context-to-next-phase.md`
7. Commit
    * 等我确认该阶段测试通过后, 我们再来整理 commit message

## 开发约束
* @CLAUDE_DEV.md





