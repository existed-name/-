package com.github.existed_name.courseevaluationautofiller.config;

import java.time.Duration;

/**
 * 系统配置常量
 * 集中管理所有配置项和XPath表达式
 * v1.0 - 增加完成提示检测配置
 *
 * @author <a href="https://github.com/existed-name"> existed-name </a>
 * @author <a href="https://claude.ai/new"> Claude4.5 </a>
 * @author <a href="https://gemini.google.com/app"> Gemini3 </a>
 * @author <a href="https://www.kimi.com/"> KimiK2.5 </a>
 * @CreateTime 2026/2/2
 */
public final class SystemConfig {

    private SystemConfig() {
        throw new UnsupportedOperationException("工具类禁止实例化");
    }

    // ==================== 系统路径配置 ====================

    /** Edge 配置文件名 */
    public static final String EDGE_PROFILE = "Default";

    /** Edge 浏览器进程名（用于进程清理） */
    public static final String EDGE_PROCESS_NAME = "msedge.exe";

    /** Edge 驱动进程名（用于进程清理） */
    public static final String EDGE_DRIVER_PROCESS_NAME = "msedgedriver.exe";

    /**
     * Edge 133+ 兼容性参数。
     * 新版 Edge 在检测到 AppCompat 问题时可能自动重启自身，导致 WebDriver 会话失效。
     * 加入该参数可跳过兼容性层重启动，确保自动化稳定连接。
     */
    public static final String EDGE_SKIP_COMPAT_LAYER_RELAUNCH_ARG = "--edge-skip-compat-layer-relaunch";

    /** Selenium Manager 缓存路径环境变量名 */
    public static final String SELENIUM_MANAGER_CACHE_ENV_VAR = "SE_CACHE_PATH";

    // ==================== 中文用户名 ASCII 路径方案（隐藏探索功能）====================

    /**
     * 当用户名包含非 ASCII 字符时，是否将 user-data-dir 重定向到纯 ASCII 持久目录。
     *
     * <p>默认开启。当前 Edge 150 + Selenium Manager 模式下，非 ASCII 的 Edge 用户数据目录
     * 会导致 WebDriver 启动失败（session not created: Chrome instance exited）。
     * 开启后程序会自动切换到纯 ASCII 持久目录，避免该问题。
     *
     * <p>若用户名纯 ASCII，或你确信当前 Edge/driver 版本已修复该兼容性，
     * 可将其设为 {@code false} 以使用原始 Edge 配置目录（可能复用已有登录态）。
     */
    public static final boolean ENABLE_ASCII_PROFILE_REDIRECT = true;

    /**
     * 纯 ASCII 持久配置目录的默认路径。
     * 当用户名含非 ASCII 字符时，程序会在此目录下创建独立的 Edge profile，
     * 而不是试图从用户正常 Edge 目录复制（复制方案因 Cookies 文件被锁而不可行）。
     *
     * <p>为何选此路径：
     * <ul>
     *   <li>{@code C:\Users\Public\} 所有用户可写，不需要管理员权限；</li>
     *   <li>纯 ASCII，避免 DevTools 协议路径编码问题；</li>
     *   <li>目录名带有项目标识，用户不会误删。</li>
     * </ul>
     *
     * <p>首次使用：Edge 将以全新状态启动，用户需手动登录一次教务系统。
     * 后续使用：登录态持久保留，直接进入已登录状态。
     *
     * <p>如需更改（如放到 D 盘），修改此常量即可。
     */
    public static final String PERSISTENT_ASCII_PROFILE_DIR =
            "C:\\Users\\Public\\Course-Evaluation-AutoFiller-Edge-Profile";

    // ==================== 业务 URL 配置 ====================

    /**
     * 教务系统目标地址
     * 👈【修改】改成你的教务系统首页URL
     */
    public static final String TARGET_URL =
            "https://matrix.dean.swust.edu.cn/acadmicManager/index.cfm?event=studentPortal:DEFAULT_EVENT";

    // ==================== 等待时间配置 ====================

    /** 显式等待超时（秒） */
    public static final Duration EXPLICIT_WAIT_TIMEOUT = Duration.ofSeconds(10);

    /** 隐式等待全局超时（秒） */
    public static final Duration IMPLICIT_WAIT_TIMEOUT = Duration.ofSeconds(5);

    /** 页面初始加载等待（毫秒）- 仅用于浏览器启动后 */
    public static final long INITIAL_LOAD_DELAY = 3000;

    // ==================== 登录轮询配置 ====================

    /** 登录状态轮询间隔（秒） */
    public static final long LOGIN_POLL_INTERVAL_SECONDS = 5;

    /**
     * 首次运行登录轮询最大次数（60次 × 5秒 = 5分钟）。
     * 首次运行时 Edge 使用全新 profile，需等待用户手动完成登录。
     */
    public static final int LOGIN_POLL_MAX_FIRST_RUN_ATTEMPTS = 60;

    /**
     * 非首次运行登录快速检查最大次数（10次 × 5秒 = 50秒）。
     * 与旧版 verifyLoginStatus 的超时语义保持一致。
     */
    public static final int LOGIN_POLL_MAX_FAST_ATTEMPTS = 10;

    // ==================== 登录状态检测配置 ====================

    /** 登录成功标识元素列表（任一匹配即认为成功） */
    public static final String[] LOGIN_SUCCESS_INDICATORS = {
            "//*[@id='navAccountLink']",
            "//a[contains(normalize-space(.), '评价')]",
            "//a[contains(normalize-space(.), '选课')]",
            "//a[contains(normalize-space(.), '成绩')]",
            "//a[contains(normalize-space(.), '注销')]"
    };

    /** 登录页特征元素 */
    public static final String[] LOGIN_PAGE_INDICATORS = {
            "//input[@id='username']",
            "//input[@type='password']",
            "//button[contains(text(),'登录')]"
    };

    // ==================== 导航相关 XPath ====================

    /**
     * 教学质量评价菜单入口（多备用方案）
     * 优先级从高到低
     */
    public static final String[] XPATH_EVALUATION_MENU = {
            "//*[@id='navItem_app_evaluateOnline']/a/div[2]/div",  // 精确ID路径
            "//*[@id='navItem_app_evaluateOnline']//a",            // ID通配
            "//a[contains(normalize-space(.), '教学质量评价')]",     // 文本匹配（处理空格）
            "//a[contains(text(), '教学质量评价')]",                // 文本匹配（标准）
            "//a[contains(@href, 'evaluateOnline')]"              // href特征
    };

    /**
     * 评价页面特征（用于验证导航成功）
     */
    public static final String[] EVALUATION_PAGE_INDICATORS = {
            "//*[@id='headArea']//h2[contains(text(), '教学质量评价')]",
            "//*[@id='Questionnaire']",
            "//h2[contains(normalize-space(.), '教学质量评价')]"
    };

    /**
     * 评价页面URL特征
     */
    public static final String[] EVALUATION_URL_KEYWORDS = {
            "evaluate",
            "evaluation",
            "quality"
    };

    // ==================== 列表提取相关 XPath ====================

    /**
     * 评价列表表格（多层定位）
     */
    public static final String[] XPATH_EVALUATION_TABLE = {
            "//*[@id='Questionnaire']/table",                      // 最精确
            "//*[@id='Questionnaire']//table",                     // ID通配
            "//*[@id='contentArea']//table",                       // 外层容器
            "//table[.//th[contains(text(), '课程')]]"             // 表头特征
    };

    /**
     * 所有评价完成的提示元素。
     * 每个 XPath 同时要求三个条件：#Questionnaire 作用域 + systemNotice 容器 + 专属文本。
     * 仅在表格定位失败后才作为兜底检测执行（不在表格定位前做前置门禁，
     * 避免课程列表页中隐藏的模板元素被 {@code isDisplayed()} 误判为可见）。
     * <p>使用 {@code contains(., ...)} 而非 {@code contains(text(), ...)}，
     * 能正确处理 {@code <span>} 等标签打断文本节点的情况。
     */
    public static final String[] XPATH_ALL_COMPLETED_INDICATORS = {
            "//*[@id='Questionnaire']//div[contains(@class, 'systemNotice')]//h3[contains(., '太棒了')]",
            "//*[@id='Questionnaire']//div[contains(@class, 'systemNotice')]//p[contains(., '完成了目前所有的问卷')]"
    };

    // ==================== 页面异常状态检测 ====================

    /**
     * 页面异常消息模式：XPath + 用户友好提示。
     * 用于在表格定位失败后检测已知的异常页面状态（非评教时间、系统维护等）。
     * XPath 使用 {@code contains(., ...)} 而非 {@code contains(text(), ...)}，
     * 前者检查元素所有后代文本节点的拼接值，能正确处理 {@code <span>} 等标签打断文本的情况。
     * <p>后续遇到新状态，在此数组追加一行即可。
     */
    public record PageErrorPattern(String xpath, String friendlyMessage) {}

    /**
     * 已知的页面异常状态（通过 XPath findElements 即时检测，不等待）。
     * XPath 限定在页面主要容器内，避免在全局范围误匹配隐藏模板或脚本中的文本。
     */
    public static final PageErrorPattern[] PAGE_ERROR_PATTERNS = {
            new PageErrorPattern(
                    "//*[@id='contentArea' or @id='Questionnaire']//*[contains(., '当前不是评教时间')]",
                    "当前不在评教时间内，请等待评教开放后再运行"
            ),
    };

    /**
     * 表格行（排除表头）
     */
    public static final String XPATH_TABLE_ROWS = ".//tbody/tr | .//tr[position() > 1]";

    /**
     * 行内单元格XPath（根据你的6列结构）
     */
    public static final String XPATH_CELL_INDEX = "./td[1]";         // 序号
    public static final String XPATH_CELL_DEPARTMENT = "./td[2]";    // 任课单位
    public static final String XPATH_CELL_COURSE_TEACHER = "./td[3]"; // 课程 - 教师
    public static final String XPATH_CELL_CREDITS = "./td[4]";       // 学分
    public static final String XPATH_CELL_WEEKS = "./td[5]";         // 周次
    public static final String XPATH_CELL_BUTTON = "./td[6]";        // 按钮列

    /**
     * "网上评价"按钮（超链接）
     */
    public static final String[] XPATH_EVAL_BUTTON = {
            ".//a[@class='stat info' and @title='网上评价']",      // 精确匹配
            ".//a[contains(@title, '网上评价')]",                  // title匹配
            ".//a[contains(@href, 'evaluateResponse')]",          // href特征
            ".//a[contains(text(), '网上评价')]"                   // 文本匹配
    };

    // ==================== 问卷填写相关 XPath ====================

    /**
     * 问卷页面特征（验证跳转成功）
     */
    public static final String[] QUESTIONNAIRE_PAGE_INDICATORS = {
            "//*[@id='labDetail' and contains(text(), '教学质量评价问卷')]",
            "//*[@id='sheetTable']",
            "//span[@class='active' and @id='labDetail']"
    };

    /**
     * 问卷页面URL特征
     */
    public static final String[] QUESTIONNAIRE_URL_KEYWORDS = {
            "evaluateResponse",
            "evaluate"
    };

    /**
     * 问卷表格
     */
    public static final String XPATH_QUESTIONNAIRE_TABLE = "//*[@id='sheetTable']";

    /**
     * 所有选项单元格（包含 class="quota ltr"）
     */
    public static final String XPATH_ALL_OPTION_CELLS =
            "//td[@class='quota ltr']";

    /**
     * 单元格内的"非常满意"选项（data-opt="1"）
     */
    public static final String XPATH_OPTION_VERY_SATISFIED =
            ".//a[@data-opt='1']";

    /**
     * 评语文本框
     */
    public static final String XPATH_COMMENT_TEXTAREA = "//*[@id='CourseComment']";

    /**
     * 提交按钮
     */
    public static final String XPATH_SUBMIT_BUTTON = "//*[@id='postTrigger']";

    // ==================== 行为控制开关 ====================

    /** 是否自动关闭浏览器（调试时建议设为false） */
    public static final boolean AUTO_CLOSE_BROWSER = false;

    /** 评语内容 */
    public static final String DEFAULT_COMMENT = "无";

    /** 每次操作后的短暂等待（毫秒）- 让页面有时间响应 */
    public static final long SHORT_DELAY = 500;
}
