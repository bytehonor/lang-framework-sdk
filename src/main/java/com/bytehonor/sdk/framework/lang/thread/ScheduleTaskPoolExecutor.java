package com.bytehonor.sdk.framework.lang.thread;

import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/**
 * 基于 CPU 核数的 {@link java.util.concurrent.ScheduledExecutorService}
 * 单例，用于定时/延迟任务调度，线程为 daemon。
 *
 * @author lijianqiang
 *
 */
public final class ScheduleTaskPoolExecutor {

    private static final String NAME = "schedule-task-thread";

    private final ScheduledExecutorService executor;

    private ScheduleTaskPoolExecutor() {
        this.executor = ThreadPoolBuilder.schedule(NAME);
    }

    private static class LazyHolder {
        private static ScheduleTaskPoolExecutor SINGLE = new ScheduleTaskPoolExecutor();
    }

    private static ScheduleTaskPoolExecutor self() {
        return LazyHolder.SINGLE;
    }

    /**
     * 按固定间隔调度任务，返回可取消的调度句柄。
     *
     * @param task           待执行任务
     * @param delayMillis    首次执行延迟毫秒数
     * @param intervalMillis 执行间隔毫秒数
     * @return 可取消的调度句柄
     */
    public static ScheduledFuture<?> schedule(SafeTask task, long delayMillis, long intervalMillis) {
        Objects.requireNonNull(task, "task");
        if (delayMillis < 0 || intervalMillis < 1) {
            throw new IllegalArgumentException(
                    "invalid schedule delay:" + delayMillis + ", interval:" + intervalMillis);
        }
        return self().executor.scheduleAtFixedRate(task, delayMillis, intervalMillis, TimeUnit.MILLISECONDS);
    }

    /**
     * 延迟执行一次任务，返回可取消的调度句柄。
     *
     * @param task        待执行任务
     * @param delayMillis 延迟毫秒数
     * @return 可取消的调度句柄
     */
    public static ScheduledFuture<?> schedule(SafeTask task, long delayMillis) {
        Objects.requireNonNull(task, "task");
        if (delayMillis < 0) {
            throw new IllegalArgumentException("invalid schedule delay:" + delayMillis);
        }
        return self().executor.schedule(task, delayMillis, TimeUnit.MILLISECONDS);
    }

    /**
     * 优雅关闭调度线程池，超时后强制中断。
     */
    public static void shutdown() {
        ThreadPoolBuilder.shutdown(self().executor, ThreadPoolBuilder.DEFAULT_SHUTDOWN_TIMEOUT_SECONDS, NAME);
    }
}
