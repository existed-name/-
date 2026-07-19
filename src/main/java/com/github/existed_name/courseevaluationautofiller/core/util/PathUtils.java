package com.github.existed_name.courseevaluationautofiller.core.util;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * 路径相关工具类。
 *
 * <p>职责边界：
 * <ul>
 *   <li>提供与文件路径、字符集相关的通用判断；</li>
 *   <li>不依赖 Selenium，可被任何核心类复用。</li>
 * </ul>
 *
 * @author existed-name
 */
public final class PathUtils {

    private PathUtils() {
        throw new UnsupportedOperationException("工具类禁止实例化");
    }

    /**
     * 判断字符串是否全部为 US-ASCII 字符。
     *
     * @param path 待检查字符串，允许为 null
     * @return true 表示非 null 且全部为 ASCII 字符
     */
    public static boolean isAsciiPath(String path) {
        if (path == null || path.isEmpty()) {
            return false;
        }
        return StandardCharsets.US_ASCII.newEncoder().canEncode(path);
    }

    /**
     * 确保目录存在且可写，并且路径为纯 ASCII。
     *
     * <p>若目录不存在则尝试创建，然后在该目录下创建并删除一个临时文件以验证写入权限。
     *
     * @param dir 待检查目录
     * @return true 表示目录存在、可写且路径为 ASCII
     */
    public static boolean ensureWritableAsciiDirectory(Path dir) {
        if (dir == null || !isAsciiPath(dir.toString())) {
            return false;
        }
        return ensureWritableDirectory(dir);
    }

    /**
     * 确保目录存在且可写。
     *
     * <p>若目录不存在则尝试创建，然后在该目录下创建并删除一个临时文件以验证写入权限。
     *
     * @param dir 待检查目录
     * @return true 表示目录存在且可写
     */
    private static boolean ensureWritableDirectory(Path dir) {
        if (dir == null) {
            return false;
        }
        try {
            Files.createDirectories(dir);
        } catch (IOException | SecurityException e) {
            return false;
        }

        // 通过创建并删除临时文件验证真实写入权限
        Path testFile = dir.resolve(".write_test_" + System.nanoTime());
        try {
            Files.createFile(testFile);
            Files.deleteIfExists(testFile);
            return true;
        } catch (IOException | SecurityException e) {
            // 清理可能残留的文件
            try {
                Files.deleteIfExists(testFile);
            } catch (IOException ignored) {
            }
            return false;
        }
    }
}
