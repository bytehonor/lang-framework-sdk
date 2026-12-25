package com.bytehonor.sdk.framework.lang.thread;

import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

import org.springframework.scheduling.concurrent.CustomizableThreadFactory;

/**
 * 使用 Spring {@link org.springframework.scheduling.concurrent.CustomizableThreadFactory}
 * 创建线程池的工厂方法。
 * <p>
 * 默认创建 daemon 线程，避免后台线程池阻塞应用或测试 JVM 退出；确有需要时可通过
 * {@code daemon=false} 重载显式关闭。
 * </p>
 *
 * @author lijianqiang
 *
 */
public final class ThreadPoolBuilder {

    private ThreadPoolBuilder() {
    }

    private static CustomizableThreadFactory threadFactory(String name, boolean daemon) {
        CustomizableThreadFactory factory = new CustomizableThreadFactory(name);
        factory.setDaemon(daemon);
        return factory;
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
}
