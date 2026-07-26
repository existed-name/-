项目：Course-Evaluation-AutoFiller v1.0.1
已完成：Phase 2 页面状态识别增强（4 批 commit 已提交）
当前工作区未提交：CLAUDE_OVERALL_PLAN.md 更新

待决定方向：
1. Phase 1 收尾（推荐下一步）：关 ENABLE_ASCII_PROFILE_REDIRECT 开关 → 测试直连中文路径 → 清理
   EdgeProfileResolver/PathUtils/SeleniumManagerCacheResolver 等无用代码
2. Phase 3：SLF4J + Logback 替换 System.out.println，修复 PowerShell 编码

关键文件位置：
- 开关：src/main/java/.../config/SystemConfig.java:49
- 需清理：core/EdgeProfileResolver.java、core/util/PathUtils.java、core/SeleniumManagerCacheResolver.java
- 规划文档：CLAUDE_OVERALL_PLAN.md（已更新）
- 开发约束：CLAUDE_DEV.md