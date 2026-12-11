package com.bytehonor.sdk.framework.lang.thread;

import java.util.Objects;
import java.util.concurrent.ExecutorService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 * @author lijianqiang
 *
 */
public final class SingleTaskExecutor {

    private static final Logger LOG = LoggerFactory.getLogger(SingleTaskExecutor.class);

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
}
