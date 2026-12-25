package com.bytehonor.sdk.framework.lang.thread;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.Test;

public class ThreadPoolBuilderTest {

    private static String probe(ExecutorService executor) throws Exception {
        return executor.submit(() -> Thread.currentThread().getName() + "|" + Thread.currentThread().isDaemon()).get(5,
                TimeUnit.SECONDS);
    }

    @Test
    public void testDaemonDefaults() throws Exception {
        ExecutorService single = ThreadPoolBuilder.single("test-single-");
        try {
            String result = probe(single);
            assertTrue(result.startsWith("test-single-"));
            assertTrue(result.endsWith("|true"));
        } finally {
            single.shutdownNow();
        }

        ExecutorService nonDaemon = ThreadPoolBuilder.build(1, "test-nondaemon-", false);
        try {
            assertTrue(probe(nonDaemon).endsWith("|false"));
        } finally {
            nonDaemon.shutdownNow();
        }

        ScheduledExecutorService scheduler = ThreadPoolBuilder.scheduleSingle("test-schedule-");
        try {
            String result = probe(scheduler);
            assertTrue(result.startsWith("test-schedule-"));
            assertTrue(result.endsWith("|true"));
        } finally {
            scheduler.shutdownNow();
        }
    }

    @Test
    public void testInvalidThreads() {
        assertThrows(IllegalArgumentException.class, () -> ThreadPoolBuilder.build(0, "test-"));
        assertThrows(NullPointerException.class, () -> ThreadPoolBuilder.build(1, null));
    }

    @Test
    public void testScheduleValidation() {
        SafeTask task = new SafeTask() {
            @Override
            public void handle() {
            }
        };
        assertThrows(NullPointerException.class, () -> ScheduleTaskPoolExecutor.schedule(null, 0L));
        assertThrows(IllegalArgumentException.class, () -> ScheduleTaskPoolExecutor.schedule(task, -1L));
        assertThrows(IllegalArgumentException.class, () -> ScheduleTaskPoolExecutor.schedule(task, -1L, 1000L));
        assertThrows(IllegalArgumentException.class, () -> ScheduleTaskPoolExecutor.schedule(task, 0L, 0L));
    }

    @Test
    public void testScheduleReturnsCancellableFuture() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        SafeTask task = new SafeTask() {
            @Override
            public void handle() {
                latch.countDown();
            }
        };
        ScheduledFuture<?> once = ScheduleTaskPoolExecutor.schedule(task, 10L);
        assertTrue(latch.await(5, TimeUnit.SECONDS));
        assertFalse(once.isCancelled());

        ScheduledFuture<?> periodic = ScheduleTaskPoolExecutor.schedule(new SafeTask() {
            @Override
            public void handle() {
            }
        }, 1000L, 1000L);
        assertTrue(periodic.cancel(false));
        assertTrue(periodic.isCancelled());
    }
}
