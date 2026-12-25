package com.bytehonor.sdk.framework.lang.thread;

import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.function.Consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 单线程 {@link ExecutorService} 封装，用于对提交任务做串行/限流执行（单例懒加载）， 线程为 daemon。
 *
 * @author lijianqiang
 *
 */
public final class RateLimitedExecutor {

    private static final Logger LOG = LoggerFactory.getLogger(RateLimitedExecutor.class);

    private static final String NAME = "rate-limited-thread";

    private final ExecutorService executor;

    private RateLimitedExecutor() {
        this.executor = ThreadPoolBuilder.single(NAME);
    }

    private static class LazyHolder {
        private static RateLimitedExecutor SINGLE = new RateLimitedExecutor();
    }

    private static RateLimitedExecutor self() {
        return LazyHolder.SINGLE;
    }

    private static class RateLimitTask<T> extends SafeTask {

        private final long intervals;
        private final T model;
        private final Consumer<T> consumer;

        public RateLimitTask(long intervals, T model, Consumer<T> consumer) {
            this.intervals = intervals;
            this.model = model;
            this.consumer = consumer;
        }

        @Override
        public void handle() {
            apply(intervals, model, consumer);
        }
    }

    public static <T> void add(long intervals, T model, Consumer<T> consumer) {
        Objects.requireNonNull(model, "model");
        Objects.requireNonNull(consumer, "consumer");

        self().executor.execute(new RateLimitTask<T>(intervals, model, consumer));
    }

    public static <T> void apply(long intervals, T model, Consumer<T> consumer) {
        Objects.requireNonNull(model, "model");
        Objects.requireNonNull(consumer, "consumer");

        long begin = System.currentTimeMillis();
        try {
            consumer.accept(model);
        } catch (Exception e) {
            LOG.error("type:{} error", model.getClass().getSimpleName(), e);
        }
        sleep(begin, intervals);
    }

    /**
     * 优雅关闭线程池，超时后强制中断。
     */
    public static void shutdown() {
        ThreadPoolBuilder.shutdown(self().executor, ThreadPoolBuilder.DEFAULT_SHUTDOWN_TIMEOUT_SECONDS, NAME);
    }

    private static void sleep(long begin, long intervals) {
        long millis = begin + intervals - System.currentTimeMillis();
        Sleep.millis(millis);
    }
}
