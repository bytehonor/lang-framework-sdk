package com.bytehonor.sdk.framework.lang.thread;

import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 单线程任务执行器单例，线程为 daemon。
 *
 * @author lijianqiang
 *
 */
public final class SingleTaskExecutor {

    private static final Logger LOG = LoggerFactory.getLogger(SingleTaskExecutor.class);

    private static final long SHUTDOWN_TIMEOUT_SECONDS = 10L;

    private final ExecutorService service;

    private SingleTaskExecutor() {
        this.service = ThreadPoolBuilder.single("single-task-thread-");
    }

    private static class LazyHolder {
        private static SingleTaskExecutor SINGLE = new SingleTaskExecutor();
    }

    private static SingleTaskExecutor self() {
        return LazyHolder.SINGLE;
    }

    public static void put(Runnable runnable) {
        Objects.requireNonNull(runnable, "runnable");
        try {
            self().service.execute(runnable);
        } catch (Exception e) {
            LOG.error("execute({}) error:{}", runnable.getClass().getSimpleName(), e);
        }
    }

    /**
     * 优雅关闭线程池，超时后强制中断。
     */
    public static void shutdown() {
        ExecutorService service = self().service;
        service.shutdown();
        try {
            if (service.awaitTermination(SHUTDOWN_TIMEOUT_SECONDS, TimeUnit.SECONDS) == false) {
                LOG.warn("single task pool not terminated in {}s, force shutdown", SHUTDOWN_TIMEOUT_SECONDS);
                service.shutdownNow();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            service.shutdownNow();
        }
    }
}
