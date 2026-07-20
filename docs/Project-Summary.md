

## 一、项目概览

| 项目 | 说明 |
|------|------|
| **用途** | 自动化填写高校教务系统中的"教学质量评价"问卷 |
| **目标系统** | 西南科技大学教务系统 (`matrix.dean.swust.edu.cn`) |
| **技术栈** | Java 21 + Selenium WebDriver 4.40 + Edge 浏览器 |
| **打包方式** | Maven Shade Plugin 打可执行 Fat JAR |

---

## 二、技术点梳理

### 1. 核心技术：Selenium WebDriver 自动化
- **浏览器驱动**：使用 `EdgeDriver` 操控 Microsoft Edge 浏览器
- **驱动分发**：`msedgedriver.exe` 内嵌在 `resources/` 中，运行时自动解压到临时目录（[BrowserManager.java](file:///D:/Users/Programming/Project-Uploaded-To-GitHub/Course-Evaluation-AutoFillerV1.0/src/main/java/com/github/existed_name/courseevaluationautofiller/core/BrowserManager.java#L82-L94)）
- **等待策略**：结合 **隐式等待**（全局 5s）+ **显式等待**（条件等待 10s）

### 2. 登录态复用（关键设计）
- 通过加载 Edge 的 **用户数据目录**（`User Data`）复用已有登录 Cookie
- 避免每次运行都需手动登录（[BrowserManager.java](file:///D:/Users/Programming/Project-Uploaded-To-GitHub/Course-Evaluation-AutoFillerV1.0/src/main/java/com/github/existed_name/courseevaluationautofiller/core/BrowserManager.java#L112-L114)）

### 3. 反自动化检测绕过
```java
options.addArguments("--disable-blink-features=AutomationControlled");
options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
```

（[BrowserManager.java](file:///D:/Users/Programming/Project-Uploaded-To-GitHub/Course-Evaluation-AutoFillerV1.0/src/main/java/com/github/existed_name/courseevaluationautofiller/core/BrowserManager.java#L103-L105)）

### 4. 鲁棒性设计：多 XPath 备用策略
所有页面元素定位都配置了 **多个 XPath 方案**，按优先级逐个尝试：
- 评价菜单定位：5 种 XPath（精确 ID → 文本匹配 → href 特征）
- 评价表格定位：4 种 XPath
- 评价按钮定位：4 种 XPath
- 登录状态检测：5 种标识元素

### 5. Stale Element 处理
页面刷新后元素会失效，主循环中通过 **重新查找按钮** 来避免（[AutoEvaluationMain.java](file:///D:/Users/Programming/Project-Uploaded-To-GitHub/Course-Evaluation-AutoFillerV1.0/src/main/java/com/github/existed_name/courseevaluationautofiller/AutoEvaluationMain.java#L213-L241)）

### 6. JavaScript 注入备用
当普通点击失败时，使用 `JavascriptExecutor` 执行点击（[FormFiller.java](file:///D:/Users/Programming/Project-Uploaded-To-GitHub/Course-Evaluation-AutoFillerV1.0/src/main/java/com/github/existed_name/courseevaluationautofiller/core/FormFiller.java#L206-L218)），甚至能移除按钮的 `disabled` 属性

---

## 三、功能实现流程

```
┌─────────────────────────────────────────────────────────────┐
│  阶段1: 环境初始化 (initializeEnvironment)                   │
│  ├── 强制结束 Edge 进程（避免端口占用）                       │
│  ├── 从 JAR 内解压 msedgedriver.exe 到临时目录              │
│  ├── 启动 Edge（复用用户配置，加载 Cookie）                  │
│  ├── 访问教务系统首页                                        │
│  └── 验证登录状态（检测登录成功标识元素）                    │
└─────────────────────────────────────────────────────────────┘
                              ↓
┌─────────────────────────────────────────────────────────────┐
│  阶段2: 导航到评价页 (navigateToEvaluationPage)              │
│  ├── 点击"教学质量评价"菜单（多 XPath 尝试）                 │
│  └── 等待页面跳转（URL 特征 + DOM 元素双重验证）             │
└─────────────────────────────────────────────────────────────┘
                              ↓
┌─────────────────────────────────────────────────────────────┐
│  阶段3: 批量评价 (batchEvaluate) —— 核心循环                 │
│  │                                                          │
│  ├── 提取待评价课程列表 (DataExtractor)                      │
│  │   ├── 先检测"全部完成"提示（"太棒了"提示框）              │
│  │   ├── 定位评价表格（多 XPath 备用）                       │
│  │   ├── 解析每行数据 → CourseEvaluation 对象               │
│  │   └── 过滤出需要评价的课程                               │
│  │                                                          │
│  ├── 对每门课程执行评价：                                    │
│  │   ├── 重新定位评价按钮（防 stale element）                │
│  │   ├── 点击"网上评价"进入问卷 (NavigationService)          │
│  │   ├── 填写问卷 (FormFiller)：                            │
│  │   │   ├── 等待问卷表格加载                                │
│  │   │   ├── 遍历所有题目，点击"非常满意"（data-opt="1"）   │
│  │   │   ├── 填写评语（默认"无"）                            │
│  │   │   ├── 点击提交按钮（支持移除 disabled）                │
│  │   │   └── 等待返回列表页                                  │
│  │   └── 成功计数 + 1                                       │
│  │                                                          │
│  └── 循环直到列表为空 或 达到最大尝试次数(100次)             │
└─────────────────────────────────────────────────────────────┘
                              ↓
┌─────────────────────────────────────────────────────────────┐
│  阶段4: 任务总结 (printSummary)                              │
│  └── 输出成功/失败数量统计                                   │
└─────────────────────────────────────────────────────────────┘
```


---

## 四、模块职责划分

| 类 | 职责 |
|----|------|
| **[AutoEvaluationMain](file:///D:/Users/Programming/Project-Uploaded-To-GitHub/Course-Evaluation-AutoFillerV1.0/src/main/java/com/github/existed_name/courseevaluationautofiller/AutoEvaluationMain.java)** | 主程序入口，编排整个流程，含错误恢复机制 |
| **[BrowserManager](file:///D:/Users/Programming/Project-Uploaded-To-GitHub/Course-Evaluation-AutoFillerV1.0/src/main/java/com/github/existed_name/courseevaluationautofiller/core/BrowserManager.java)** | 浏览器生命周期管理：启动、配置、登录验证、清理 |
| **[NavigationService](file:///D:/Users/Programming/Project-Uploaded-To-GitHub/Course-Evaluation-AutoFillerV1.0/src/main/java/com/github/existed_name/courseevaluationautofiller/core/NavigationService.java)** | 页面间导航：点击菜单、进入问卷、等待页面加载 |
| **[DataExtractor](file:///D:/Users/Programming/Project-Uploaded-To-GitHub/Course-Evaluation-AutoFillerV1.0/src/main/java/com/github/existed_name/courseevaluationautofiller/core/DataExtractor.java)** | 从评价列表页解析课程数据，检测"全部完成"状态 |
| **[FormFiller](file:///D:/Users/Programming/Project-Uploaded-To-GitHub/Course-Evaluation-AutoFillerV1.0/src/main/java/com/github/existed_name/courseevaluationautofiller/core/FormFiller.java)** | 问卷自动填写：选选项、填评语、提交 |
| **[CourseEvaluation](file:///D:/Users/Programming/Project-Uploaded-To-GitHub/Course-Evaluation-AutoFillerV1.0/src/main/java/com/github/existed_name/courseevaluationautofiller/model/CourseEvaluation.java)** | 数据模型（Java Record），封装课程信息 |
| **[SystemConfig](file:///D:/Users/Programming/Project-Uploaded-To-GitHub/Course-Evaluation-AutoFillerV1.0/src/main/java/com/github/existed_name/courseevaluationautofiller/config/SystemConfig.java)** | 集中管理所有配置：URL、XPath、超时时间、开关 |

---

## 五、亮点设计

1. **零配置运行**：Selenium Manager 自动管理驱动，无需内嵌二进制（v1.0.1）
2. **登录态持久化**：复用 Edge 用户配置，中文用户名下自动切换持久化 ASCII 目录
3. **容错能力强**：每个操作都有异常捕获 + 备用方案，系统级/课程级异常分离处理
4. **完成状态智能检测**：数据驱动方式（先定位表格 → 失败后 XPath 兜底），避免误判
5. **页面异常识别**（v1.0.1 Phase 2）：检测"非评教时间"等异常状态，给出友好提示而非笼统报错
6. **防检测**：移除自动化特征标识，降低被反爬检测的概率

如果你需要进一步了解某个模块的实现细节，或者想修改/扩展功能（比如支持其他学校教务系统、支持自定义评分等级等），可以继续问我！