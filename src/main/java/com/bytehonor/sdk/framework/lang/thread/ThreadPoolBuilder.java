package com.bytehonor.sdk.framework.lang.thread;

import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

import org.springframework.scheduling.concurrent.CustomizableThreadFactory;

/**
 * 使用 Spring {@link org.springframework.scheduling.concurrent.CustomizableThreadFactory} 创建固定大小线程池的工厂方法。
 *
 * @author lijianqiang
 *
 */
public final class ThreadPoolBuilder {

    public static ExecutorService build(int nThreads, String name) {
        Objects.requireNonNull(name, "name");

        return Executors.newFixedThreadPool(nThreads, new CustomizableThreadFactory(name));
    }

    public static ExecutorService single(String name) {
        return build(1, name);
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
    
    public static ScheduledExecutorService schedule(String name) {
        int nThreads = Runtime.getRuntime().availableProcessors();
        return Executors.newScheduledThreadPool(nThreads, new CustomizableThreadFactory(name));
    }
}
