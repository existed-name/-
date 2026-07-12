# 项目技术要点

**目录**

- [1. 核心技术栈](#1-核心技术栈)
  - [1.1 Java 21](#11-java-21)
  - [1.2 Selenium WebDriver 4.40](#12-selenium-webdriver-440)
  - [1.3 Microsoft Edge / EdgeDriver](#13-microsoft-edge--edgedriver)
  - [1.4 Maven Shade Plugin（Fat JAR）](#14-maven-shade-pluginfat-jar)
- [2. 整体架构与执行流程](#2-整体架构与执行流程)
  - [2.1 模块职责](#21-模块职责)
  - [2.2 四阶段主流程](#22-四阶段主流程)
  - [2.3 数据流转](#23-数据流转)
- [3. 浏览器环境管理](#3-浏览器环境管理)
  - [3.1 驱动内嵌与临时解压](#31-驱动内嵌与临时解压)
  - [3.2 Edge 启动配置](#32-edge-启动配置)
    - [3.2.1 反自动化检测](#321-反自动化检测)
    - [3.2.2 用户数据目录复用](#322-用户数据目录复用)
  - [3.3 进程清理](#33-进程清理)
- [4. 登录态与页面验证](#4-登录态与页面验证)
  - [4.1 登录态复用原理](#41-登录态复用原理)
  - [4.2 登录验证策略](#42-登录验证策略)
  - [4.3 页面跳转验证](#43-页面跳转验证)
- [5. 元素定位策略](#5-元素定位策略)
  - [5.1 多 XPath 备用方案](#51-多-xpath-备用方案)
  - [5.2 normalize-space 与 contains 技巧](#52-normalize-space-与-contains-技巧)
  - [5.3 相对 XPath 与作用域搜索](#53-相对-xpath-与作用域搜索)
- [6. 等待策略](#6-等待策略)
  - [6.1 隐式等待与显式等待的配合](#61-隐式等待与显式等待的配合)
  - [6.2 WebDriverWait + ExpectedConditions](#62-webdriverwait--expectedconditions)
  - [6.3 URL 与 DOM 双重等待](#63-url-与-dom-双重等待)
- [7. 数据提取与模型](#7-数据提取与模型)
  - [7.1 空列表/完成状态检测](#71-空列表完成状态检测)
  - [7.2 表格解析](#72-表格解析)
  - [7.3 CourseEvaluation Record](#73-courseevaluation-record)
- [8. 问卷自动填写](#8-问卷自动填写)
  - [8.1 批量选择“非常满意”](#81-批量选择非常满意)
  - [8.2 评语填写](#82-评语填写)
  - [8.3 提交按钮禁用处理](#83-提交按钮禁用处理)
  - [8.4 JavaScript 备用点击](#84-javascript-备用点击)
- [9. 稳定性与错误恢复](#9-稳定性与错误恢复)
  - [9.1 Stale Element 重定位](#91-stale-element-重定位)
  - [9.2 单课程失败恢复](#92-单课程失败恢复)
  - [9.3 最大尝试次数](#93-最大尝试次数)
- [10. 配置管理](#10-配置管理)
  - [10.1 SystemConfig 集中配置](#101-systemconfig-集中配置)
  - [10.2 可调整项说明](#102-可调整项说明)
- [11. 打包与运行](#11-打包与运行)
  - [11.1 Maven Shade 打包](#111-maven-shade-打包)
  - [11.2 运行 Fat JAR](#112-运行-fat-jar)
  - [11.3 Windows 控制台 UTF-8 处理](#113-windows-控制台-utf-8-处理)
- [12. 调试与最佳实践](#12-调试与最佳实践)
  - [12.1 调试技巧](#121-调试技巧)
  - [12.2 XPath 编写原则](#122-xpath-编写原则)
  - [12.3 异常处理原则](#123-异常处理原则)
- [13. 常见坑点](#13-常见坑点)
- [14. 总结](#14-总结)

---

## 1. 核心技术栈

本项目是一个仅在 Windows 上运行的 Java 桌面自动化工具，用于自动填写西南科技大学教务系统（`matrix.dean.swust.edu.cn`）中的“教学质量评价”问卷。

| 技术/工具 | 版本/说明 | 作用 |
|---|---|---|
| Java | 21 | 开发语言，`maven.compiler.source/target = 21` |
| Selenium WebDriver | 4.40.0 | 浏览器自动化核心框架 |
| selenium-edge-driver | 4.40.0 | Microsoft Edge 专用驱动封装 |
| Microsoft Edge | 最新稳定版 | 目标浏览器 |
| Maven | — | 构建工具 |
| Maven Shade Plugin | 3.6.1 | 打包所有依赖为可执行 Fat JAR |
| SLF4J-simple | 2.0.17 | 消除 Selenium 日志门面警告 |
| msedgedriver.exe | 内嵌于 `resources/` | Edge WebDriver 二进制，运行时自动解压 |

### 1.1 Java 21

项目使用 Java 21 作为编译和运行目标：

```xml
<!-- pom.xml -->
<properties>
    <maven.compiler.source>21</maven.compiler.source>
    <maven.compiler.target>21</maven.compiler.target>
    <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
</properties>
```

源码中实际使用的 Java 新特性：
- **`record`**：用于定义不可变的数据模型 `CourseEvaluation`；
- **`var`** / 类型推断：部分局部变量使用 `var`；
- **标准库**：`java.time.Duration`、`java.nio.file.Files`、`java.nio.file.StandardCopyOption`。

### 1.2 Selenium WebDriver 4.40

Selenium 提供了统一的浏览器自动化 API。本项目只使用 Edge，因此主要依赖：

```xml
<dependency>
    <groupId>org.seleniumhq.selenium</groupId>
    <artifactId>selenium-java</artifactId>
    <version>${selenium.version}</version>
</dependency>
<dependency>
    <groupId>org.seleniumhq.selenium</groupId>
    <artifactId>selenium-edge-driver</artifactId>
    <version>${selenium.version}</version>
</dependency>
```

关键 API：
- `EdgeDriver` / `EdgeOptions`：启动和配置浏览器；
- `WebDriverWait` / `ExpectedConditions`：显式等待；
- `By.xpath(...)`：元素定位；
- `JavascriptExecutor`：执行 JS 以绕过前端限制。

### 1.3 Microsoft Edge / EdgeDriver

项目选择 Edge 而非 Chrome，主要因为：
- 目标用户群体通常使用 Windows 默认浏览器 Edge；
- 复用 Edge 用户数据目录即可直接继承教务系统登录态；
- `msedgedriver.exe` 与 Edge 浏览器版本需匹配，因此将驱动内嵌到 JAR 中分发。

### 1.4 Maven Shade Plugin（Fat JAR）

为了让用户“解压即用”，使用 Maven Shade Plugin 将所有依赖与源码打包成一个可执行 JAR：

```xml
<!-- pom.xml -->
<plugin>
    <groupId>org.apache.maven.plugins</groupId>
    <artifactId>maven-shade-plugin</artifactId>
    <version>3.6.1</version>
    <executions>
        <execution>
            <phase>package</phase>
            <goals><goal>shade</goal></goals>
            <configuration>
                <transformers>
                    <transformer implementation="org.apache.maven.plugins.shade.resource.ManifestResourceTransformer">
                        <mainClass>com.github.existed_name.courseevaluationautofiller.AutoEvaluationMain</mainClass>
                    </transformer>
                </transformers>
            </configuration>
        </execution>
    </executions>
</plugin>
```

构建命令：

```bash
mvn clean package
```

产物为 `target/Course-Evaluation-AutoFillerV1.0-1.0.jar`，可直接运行：

```bash
java -jar target/Course-Evaluation-AutoFillerV1.0-1.0.jar
```

---

## 2. 整体架构与执行流程

### 2.1 模块职责

```
AutoEvaluationMain (应用层/编排层)
    ├─ BrowserManager    浏览器生命周期管理
    ├─ NavigationService 页面间导航跳转
    ├─ DataExtractor     HTML 解析与数据提取
    ├─ FormFiller        表单填写与提交
    ├─ CourseEvaluation  数据模型（Java Record）
    └─ SystemConfig      集中配置常量
```

| 类 | 文件 | 职责 |
|---|---|---|
| `AutoEvaluationMain` | `AutoEvaluationMain.java` | 唯一入口，按四阶段编排主流程，含错误恢复 |
| `BrowserManager` | `core/BrowserManager.java` | 驱动解压、进程清理、浏览器启动、登录验证、资源释放 |
| `NavigationService` | `core/NavigationService.java` | 点击菜单、进入问卷、等待页面加载完成 |
| `DataExtractor` | `core/DataExtractor.java` | 解析评价列表，检测“全部完成”状态 |
| `FormFiller` | `core/FormFiller.java` | 填写单选题、评语、提交问卷 |
| `CourseEvaluation` | `model/CourseEvaluation.java` | 表格行数据模型 |
| `SystemConfig` | `config/SystemConfig.java` | 所有 URL、XPath、超时、开关、评语集中管理 |

### 2.2 四阶段主流程

```java
// AutoEvaluationMain.java:48-72
public static void main(String[] args) {
    try {
        setEncoding();
        printBanner();

        // 阶段1：环境初始化
        initializeEnvironment();

        // 阶段2：导航到评价页面
        navigateToEvaluationPage();

        // 阶段3：批量评价
        int[] results = batchEvaluate();

        // 阶段4：任务总结
        printSummary(results[0], results[1]);

    } catch (Exception e) {
        System.err.println("\n❌ 程序执行异常: " + e.getMessage());
        e.printStackTrace();
    } finally {
        cleanup();
    }
}
```

| 阶段 | 方法 | 关键动作 |
|---|---|---|
| 阶段1 | `initializeEnvironment()` | 清理 Edge 进程、解压驱动、启动浏览器、访问目标 URL、验证登录态 |
| 阶段2 | `navigateToEvaluationPage()` | 点击“教学质量评价”菜单并等待列表页加载 |
| 阶段3 | `batchEvaluate()` | 循环提取待评价课程，逐门填写并提交，直到列表为空或达到最大尝试次数 |
| 阶段4 | `printSummary(...)` | 输出成功/失败数量统计 |

### 2.3 数据流转

```
目标 URL
   │
   ▼
BrowserManager 启动 Edge 并复用登录态
   │
   ▼
NavigationService 点击“教学质量评价”菜单
   │
   ▼
DataExtractor 提取 CourseEvaluation 列表
   │
   ▼
对每门课程：
   ├─ AutoEvaluationMain 重新定位“网上评价”按钮
   ├─ NavigationService 进入问卷页
   ├─ FormFiller 选择“非常满意”+ 填写评语 + 提交
   └─ NavigationService 等待返回列表页
   │
   ▼
列表为空 → printSummary 输出结果
```

---

## 3. 浏览器环境管理

### 3.1 驱动内嵌与临时解压

为了做到“一个 JAR 包独立运行”，`msedgedriver.exe` 被内嵌到 `src/main/resources/` 中。程序启动时，`BrowserManager.loadEdgeDriverPath()` 将其拷贝到系统临时目录，再设置 `webdriver.edge.driver` 系统属性。

```java
// BrowserManager.java:82-94
private String loadEdgeDriverPath() throws IOException {
    // 1. 获取 JAR 内部的资源流
    InputStream inputStream = BrowserManager.class.getResourceAsStream("/msedgedriver.exe");

    // 2. 在系统临时目录下创建一个临时文件
    File tempDriver = File.createTempFile("msedgedriver", ".exe");
    tempDriver.deleteOnExit(); // 程序退出时自动删除

    // 3. 将资源流拷贝到临时文件
    Files.copy(inputStream, tempDriver.toPath(), StandardCopyOption.REPLACE_EXISTING);

    return tempDriver.getAbsolutePath();
}
```

流程说明：
1. 通过类加载器读取 `/msedgedriver.exe` 字节流；
2. 在 `%TEMP%` 创建临时 `.exe` 文件；
3. 使用 `Files.copy(..., REPLACE_EXISTING)` 覆盖写入；
4. 调用 `deleteOnExit()` 保证 JVM 退出时自动清理；
5. 设置系统属性 `webdriver.edge.driver`，让 Selenium 找到驱动。

### 3.2 Edge 启动配置

```java
// BrowserManager.java:99-126
private void configureBrowser() {
    EdgeOptions options = new EdgeOptions();

    // 反自动化检测
    options.addArguments("--disable-blink-features=AutomationControlled");
    options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
    options.addArguments("--disable-infobars");

    // 窗口设置
    options.addArguments("--start-maximized");
    options.addArguments("--remote-allow-origins=*");

    // 复用用户配置（Cookie、缓存、登录状态）
    options.addArguments("user-data-dir=" + loadUserDataDir());
    options.addArguments("profile-directory=" + EDGE_PROFILE);

    // 稳定性配置
    options.addArguments("--no-sandbox");
    options.addArguments("--disable-dev-shm-usage");

    this.driver = new EdgeDriver(options);

    // 设置等待策略
    driver.manage().timeouts().implicitlyWait(IMPLICIT_WAIT_TIMEOUT);
    this.wait = new WebDriverWait(driver, EXPLICIT_WAIT_TIMEOUT);
    ...
}
```

#### 3.2.1 反自动化检测

教务系统可能通过 `navigator.webdriver`、`--enable-automation` 启动参数、窗口特征等方式检测 Selenium。配置如下：

```java
options.addArguments("--disable-blink-features=AutomationControlled");
options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
options.addArguments("--disable-infobars");
options.addArguments("--start-maximized");
```

- `--disable-blink-features=AutomationControlled`：移除 `AutomationControlled` 特性标记；
- `excludeSwitches: enable-automation`：隐藏“Chrome 正受到自动测试软件的控制”信息栏；
- `--start-maximized`：模拟正常用户窗口大小。

#### 3.2.2 用户数据目录复用

```java
// BrowserManager.java:133-141
private String loadUserDataDir() {
    String username = System.getProperty("user.name");
    System.out.println("👲 当前系统用户名: " + username);

    // Windows路径，注意双反斜杠
    return String.format("C:\\Users\\%s\\AppData\\Local\\Microsoft\\Edge\\User Data", username);
}
```

- 通过 `user-data-dir` 参数指向 Edge 默认用户数据目录；
- 通过 `profile-directory=Default` 指定使用默认配置文件；
- Cookie、LocalStorage、登录 Session 都会被复用，从而跳过登录/验证码。

### 3.3 进程清理

如果已有 Edge 进程占用用户数据目录，Selenium 会启动失败。因此启动前强制结束相关进程：

```java
// BrowserManager.java:57-66
private void killEdgeProcesses() throws IOException {
    System.out.println("   [系统] 正在清理 Edge 进程...");
    try {
        Runtime.getRuntime().exec("taskkill /F /IM msedge.exe");
        Runtime.getRuntime().exec("taskkill /F /IM msedgedriver.exe");
        System.out.println("   [系统] 进程清理完成");
    } catch (IOException e) {
        System.err.println("   [警告] 进程清理失败: " + e.getMessage());
    }
}
```

- `/F`：强制结束；
- `/IM`：按镜像名（进程名）匹配；
- 结束后等待 2 秒，确保文件句柄释放。

---

## 4. 登录态与页面验证

### 4.1 登录态复用原理

传统 Selenium 脚本每次运行都需要重新输入账号密码甚至验证码。本项目通过复用 Edge 用户数据目录来保持登录态：

```java
// BrowserManager.java:112-114
options.addArguments("user-data-dir=" + loadUserDataDir());
options.addArguments("profile-directory=" + EDGE_PROFILE);
```

关键点：
1. 用户首次在普通 Edge 中手动登录教务系统；
2. 登录 Cookie 与 Session 保存在 `User Data\Default` 目录；
3. Selenium 启动时加载同一数据目录，直接继承登录态；
4. 需确保 Edge 没有开启“关闭时清理浏览数据”。

### 4.2 登录验证策略

进入首页后，通过多元素并行检测判断登录是否成功：

```java
// BrowserManager.java:160-177
public boolean verifyLoginStatus() {
    System.out.println("🔍 正在验证登录状态...");

    // 策略1：检查登录成功标识
    for (String xpath : LOGIN_SUCCESS_INDICATORS) {
        try {
            WebElement element = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.xpath(xpath))
            );
            if (element.isDisplayed()) {
                System.out.println("   [成功] 检测到登录标识: " + xpath);
                System.out.println("✅ 登录状态验证通过\n");
                return true;
            }
        } catch (Exception e) {
            continue;
        }
    }
    ...
}
```

`SystemConfig.LOGIN_SUCCESS_INDICATORS` 包含 5 种备用方案：

```java
// SystemConfig.java:50-56
public static final String[] LOGIN_SUCCESS_INDICATORS = {
    "//*[@id='navAccountLink']",
    "//a[contains(normalize-space(.), '评价')]",
    "//a[contains(normalize-space(.), '选课')]",
    "//a[contains(normalize-space(.), '成绩')]",
    "//a[contains(normalize-space(.), '注销')]"
};
```

任一元素可见即认为已登录。若全部失败，则进一步检测是否在登录页：

```java
// SystemConfig.java:59-63
public static final String[] LOGIN_PAGE_INDICATORS = {
    "//input[@id='username']",
    "//input[@type='password']",
    "//button[contains(text(),'登录')]"
};
```

### 4.3 页面跳转验证

页面跳转后，使用 **URL 特征 + DOM 元素** 双重验证：

```java
// NavigationService.java:87-98
private void waitForEvaluationPageLoad() {
    // 方式1：检查URL特征
    boolean urlMatched = tryWaitForUrl();

    // 方式2：检查页面特征元素
    if (!urlMatched) {
        System.out.println("⚠ URL未包含预期关键字，尝试检测DOM元素...");
        tryWaitForPageElements();
    }
}
```

URL 验证：

```java
// NavigationService.java:103-115
private boolean tryWaitForUrl() {
    try {
        wait.until(driver -> {
            String currentUrl = driver.getCurrentUrl().toLowerCase();
            return Arrays.stream(EVALUATION_URL_KEYWORDS)
                    .anyMatch(currentUrl::contains);
        });
        System.out.println("✓ 检测到URL变化");
        return true;
    } catch (TimeoutException e) {
        return false;
    }
}
```

DOM 验证：

```java
// NavigationService.java:120-133
private void tryWaitForPageElements() {
    for (String xpath : EVALUATION_PAGE_INDICATORS) {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath)));
            System.out.println("✓ 检测到页面特征元素");
            return;
        } catch (TimeoutException e) {
            continue;
        }
    }
    throw new TimeoutException("页面加载超时，未检测到预期元素");
}
```

---

## 5. 元素定位策略

### 5.1 多 XPath 备用方案

教务系统元素 ID 可能动态生成，文本也可能带多余空格。本项目为每个关键元素准备多个 XPath，按优先级逐个尝试，直到成功。

示例：教学质量评价菜单入口

```java
// SystemConfig.java:71-77
public static final String[] XPATH_EVALUATION_MENU = {
    "//*[@id='navItem_app_evaluateOnline']/a/div[2]/div",  // 精确ID路径
    "//*[@id='navItem_app_evaluateOnline']//a",            // ID通配
    "//a[contains(normalize-space(.), '教学质量评价')]",     // 文本匹配（处理空格）
    "//a[contains(text(), '教学质量评价')]",                // 文本匹配（标准）
    "//a[contains(@href, 'evaluateOnline')]"              // href特征
};
```

使用方式：

```java
// NavigationService.java:66-82
private WebElement findEvaluationMenu() {
    for (String xpath : XPATH_EVALUATION_MENU) {
        try {
            WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(xpath))
            );
            System.out.println("   [成功] 使用XPath: " + xpath);
            return element;
        } catch (TimeoutException e) {
            System.out.println("   [跳过] XPath无效: " + xpath);
        }
    }
    throw new TimeoutException("所有XPath方案均失败，未找到评价菜单");
}
```

### 5.2 normalize-space 与 contains 技巧

页面文本经常夹杂换行和空格：

```html
<a href="...">
    教学质量评价
</a>
```

直接使用 `contains(text(), '教学质量评价')` 可能失败，因为 `text()` 只匹配直接文本节点。使用 `normalize-space(.)` 可将元素内所有文本规范化：

```java
"//a[contains(normalize-space(.), '教学质量评价')]"
```

`normalize-space(.)` 的作用：
- 移除首尾空白；
- 将内部多个连续空白（空格、换行、制表符）合并为一个空格；
- 匹配元素下所有子节点的合并文本。

### 5.3 相对 XPath 与作用域搜索

定位到表格行后，在行内继续搜索按钮，避免使用绝对路径：

```java
// DataExtractor.java:198-219
private WebElement extractEvalButton(WebElement row) {
    try {
        // 先定位第6列（按钮列）
        WebElement buttonCell = row.findElement(By.xpath(SystemConfig.XPATH_CELL_BUTTON));

        // 在按钮列内尝试多种XPath
        for (String xpath : SystemConfig.XPATH_EVAL_BUTTON) {
            try {
                return buttonCell.findElement(By.xpath(xpath));
            } catch (NoSuchElementException e) {
                continue;
            }
        }
        ...
    } ...
}
```

注意：
- `row.findElement(By.xpath(xpath))` 中，若 `xpath` 以 `.//` 开头，表示从当前元素内部搜索；
- 若以 `//` 开头，会从整个文档搜索，容易误匹配。

---

## 6. 等待策略

### 6.1 隐式等待与显式等待的配合

源码中同时配置了隐式等待和显式等待：

```java
// BrowserManager.java:122-123
// 设置等待策略
driver.manage().timeouts().implicitlyWait(IMPLICIT_WAIT_TIMEOUT); // 5秒
this.wait = new WebDriverWait(driver, EXPLICIT_WAIT_TIMEOUT);       // 10秒
```

| 类型 | 配置 | 作用 |
|---|---|---|
| 隐式等待 | 5 秒 | 全局兜底：调用 `findElement`/`findElements` 时，元素未立即出现则轮询最多 5 秒 |
| 显式等待 | 10 秒 | 针对特定条件精确等待，如元素可点击、URL 包含关键字 |

注意事项：
- 隐式等待会延长显式等待的总耗时（因为 `WebDriverWait` 内部轮询时，每次 `findElement` 都可能被隐式等待阻塞）；
- 最佳实践是只使用显式等待；本项目保留隐式等待作为“全局兜底”，在简化代码的同时需注意总超时可能达到约 15 秒。

### 6.2 WebDriverWait + ExpectedConditions

显式等待是核心等待机制：

```java
// 等待元素可点击
WebElement element = wait.until(
    ExpectedConditions.elementToBeClickable(By.xpath(xpath))
);

// 等待元素存在
wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath)));
```

特点：
- 默认每 500ms 轮询一次；
- 条件满足立即返回；
- 超时后抛出 `TimeoutException`。

### 6.3 URL 与 DOM 双重等待

等待页面跳转时，优先检测 URL，失败再检测 DOM：

```java
// FormFiller.java:182-201
private void waitForReturnToList() {
    try {
        // 等待URL变化（从 evaluateResponse 返回到 evaluate）
        wait.until(driver -> {
            String currentUrl = driver.getCurrentUrl().toLowerCase();
            return currentUrl.contains("evaluate") &&
                   !currentUrl.contains("evaluateresponse");
        });

        // 等待列表表格出现
        wait.until(ExpectedConditions.presenceOfElementLocated(
            By.xpath(XPATH_EVALUATION_TABLE[0])
        ));
    } catch (Exception e) {
        System.err.println("   ⚠ 等待返回列表页超时，继续执行");
    }
}
```

---

## 7. 数据提取与模型

### 7.1 空列表/完成状态检测

所有课程评价完成后，页面会显示“太棒了，完成了目前所有的问卷”提示，表格消失。若直接查找表格会抛异常，因此先检测完成状态：

```java
// DataExtractor.java:42-65
public List<CourseEvaluation> extractPendingCourses() {
    ...
    // 先检查是否已完成所有评价
    if (isAllCompleted()) {
        System.out.println("✓ 检测到完成提示，所有课程已评价完成");
        return new ArrayList<>(); // 返回空列表
    }

    // 步骤1：定位评价表格
    WebElement table = locateEvaluationTable();
    ...

    // 如果表格存在但无数据行，也认为是完成状态
    if (rows.isEmpty()) {
        System.out.println("✓ 表格为空，所有课程已评价完成");
        return new ArrayList<>();
    }
    ...
}
```

完成提示检测使用多 XPath 备用：

```java
// SystemConfig.java:113-120
public static final String[] XPATH_ALL_COMPLETED_INDICATORS = {
    "//*[@id='Questionnaire']/div[@class='systemNotice']",
    "//*[@id='Questionnaire']//div[contains(@class, 'systemNotice')]",
    "//div[@class='systemNotice']//h3[contains(text(), '太棒了')]",
    "//div[contains(@class, 'systemNotice')]//p[contains(text(), '完成了目前所有的问卷')]",
    "//h3[contains(text(), '太棒了')]",
    "//*[@id='Questionnaire']//h3[contains(text(), '太棒了')]"
};
```

### 7.2 表格解析

表格结构为 6 列：序号 | 任课单位 | 课程-教师 | 学分 | 周次 | 按钮。

```java
// DataExtractor.java:150-181
private CourseEvaluation parseRow(WebElement row, int rowNumber) {
    // 提取序号（第1列）
    String index = extractCellText(row, SystemConfig.XPATH_CELL_INDEX, String.valueOf(rowNumber));

    // 提取任课单位（第2列）
    String department = extractCellText(row, SystemConfig.XPATH_CELL_DEPARTMENT, "未知单位");

    // 提取课程和教师（第3列，格式："课程 - 教师"）
    String courseTeacherText = extractCellText(row, SystemConfig.XPATH_CELL_COURSE_TEACHER, "");
    String[] parts = courseTeacherText.split(" - ");
    String courseName = parts.length > 0 ? parts[0].trim() : "未知课程";
    String teacherName = parts.length > 1 ? parts[1].trim() : "未知教师";

    // 提取学分（第4列）
    String credits = extractCellText(row, SystemConfig.XPATH_CELL_CREDITS, "0.00");

    // 提取周次（第5列）
    String weeks = extractCellText(row, SystemConfig.XPATH_CELL_WEEKS, "未知");

    // 提取评价按钮（第6列）
    WebElement evalButton = extractEvalButton(row);

    return new CourseEvaluation(index, department, courseName, teacherName, credits, weeks, evalButton);
}
```

### 7.3 CourseEvaluation Record

```java
// CourseEvaluation.java:23-31
public record CourseEvaluation(
    String index,
    String department,
    String courseName,
    String teacherName,
    String credits,
    String weeks,
    WebElement evalButton
) {
```

使用 `record` 的优势：
- 自动生成构造函数、`equals()`、`hashCode()`、`toString()`；
- 字段默认 `private final`，不可变；
- 适合作为表格行数据的不可变模型。

附加方法：

```java
// CourseEvaluation.java:37-47
public boolean needsEvaluation() {
    return evalButton != null && evalButton.isDisplayed();
}

public String getFullInfo() {
    return String.format("[%s] %s - %s（%s学分，第%s周）",
        index, courseName, teacherName, credits, weeks);
}
```

---

## 8. 问卷自动填写

### 8.1 批量选择“非常满意”

问卷题目位于 `class="quota ltr"` 的单元格内，每个单元格内选项通过 `data-opt` 属性区分：

```java
// SystemConfig.java:174-181
public static final String XPATH_ALL_OPTION_CELLS = "//td[@class='quota ltr']";
public static final String XPATH_OPTION_VERY_SATISFIED = ".//a[@data-opt='1']";
```

填写逻辑：

```java
// FormFiller.java:85-122
private void fillAllQuestions() {
    // 查找所有选项单元格
    List<WebElement> optionCells = driver.findElements(By.xpath(XPATH_ALL_OPTION_CELLS));
    System.out.printf("   发现 %d 道题目%n", optionCells.size());

    int successCount = 0;
    for (int i = 0; i < optionCells.size(); i++) {
        WebElement cell = optionCells.get(i);
        try {
            // 在单元格内查找 data-opt="1" 的选项
            WebElement option = cell.findElement(By.xpath(XPATH_OPTION_VERY_SATISFIED));

            // 点击选项
            clickElement(option);
            successCount++;

            // 短暂延迟，让页面响应
            Thread.sleep(SHORT_DELAY);
        } catch (Exception e) {
            System.err.printf("   ⚠ 第 %d 题填写失败: %s%n", i + 1, e.getMessage());
        }
    }
    ...
}
```

`data-opt="1"` 对应“非常满意”，依次点击即可完成所有单选题。

### 8.2 评语填写

```java
// FormFiller.java:127-145
private void fillComment() {
    WebElement commentBox = wait.until(
        ExpectedConditions.presenceOfElementLocated(By.xpath(XPATH_COMMENT_TEXTAREA))
    );

    commentBox.clear();
    commentBox.sendKeys(DEFAULT_COMMENT);

    System.out.println("   ✓ 评语已填写: \"" + DEFAULT_COMMENT + "\"");
}
```

默认评语在 `SystemConfig` 中配置：

```java
public static final String DEFAULT_COMMENT = "无";
```

### 8.3 提交按钮禁用处理

提交按钮初始可能带有 `disabled="disabled"`，需所有题目填写完成才启用。若启用逻辑不可靠，可通过 JavaScript 强制移除禁用属性：

```java
// FormFiller.java:150-177
private void submitQuestionnaire() {
    WebElement submitButton = wait.until(
        ExpectedConditions.presenceOfElementLocated(By.xpath(XPATH_SUBMIT_BUTTON))
    );

    // 检查按钮是否可用（可能有disabled属性）
    String disabled = submitButton.getAttribute("disabled");
    if (disabled != null && !disabled.isEmpty()) {
        System.out.println("   [提示] 按钮初始为禁用状态，尝试移除disabled属性...");
        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].removeAttribute('disabled');", submitButton
        );
    }

    // 点击提交按钮
    clickElement(submitButton);
}
```

### 8.4 JavaScript 备用点击

当元素被遮挡或普通点击失败时，使用 `JavascriptExecutor` 执行原生点击：

```java
// FormFiller.java:206-219
private void clickElement(WebElement element) {
    try {
        element.click();
    } catch (Exception e) {
        // 如果普通点击失败，尝试JavaScript点击
        try {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        } catch (Exception jsError) {
            throw new RuntimeException("元素点击失败", jsError);
        }
    }
}
```

---

## 9. 稳定性与错误恢复

### 9.1 Stale Element 重定位

DOM 刷新后，之前获取的 `WebElement` 引用会失效，抛出 `StaleElementReferenceException`。本项目每次循环都重新提取列表，并根据业务信息（课程名、教师名）重新定位按钮：

```java
// AutoEvaluationMain.java:143-180
while (totalAttempts < MAX_ATTEMPTS) {
    totalAttempts++;

    // 重新检查待评价列表
    List<CourseEvaluation> courses = dataExtractor.extractPendingCourses();
    ...

    // 重新获取按钮元素（避免 stale element）
    WebElement freshButton = refindEvalButton(course);
    ...
}
```

```java
// AutoEvaluationMain.java:213-241
private static WebElement refindEvalButton(CourseEvaluation course) {
    // 根据课程名称和教师名称定位所在行
    String rowXPath = String.format(
        "//tr[contains(., '%s') and contains(., '%s')]",
        course.courseName(),
        course.teacherName()
    );

    WebElement row = wait.until(
        ExpectedConditions.presenceOfElementLocated(By.xpath(rowXPath))
    );

    // 在行内查找评价按钮
    for (String buttonXPath : SystemConfig.XPATH_EVAL_BUTTON) {
        try {
            return row.findElement(By.xpath(buttonXPath));
        } catch (Exception e) {
            continue;
        }
    }
    return null;
}
```

核心思路：**基于业务信息重新定位，而不是持有跨页面刷新的 WebElement 引用。**

### 9.2 单课程失败恢复

某门课程评价失败后，不应中断整个流程：

```java
// AutoEvaluationMain.java:162-188
try {
    // 重新获取按钮元素（避免 stale element）
    WebElement freshButton = refindEvalButton(course);
    ...

    // 填写问卷
    evaluateSingleCourse(freshButton, course);
    successCount++;

} catch (Exception e) {
    failedCount++;
    System.err.printf("❌ 失败: %s%n", e.getMessage());
    System.err.println("   继续处理下一门课程...\n");

    // 尝试恢复
    recoverFromError();
}
```

恢复策略：

```java
// AutoEvaluationMain.java:246-258
private static void recoverFromError() {
    try {
        driver.navigate().back(); // 优先后退
        Thread.sleep(2000);
    } catch (Exception backError) {
        System.err.println("   ⚠ 无法返回列表页，尝试重新导航...");
        try {
            navigationService.navigateToEvaluationPage();
        } catch (Exception navError) {
            System.err.println("   ✗ 重新导航失败");
        }
    }
}
```

### 9.3 最大尝试次数

防止因异常导致死循环：

```java
// AutoEvaluationMain.java:141
final int MAX_ATTEMPTS = 100;

while (totalAttempts < MAX_ATTEMPTS) {
    totalAttempts++;
    // 主逻辑...
}
```

达到上限后强制退出并输出统计结果。

---

## 10. 配置管理

### 10.1 SystemConfig 集中配置

`SystemConfig` 是一个 `final` 工具类，所有配置集中管理：

```java
// SystemConfig.java:16-21
public final class SystemConfig {
    private SystemConfig() {
        throw new UnsupportedOperationException("Utility class");
    }
    ...
}
```

配置分类：
- 系统路径：`EDGE_PROFILE`；
- 业务 URL：`TARGET_URL`；
- 等待时间：`EXPLICIT_WAIT_TIMEOUT`、`IMPLICIT_WAIT_TIMEOUT`、`INITIAL_LOAD_DELAY`；
- 登录检测：`LOGIN_SUCCESS_INDICATORS`、`LOGIN_PAGE_INDICATORS`；
- 导航 XPath：`XPATH_EVALUATION_MENU`、`EVALUATION_PAGE_INDICATORS` 等；
- 列表提取：`XPATH_EVALUATION_TABLE`、`XPATH_ALL_COMPLETED_INDICATORS`、`XPATH_EVAL_BUTTON` 等；
- 问卷填写：`XPATH_QUESTIONNAIRE_TABLE`、`XPATH_ALL_OPTION_CELLS`、`XPATH_OPTION_VERY_SATISFIED`、`XPATH_COMMENT_TEXTAREA`、`XPATH_SUBMIT_BUTTON`；
- 行为开关：`AUTO_CLOSE_BROWSER`、`FORCE_KILL_EDGE_PROCESS`、`DEFAULT_COMMENT`、`SHORT_DELAY`。

### 10.2 可调整项说明

| 配置项 | 说明 | 修改建议 |
|---|---|---|
| `TARGET_URL` | 教务系统首页 URL | 适配其他学校时需修改 |
| `DEFAULT_COMMENT` | 默认评语 | 可改为自定义评语 |
| `AUTO_CLOSE_BROWSER` | 结束后是否关闭浏览器 | 调试时设为 `false` |
| `FORCE_KILL_EDGE_PROCESS` | 启动前是否强制结束 Edge | 若不想关闭已有 Edge 窗口可设为 `false` |
| `EXPLICIT_WAIT_TIMEOUT` | 显式等待超时 | 网络慢时适当增大 |
| 各 XPath 数组 | 元素定位备用方案 | 页面结构变化时维护 |

---

## 11. 打包与运行

### 11.1 Maven Shade 打包

`pom.xml` 中配置 `maven-shade-plugin`，在 `package` 阶段生成可执行 Fat JAR：

```xml
<plugin>
    <groupId>org.apache.maven.plugins</groupId>
    <artifactId>maven-shade-plugin</artifactId>
    <version>3.6.1</version>
    <executions>
        <execution>
            <phase>package</phase>
            <goals><goal>shade</goal></goals>
            <configuration>
                <transformers>
                    <transformer implementation="org.apache.maven.plugins.shade.resource.ManifestResourceTransformer">
                        <mainClass>com.github.existed_name.courseevaluationautofiller.AutoEvaluationMain</mainClass>
                    </transformer>
                </transformers>
            </configuration>
        </execution>
    </executions>
</plugin>
```

构建产物包含：
- 项目字节码；
- `selenium-java`、`selenium-edge-driver`、`slf4j-simple` 等所有依赖；
- `msedgedriver.exe` 资源文件。

### 11.2 运行 Fat JAR

```bash
java -jar target/Course-Evaluation-AutoFillerV1.0-1.0.jar
```

运行前需确保：
1. 已安装 Java 21；
2. 已在 Edge 中登录教务系统；
3. Edge 未开启“关闭时清理浏览数据”。

### 11.3 Windows 控制台 UTF-8 处理

Windows 默认控制台编码为 GBK，直接输出中文会乱码。`AutoEvaluationMain.setEncoding()` 做了双重处理：

```java
// AutoEvaluationMain.java:77-90
private static void setEncoding(){
    if (System.getProperty("os.name").toLowerCase().contains("windows")) {
        try {
            // 1、强制将当前控制台输出代码页改为 65001 (UTF-8)
            new ProcessBuilder("cmd", "/c" , "chcp 65001"
            ).inheritIO().start().waitFor();

            // 2. 关键：强制重置 Java 的标准输出/错误流为 UTF-8
            System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
            System.setErr(new PrintStream(System.err, true, StandardCharsets.UTF_8));
        } catch (Exception ignored) {}
    }
}
```

- `chcp 65001`：修改 Windows 控制台代码页为 UTF-8；
- `PrintStream(..., StandardCharsets.UTF_8)`：重置 `System.out` / `System.err`，确保后续中文输出使用 UTF-8。

---

## 12. 调试与最佳实践

### 12.1 调试技巧

**保持浏览器开启**

```java
// SystemConfig.java:196
public static boolean AUTO_CLOSE_BROWSER = false; // 调试时设为 false
```

**打印页面信息**

```java
// NavigationService.java:195-200
private void printCurrentPageInfo() {
    System.out.println("┌─────────────────────────────────");
    System.out.println("│ 标题: " + driver.getTitle());
    System.out.println("│ URL:  " + driver.getCurrentUrl());
    System.out.println("└─────────────────────────────────");
}
```

**在浏览器 Console 中验证 XPath**

```javascript
$x("//a[contains(normalize-space(.), '教学质量评价')]")
```

### 12.2 XPath 编写原则

✅ **推荐**：
- 优先使用稳定的 ID 或 `class`；
- 使用 `normalize-space(.)` 处理文本空格；
- 提供多个备用 XPath；
- 使用相对路径（`.//`）限定搜索范围。

❌ **避免**：
- 使用绝对路径（如 `/html/body/div[1]/...`）；
- 依赖动态生成的 ID；
- 过度嵌套的层级定位。

### 12.3 异常处理原则

✅ **具体异常 + 友好提示 + 备用方案**

```java
try {
    element.click();
} catch (StaleElementReferenceException e) {
    element = refindElement(); // 重新定位
} catch (ElementNotInteractableException e) {
    jsClick(element);          // JavaScript 备用方案
}
```

❌ **避免捕获所有异常并沉默失败**

```java
try {
    element.click();
} catch (Exception e) {
    // 什么都不做
}
```

---

## 13. 常见坑点

### 13.1 用户数据目录路径错误

```java
// ❌ 错误：单反斜杠（Java 转义问题）
"C:\Users\...\Edge\User Data"

// ✅ 正确：双反斜杠
"C:\\Users\\...\\Edge\\User Data"
```

### 13.2 隐式等待与显式等待叠加

本项目源码同时设置了两种等待，总有效超时可能接近两者之和：

```java
// BrowserManager.java:122-123
driver.manage().timeouts().implicitlyWait(IMPLICIT_WAIT_TIMEOUT); // 5秒
this.wait = new WebDriverWait(driver, EXPLICIT_WAIT_TIMEOUT);     // 10秒
```

- 隐式等待作为全局兜底；
- 显式等待用于关键条件；
- 若追求精确控制，可移除隐式等待，全部改用显式等待。

### 13.3 忘记关闭 Edge 导致用户数据目录被占用

运行前若 Edge 已打开，`user-data-dir` 可能被锁定，导致 Selenium 启动失败。本项目通过 `FORCE_KILL_EDGE_PROCESS` 在启动前清理进程。

### 13.4 元素在 iframe 内

若未来页面将问卷放入 iframe，需要先切换：

```java
driver.switchTo().frame("iframeName");
driver.findElement(By.id("element"));
driver.switchTo().defaultContent(); // 切回主文档
```

当前教务系统未使用 iframe，此坑点作为扩展提示。

---

## 14. 总结

本项目通过以下技术方案实现了稳定、高效的自动化评教：

1. **零配置分发**：`msedgedriver.exe` 内嵌到 JAR，运行时自动解压到临时目录；
2. **登录保持**：复用 Edge 用户数据目录，避免每次重新登录；
3. **浏览器适配**：Edge 反检测配置 + 进程清理 + Windows UTF-8 控制台处理；
4. **元素定位**：多 XPath 备用 + `normalize-space` + 文本/属性组合定位，适应动态页面；
5. **等待策略**：隐式等待兜底 + 显式等待精确控制，配合 URL/DOM 双重验证；
6. **数据模型**：Java 21 `record` 简化不可变课程信息模型；
7. **稳定性**：Stale Element 重定位、空列表检测、单课程失败恢复、最大尝试次数；
8. **表单填写**：批量点击 `data-opt="1"` + JS 移除 `disabled` + JS 备用点击。

核心思想：**防御式编程 + 多重保险 + 友好降级**。
