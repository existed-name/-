# 文档说明
* 在 commit 之前进行最后一轮检查, 主要检查流程是否齐全

## Prompt
1. 功能实现流程见 @CLAUDE_IMPL.md
2. bug 修复流程见 @CLAUDE_DEBUG.md
3. 确保我们完整走了每一步
    * 如果忽略了 Review 等等可以交给 Agent 完成的步骤, 则分配 subAgent 补充步骤
    * 理论上我应该手动 Test、告诉你们测试结果, 但如果我确实没有 Test, 需要你提醒我
4. 然后就可以进行 @CLAUDE_COMMIT.md


