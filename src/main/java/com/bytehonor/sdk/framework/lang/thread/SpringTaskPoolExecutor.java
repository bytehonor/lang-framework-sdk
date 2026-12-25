package com.bytehonor.sdk.framework.lang.thread;

import java.util.Objects;
import java.util.concurrent.ExecutorService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 基于 {@link ThreadPoolBuilder#full(String)} 的 Spring 风格异步任务线程池单例封装， 线程为 daemon。
 *
 * @author lijianqiang
 *
 */
public final class SpringTaskPoolExecutor {

    private static final Logger LOG = LoggerFactory.getLogger(SpringTaskPoolExecutor.class);

    private static final String NAME = "spring-task-thread";

    private final ExecutorService executor;

    private SpringTaskPoolExecutor() {
        this.executor = ThreadPoolBuilder.full(NAME);
    }

    private static class LazyHolder {
        private static SpringTaskPoolExecutor SINGLE = new SpringTaskPoolExecutor();
    }

    private static SpringTaskPoolExecutor self() {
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
