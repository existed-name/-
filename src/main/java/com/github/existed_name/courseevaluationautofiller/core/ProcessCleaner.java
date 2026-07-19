package com.github.existed_name.courseevaluationautofiller.core;

import com.github.existed_name.courseevaluationautofiller.config.SystemConfig;

import java.util.Arrays;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import java.util.stream.Stream;

/**
 * 进程清理工具类
 * <p>
 * 封装 Windows taskkill 命令，统一处理浏览器及浏览器驱动进程的结束逻辑。
 * 职责单一：只负责进程清理，不涉及浏览器启动或配置。
 *
 * <p>Phase 1 深度修复后新增能力：
 * <ul>
 *   <li>保留通用按进程名结束；</li>
 *   <li>新增按 PID、命令行标记、父 PID 定向结束，避免全局限杀无关 Edge/WebDriver 进程。</li>
 * </ul>
 *
 * @author existed-name
 * @CreateTime 2026/7/12
 */
public final class ProcessCleaner {

    /**
     * taskkill 命令返回码：成功结束目标进程
     */
    private static final int EXIT_CODE_SUCCESS = 0;

    /**
     * taskkill 命令返回码：未找到指定进程（可视为无需清理，同样接受）。
     * Windows 10/11 实际返回码因版本而异（0、1、128 均可能出现）。
     */
    private static final int EXIT_CODE_NOT_FOUND = 128;

    /**
     * taskkill 命令返回码：部分 Windows 版本对"未找到进程"返回 1。
     */
    private static final int EXIT_CODE_NOT_FOUND_ALT = 1;

    /**
     * 等待 taskkill 执行完成的超时时间（秒）
     */
    private static final long KILL_TIMEOUT_SECONDS = 5;

    private ProcessCleaner() {
        throw new UnsupportedOperationException("工具类禁止实例化");
    }

    /**
     * 结束单个 Windows 进程
     *
     * @param processName 进程名，例如 msedge.exe、msedgedriver.exe
     * @return true 表示成功或进程不存在；false 表示结束失败
     */
    public static boolean killProcess(String processName) {
        if (processName == null || processName.isBlank()) {
            System.err.println("   [警告] 进程名为空，跳过清理");
            return false;
        }

        System.out.println("   [系统] 正在结束进程: " + processName);
        boolean result = runTaskkill("/F", "/IM", processName);
        if (result) {
            System.out.println("   [系统] 进程处理完成: " + processName);
        }
        return result;
    }

    /**
     * 按 PID 结束单个进程。
     *
     * @param pid 进程 ID
     * @return true 表示成功或进程不存在
     */
    public static boolean killProcessByPid(long pid) {
        long currentPid = ProcessHandle.current().pid();
        if (pid == currentPid) {
            System.err.println("   [警告] 拒绝结束当前 JVM 自身进程，PID=" + pid);
            return false;
        }

        System.out.println("   [系统] 正在结束进程 PID: " + pid);
        return runTaskkill("/F", "/PID", String.valueOf(pid));
    }

    /**
     * 判断给定进程是否匹配指定镜像名（不区分大小写）。
     * <p>优先比较 {@link ProcessHandle.Info#command()} 的文件名；若不可用，则取命令行首段。
     *
     * @param process     待判断进程
     * @param imageName   镜像名，例如 msedge.exe
     * @return true 表示匹配
     */
    public static boolean matchesImage(ProcessHandle process, String imageName) {
        if (process == null || imageName == null || imageName.isBlank()) {
            return false;
        }
        Optional<String> command = process.info().command();
        if (command.isPresent()) {
            String cmd = command.get();
            int lastSep = Math.max(cmd.lastIndexOf('\\'), cmd.lastIndexOf('/'));
            String fileName = (lastSep >= 0) ? cmd.substring(lastSep + 1) : cmd;
            if (fileName.equalsIgnoreCase(imageName)) {
                return true;
            }
        }

        // command() 不可用时回退到命令行首段
        Optional<String> commandLine = process.info().commandLine();
        if (commandLine.isPresent()) {
            String firstToken = commandLine.get().trim().split("\\s+", 2)[0];
            int lastSep = Math.max(firstToken.lastIndexOf('\\'), firstToken.lastIndexOf('/'));
            String fileName = (lastSep >= 0) ? firstToken.substring(lastSep + 1) : firstToken;
            return fileName.equalsIgnoreCase(imageName);
        }

        return false;
    }

    /**
     * 结束命令行包含任一指定标记的进程。
     *
     * @param imageName 进程镜像名，例如 msedge.exe
     * @param markers   命令行中需包含的标记，例如 user-data-dir 路径
     * @return 成功结束的进程数量
     */
    public static int killProcessesByCommandLine(String imageName, String... markers) {
        if (markers == null || markers.length == 0) {
            return 0;
        }

        int[] killed = {0};
        long currentPid = ProcessHandle.current().pid();
        try (Stream<ProcessHandle> processes = ProcessHandle.allProcesses()) {
            processes.forEach(process -> {
                if (process.pid() == currentPid) {
                    return;
                }
                if (!matchesImage(process, imageName)) {
                    return;
                }
                String commandLine = process.info().commandLine().orElse("");
                for (String marker : markers) {
                    if (marker != null && !marker.isBlank() && commandLine.contains(marker)) {
                        if (killProcessByPid(process.pid())) {
                            killed[0]++;
                        }
                        break;
                    }
                }
            });
        }
        return killed[0];
    }

    /**
     * 结束指定父进程下的所有指定镜像进程。
     *
     * @param imageName 进程镜像名，例如 msedgedriver.exe
     * @param parentPid 父进程 PID
     * @return 成功结束的进程数量
     */
    public static int killChildProcesses(String imageName, long parentPid) {
        int[] killed = {0};
        long currentPid = ProcessHandle.current().pid();
        try (Stream<ProcessHandle> processes = ProcessHandle.allProcesses()) {
            processes.forEach(process -> {
                if (process.pid() == currentPid) {
                    return;
                }
                if (!matchesImage(process, imageName)) {
                    return;
                }
                boolean isChild = process.parent().map(p -> p.pid() == parentPid).orElse(false);
                if (isChild) {
                    if (killProcessByPid(process.pid())) {
                        killed[0]++;
                    }
                }
            });
        }
        return killed[0];
    }

    /**
     * 结束命令行包含指定 user-data-dir 的所有 msedge.exe 进程。
     *
     * @param userDataDir Edge 的 user-data-dir 路径
     * @return 成功结束的进程数量
     */
    public static int killScopedEdgeProcesses(String userDataDir) {
        if (userDataDir == null || userDataDir.isBlank()) {
            return 0;
        }
        System.out.println("   [系统] 正在结束使用 user-data-dir 的 msedge.exe: " + userDataDir);
        return killProcessesByCommandLine( SystemConfig.EDGE_PROCESS_NAME, userDataDir);
    }

    /**
     * 判断 taskkill 退出码是否表示任务已完成（成功结束或进程不存在）。
     */
    private static boolean isAcceptableExitCode(int exitCode) {
        return exitCode == EXIT_CODE_SUCCESS
                || exitCode == EXIT_CODE_NOT_FOUND
                || exitCode == EXIT_CODE_NOT_FOUND_ALT;
    }

    /**
     * 执行 taskkill 并等待完成。
     *
     * <p>不使用 {@code inheritIO()}，而是手动捕获子进程输出并以 GBK 解码后
     * 通过 Java 的 UTF-8 System.out 打印，避免控制台乱码。
     *
     * @param args taskkill 参数
     * @return true 表示成功或进程不存在
     */
    private static boolean runTaskkill(String... args) {
        try {
            String[] command = Stream.concat(Stream.of("taskkill"), Arrays.stream(args))
                    .toArray(String[]::new);
            Process process = new ProcessBuilder(command)
                    .redirectErrorStream(true)
                    .start();

            boolean finished = process.waitFor(KILL_TIMEOUT_SECONDS, TimeUnit.SECONDS);
            if (!finished) {
                process.destroyForcibly();
                System.err.println("   [警告] taskkill 执行超时");
                return false;
            }

            // 读取子进程输出，以 GBK 解码后通过 UTF-8 控制台打印，避免乱码
            try (var reader = new java.io.BufferedReader(
                    new java.io.InputStreamReader(process.getInputStream(), "GBK"))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    if (!line.isBlank()) {
                        System.out.println("   [系统] " + line.trim());
                    }
                }
            }

            int exitCode = process.exitValue();
            return isAcceptableExitCode(exitCode);

        } catch (Exception e) {
            System.err.println("   [警告] taskkill 执行失败: " + e.getMessage());
            return false;
        }
    }
}
