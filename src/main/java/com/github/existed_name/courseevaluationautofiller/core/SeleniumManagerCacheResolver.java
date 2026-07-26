package com.github.existed_name.courseevaluationautofiller.core;

import com.github.existed_name.courseevaluationautofiller.core.util.PathUtils;

import java.nio.file.Path;

import static com.github.existed_name.courseevaluationautofiller.config.SystemConfig.SELENIUM_MANAGER_CACHE_ENV_VAR;

/**
 * Selenium Manager 缓存路径检查器。
 *
 * <p>Selenium Manager 默认会把驱动下载到用户主目录下的缓存目录中。
 * 当 Windows 用户名包含非 ASCII 字符时，默认缓存路径也会包含非 ASCII 字符，
 * 可能触发与中文路径相关的驱动启动或解压异常。本类在启动前检查环境变量
 * {@code SE_CACHE_PATH} 是否已设置为纯 ASCII 路径，并在未设置时给出警告与建议。
 *
 * <p>注意：Java 运行时无法可靠地修改当前进程的环境变量供 Selenium Manager 读取，
 * 因此只能提醒用户手动设置。
 *
 * @author existed-name
 */
public final class SeleniumManagerCacheResolver {

    /**
     * 建议的 ASCII 缓存目录，位于所有用户均可写的 ProgramData 下，以避免中文用户名与权限问题。
     */
    private static final String SUGGESTED_CACHE_DIR = "C:\\ProgramData\\SeleniumCache";

    private SeleniumManagerCacheResolver() {
        throw new UnsupportedOperationException("工具类禁止实例化");
    }

    /**
     * 检查 Selenium Manager 缓存路径配置，必要时输出警告。
     */
    public static void checkAndWarn() {
        String configuredCache = System.getenv(SELENIUM_MANAGER_CACHE_ENV_VAR);

        if (configuredCache == null || configuredCache.isBlank()) {
            // 未设置环境变量，默认缓存路径大概率在用户主目录下
            String userHome = System.getProperty("user.home", "");
            if (!PathUtils.isAsciiPath(userHome)) {
                System.out.println("   [警告] 当前用户主目录包含非 ASCII 字符，Selenium Manager 默认缓存路径可能异常。");
                System.out.println("   [建议] 请手动设置环境变量：" + SELENIUM_MANAGER_CACHE_ENV_VAR + "=" + SUGGESTED_CACHE_DIR);
                System.out.println("   [说明] 设置后重新运行程序，可避免驱动下载/解压阶段因中文路径导致的启动失败。");
            }
            return;
        }

        Path cachePath = Path.of(configuredCache);
        if (!PathUtils.isAsciiPath(configuredCache)) {
            System.out.println("   [警告] 环境变量 " + SELENIUM_MANAGER_CACHE_ENV_VAR + " 包含非 ASCII 字符：" + cachePath);
            System.out.println("   [建议] 请将其改为纯 ASCII 路径，例如：" + SUGGESTED_CACHE_DIR);
        } else {
            System.out.println("   [配置] Selenium Manager 缓存路径：" + cachePath);
        }
    }
}
