package com.bytehonor.sdk.framework.lang.thread;

import java.util.Objects;
import java.util.concurrent.ExecutorService;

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

    private static final String NAME = "single-task-thread";

    private final ExecutorService executor;

    private SingleTaskExecutor() {
        this.executor = ThreadPoolBuilder.single(NAME);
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
            self().executor.execute(runnable);
        } catch (Exception e) {
            LOG.error("execute({}) error:{}", runnable.getClass().getSimpleName(), e);
        }
    }

    /**
     * 优雅关闭线程池，超时后强制中断。
     */
    public static void shutdown() {
        ThreadPoolBuilder.shutdown(self().executor, ThreadPoolBuilder.DEFAULT_SHUTDOWN_TIMEOUT_SECONDS, NAME);
    }
}
