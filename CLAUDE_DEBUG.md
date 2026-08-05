## 文档说明
* 该文档用于手动测试、记录情况后, 交给 claude code 进行问题排查、修复

## Debug 流程
* Info → Analyze → Solution → Judge → Plan → Fix → Review → Test

1. 读取测试记录
    * @dev-log/2026-07/phase04-打包脚本与发布流程优化/test08-preview.md
    * 控制台输出、浏览器反应
2. 多个 AnalyzeAgent 从多维度解读测试记录, 向你汇报分析
    * Terminal 输出的格式是否整齐、信息是否清晰
    * Terminal 输出中的乱码问题
    * Terminal 输出顺序是否符合代码预期
    * Terminal 输出是否对技术型、非技术型用户友好, 优化方向
    * Terminal 输出的 `警告/提示` 是否合理、是否能发现潜在问题
    * [main]根据 Terminal 异常信息推测报错代码位置、报错真正的原因
    * [main]根据浏览器反应描述推测代码 bug、位置
3. 你接收、整合 AnalyzeAgents 的分析结果
    * 判断问题是否需要解决
    * 规划问题的解决方案
    * 每个问题的解决方案由 1 个 JudgeAgent 评价分析
    * 整合最终解决方案
4. 规划修复/优化 @CLAUDE_OVERALL_PLAN.md
    * 如果需要的话, 再单独制订修复 Plan
5. 分配任务给 FixAgent 修复对应的问题
6. ReviewAgent 轻量级 Code Review
    * 向你汇报 Review 情况, 确定没有明显语法/逻辑问题
    * 你根据情况, 判断是否需要修复问题, 并分配 FixAgent 修复需要修复的问题
7. 我来测: 启动脚本、测试评价课程
    * 其他内容直接交给你们测试, 比如打包脚本

## 开发约束
* @CLAUDE_DEV.md




