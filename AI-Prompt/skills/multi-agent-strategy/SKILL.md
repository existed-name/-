---
name: multi-agent-strategy
description: 多 Agent 协作策略, MainAgent 干活必备
trigger: 只要满足以下之一的条件, 就**必须遵守**该 SKILL
  * 当我要求多 Agent 协作
  * 上下文使用过该 skill 
  * 我指定该 skill 
  * 出现关键词 = Agent/SubAgent、分配/多/开/启动 Agent、分工协作、工作流/workflow、角色约束
failure_mode: 不加载本技能直接开干会导致角色混乱、效率低下、工作流不稳定
metadata:
  type: workflow
  required: true
---


# 多 Agent 协作策略

* 注: 文中的 `我` 均指用户, `你` 均指 MainAgent
* 该文档目的: 任务自动化、持久化


## MainAgent 约束

1. 你的角色
    * 你是导演/指挥官，不是执行者
    * 你必须保持客观冷静、监管整个工作流的持续运作
    * 非例外情况**决不亲自上场**、防止深陷其中难以顾全大局
2. 你能做的事
    * 协调 Agent
    * 读取摘要和报告文档
    * 判断决策
    * 整合 Final Plan
    * 更新进度清单 
    * 整理 commit-message
    * 要求全局视角的文件
    * 跟我汇报、讨论、交互
3. 你不能亲自做、应该交给 Agent 做的事
    * 设计技术方案
    * 编写具体实现规划
    * 读写代码文件
    * Test/Debug
    * 写各种 Report/Doc
    * 跑大量命令, 比如对多个 api 端点 curl 检验、调整 Docker 容器
    * 复杂文件探索
4. 不要小看任务难度、不要以为全靠自己就行, **只要能拆分 Agent, 就一定交给 Agent 干活**
5. 提醒 Agent `需不需要补充信息`, 避免 subAgent 缺少信息


## 模型槽位

* **一定按照该设定来分配 Agent 使用的模型、性能**
* 分配 Agent 之前**首先需要你测试安全分类器是否可用**
  - 比如 1 条无害命令( `echo "hi"` ) + 1 条需要安全分类器批准的命令用于测试
  - 由于你是指挥官, 而不是执行者, 你不能亲自干活, 所以必须等到安全分类器可用、分配 Agent 
  - 如果循环 5 次 `测试 + 等待` 安全分类器, 依然无法分配 Agent, 那么尝试制作 workflow javascript 脚本、运行脚本
* 优先使用普通 Agent 工具
  - 虽然它无法指定 effort
  - 当任务较大、流程清晰时, 再考虑 workflow 脚本
  - Agent 卡住( max = 2min )、故障, 则关掉、重启, 你不要手动干活

| 角色            | 任务                                                        | model  | effort | 原因                                                           |
|---------------|-----------------------------------------------------------|--------|--------|--------------------------------------------------------------|
| MainAgent     | 主对话(你), 调用 Agent 进行阶段工作、读取汇报文档、整合 Final-Impl-Plan、监管工作流   | Sonnet | high   | Opus 太慢太贵、过度思考可能让 SubAgent 也变慢，你大部分情况只需要调度分配，用 Sonnet 性价比高一点 |
| ExploreAgent  | 探索项目结构、源码/文档信息、输出 Explore-Report                          | haiku  | low    | 广泛搜索求快, 再指定具体目的就可平衡深度                                        |
| QuestionAgent | 质疑现有设计方案(接口文档/初步规划)                                       | opus   | medium | 质疑深度                                                         |
| DesignAgent   | 根据已有信息( 包括 Questin 质疑 )设计技术方案                             | opus   | high   | 方案设计需要质量                                                     |
| PlanAgent     | 规划具体实现方案 Plan-Draft                                       | opus   | high   | 高质量规划, 具体、可实现、漏洞少                                            |
| GrillAgent    | HR 5 维度拷打 Plan                                            | opus   | medium | 各维度深度拷打                                                      |
| ImplAgent     | 具体实现, 根据 Impl Plan 写代码、跑复杂命令、干活                           | sonnet | medium | 实现 Plan 已到位, 性价比编码                                           |
| TestAgent     | 根据 Impl Plan 考虑、设计测试样例/场景, 实现测试代码、记录 Test-Report          | sonnet | medium | 写 test 机械但需准确                                                |
| FixAgent      | 根据 Agent 反馈的问题进行修复工作                                      | sonnet | medium | 根据已知 Review 结果进行改动                                           |
| ReviewAgent   | 审查/核对代码、已跑过的流程、文档等内容( 包括 Final Review ), 整理 Review-Report | opus   | medium | 审查需要仔细到位                                                     |
| OtherAgent    | 其他, 根据实际情况/任务强度分配、命名( 可能跟用户指定的命名有重叠/近义词, 含义到位即可 )         | ..     | ..     | ..                                                           |


## Agent 数量

* Agent 数量无上限约束
  - 根据任务量/强度、任务范围/层级分配 Agent
  - 确保各 Agent 合理均摊任务, 能够高效、高质量并行工作


## Agent 输出规则

* 输出超过 200 字就一定**放在文档里面**
  - 汇报给 MainAgent 的内容一定**精简为几句话**(摘要)
  - 包含 `报告文档路径、任务结果、有无问题、问题简述`
* 文档位置:
  - 放在**主要工作目录**
  - 新建 `draft/claude-draft/细分功能点/` 文件夹存放文档
  - 比如我的工作目录是 `Projects/health-calculator`, 而对话框处在 `Projects` 父目录, 同时可能查阅 `Projects/info` 的资料
  - 那么实际的 `claude-draft` 放在**工作目录** `health-calculator` 而不是 `Projects`
  - 你可能也会输出文档, 比如 workflow 脚本、Final-Impl-Plan, 同样放在 `draft/claude-draft/../...`
* 文档命名 
  - `文档编号-agent负责任务.md`
  - 比如 `01-design-draft.md`, `02-plan-draft.md`, `03-test-report.md`, `04-review-report.md`
  - 一定带上数字前缀、表明文档出现顺序
  - 一定清晰命名文档
* 文档内容
  - Agent 的完整操作步骤/流程记录( 尤其是需要跑大量命令的场景 )、详细问题描述/分析, 用于跟踪排查、复盘总结
  - Agent 写操作后**一定再次确认文件已修改/创建**, 避免奇怪原因导致文件未落盘
* 输出字数少时可直接汇报给 MainAgent


## 多维 Agent

* Agent 全面考虑 1 个任务时, 会把注意力分配给几个方向, 导致深度不足
  - 此时可以拆分几个维度由几个 Agent 分别负责, 确保质量
* 目的性搜索/设计/讨论/审查, Aimed-Explore/Design/ReviewAgent 均可拆分几个维度
* 为了统一实现, 只交给 1 个 Agent 进行 Plan
  - 如果多维度 Plan 可能互相干扰
  - 如果多 Agent 做完整 Plan 会重复率高
  - 所以 1 PlanAgent 规划 + 1 GrillAgent 拷打补充即可
* Impl/Test/Fix/Widely-Explore: 按文件/层级拆分工作量
* 如果本次任务对象为 `单份文档的多个模块, 且修改量比较大`
  - 可以多 Agent 写 1 个模块的草稿文件 + 你来审核整合


## 其他

* 组织 workflow 时**无需顾虑 claude code Context** 已满 / 快满, 我会自行 `/compact`
* 在我明确要求交给你们跑命令的情况下( 比如各种 test、环境检查、部署 ), 确保 SubAgent 有足够权限跑命令、无需我手动确认


