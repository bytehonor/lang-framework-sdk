package com.bytehonor.sdk.framework.lang.thread;

import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.concurrent.CustomizableThreadFactory;

/**
 * 使用 Spring {@link org.springframework.scheduling.concurrent.CustomizableThreadFactory}
 * 创建线程池的工厂方法。
 * <p>
 * 默认创建 daemon 线程，避免后台线程池阻塞应用或测试 JVM 退出；确有需要时可通过
 * {@code daemon=false} 重载显式关闭。
 * </p>
 * <p>
 * 线程名称参数统一归一化为以 {@code -} 结尾的前缀（未带后缀时自动补齐），便于调用方
 * 复用同一个常量同时作为线程名前缀与 {@link #shutdown(ExecutorService, long, String)} 的
 * 线程池名称。
 * </p>
 *
 * @author lijianqiang
 *
 */
public final class ThreadPoolBuilder {

    private static final Logger LOG = LoggerFactory.getLogger(ThreadPoolBuilder.class);

    /**
     * 线程池优雅关闭默认等待时间，单位：秒。
     */
    public static final long DEFAULT_SHUTDOWN_TIMEOUT_SECONDS = 10L;

    private ThreadPoolBuilder() {
    }

    private static CustomizableThreadFactory threadFactory(String name, boolean daemon) {
        CustomizableThreadFactory factory = new CustomizableThreadFactory(poolName(name));
        factory.setDaemon(daemon);
        return factory;
    }

    /**
     * 归一化线程名前缀：未以 {@code -} 结尾时自动补齐，非空校验。
     *
     * @param name 线程名称或线程池名称
     * @return 以 {@code -} 结尾的线程名前缀
     */
    private static String poolName(String name) {
        Objects.requireNonNull(name, "name");
        if (name.isEmpty()) {
            throw new IllegalArgumentException("thread name must not be empty");
        }
        return name.endsWith("-") ? name : name + "-";
    }

    public static ExecutorService build(int nThreads, String name) {
        return build(nThreads, name, true);
    }

    public static ExecutorService build(int nThreads, String name, boolean daemon) {
        Objects.requireNonNull(name, "name");
        if (nThreads < 1) {
            throw new IllegalArgumentException("nThreads must be >= 1");
        }
        return Executors.newFixedThreadPool(nThreads, threadFactory(name, daemon));
    }

    public static ExecutorService single(String name) {
        return single(name, true);
    }

    public static ExecutorService single(String name, boolean daemon) {
        return build(1, name, daemon);
    }

    public static ExecutorService half(String name) {
        int nThreads = Runtime.getRuntime().availableProcessors();
        if (nThreads > 1) {
            nThreads = nThreads / 2;
        }
        return build(nThreads, name);
    }

    public static ExecutorService full(String name) {
        int nThreads = Runtime.getRuntime().availableProcessors();
        return build(nThreads, name);
    }

    /**
     * 创建基于 CPU 核数的定时调度线程池（daemon 线程）。
     *
     * @param name 线程名称前缀
     * @return 定时调度线程池
     */
    public static ScheduledExecutorService schedule(String name) {
        return schedule(name, true);
    }

    /**
     * 创建基于 CPU 核数的定时调度线程池。
     *
     * @param name   线程名称前缀
     * @param daemon 是否 daemon 线程
     * @return 定时调度线程池
     */
    public static ScheduledExecutorService schedule(String name, boolean daemon) {
        Objects.requireNonNull(name, "name");
        int nThreads = Runtime.getRuntime().availableProcessors();
        return Executors.newScheduledThreadPool(nThreads, threadFactory(name, daemon));
    }

    /**
     * 创建单线程定时调度线程池（daemon 线程）。
     *
     * @param name 线程名称前缀
     * @return 单线程定时调度线程池
     */
    public static ScheduledExecutorService scheduleSingle(String name) {
        return scheduleSingle(name, true);
    }

    /**
     * 创建单线程定时调度线程池。
     *
     * @param name   线程名称前缀
     * @param daemon 是否 daemon 线程
     * @return 单线程定时调度线程池
     */
    public static ScheduledExecutorService scheduleSingle(String name, boolean daemon) {
        Objects.requireNonNull(name, "name");
        return Executors.newSingleThreadScheduledExecutor(threadFactory(name, daemon));
    }

    /**
     * 优雅关闭线程池：先发起 shutdown 并等待在途任务完成，超时后记录告警并强制中断。
     * <p>
     * 重复调用安全；已关闭的线程池会继续等待其终止状态。
     * </p>
     *
     * @param executor       待关闭线程池
     * @param timeoutSeconds 等待终止的超时时间，单位：秒，必须大于等于 0
     * @param poolName       线程池名称，仅用于告警日志
     * @return true 表示在超时前正常终止，false 表示超时被强制中断
     */
    public static boolean shutdown(ExecutorService executor, long timeoutSeconds, String poolName) {
        Objects.requireNonNull(executor, "executor");
        Objects.requireNonNull(poolName, "poolName");
        if (timeoutSeconds < 0) {
            throw new IllegalArgumentException("timeoutSeconds must be >= 0");
        }
        if (executor.isShutdown() == false) {
            executor.shutdown();
        }
        try {
            if (executor.awaitTermination(timeoutSeconds, TimeUnit.SECONDS)) {
                return true;
            }
            LOG.warn("{} not terminated in {}s, force shutdown", poolName, timeoutSeconds);
            executor.shutdownNow();
            return false;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            executor.shutdownNow();
            return false;
        }
    }
}
