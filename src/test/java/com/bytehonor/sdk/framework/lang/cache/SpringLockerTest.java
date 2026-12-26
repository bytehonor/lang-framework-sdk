package com.bytehonor.sdk.framework.lang.cache;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import org.junit.jupiter.api.Test;

public class SpringLockerTest {

    @Test
    public void lockIsExclusiveUntilInvalidated() {
        SpringLocker locker = new SpringLocker(16, Duration.ofMinutes(1));

        assertTrue(locker.lock("k"));
        assertFalse(locker.lock("k"));

        locker.invalidate("k");
        assertTrue(locker.lock("k"));
    }

    @Test
    public void unlockOnlyReleasesOwnToken() {
        SpringLocker locker = new SpringLocker(16, Duration.ofMinutes(1));

        String tokenA = locker.tryLock("k");
        assertNotNull(tokenA);
        assertNull(locker.tryLock("k"));

        // 模拟锁过期/被强制失效后由新的持有者获取
        locker.invalidate("k");
        String tokenB = locker.tryLock("k");
        assertNotNull(tokenB);

        // 旧持有者不能释放新持有者的锁
        assertFalse(locker.unlock("k", tokenA));
        assertNull(locker.tryLock("k"));

        assertTrue(locker.unlock("k", tokenB));
        assertNotNull(locker.tryLock("k"));
    }

    @Test
    public void blankKeyIsRejected() {
        SpringLocker locker = new SpringLocker(16, Duration.ofMinutes(1));

        assertFalse(locker.lock(""));
        assertThrows(NullPointerException.class, () -> locker.lock(null));
    }

    @Test
    public void concurrentLockHasSingleWinner() throws InterruptedException {
        SpringLocker locker = new SpringLocker(16, Duration.ofMinutes(1));
        int threads = 16;
        ExecutorService pool = Executors.newFixedThreadPool(threads);
        CountDownLatch ready = new CountDownLatch(threads);
        CountDownLatch start = new CountDownLatch(1);
        CountDownLatch done = new CountDownLatch(threads);
        AtomicInteger winners = new AtomicInteger();

        for (int i = 0; i < threads; i++) {
            pool.submit(() -> {
                ready.countDown();
                try {
                    start.await();
                    if (locker.lock("concurrent-key")) {
                        winners.incrementAndGet();
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    done.countDown();
                }
            });
        }

        try {
            assertTrue(ready.await(5, TimeUnit.SECONDS));
            start.countDown();
            assertTrue(done.await(5, TimeUnit.SECONDS));
            assertEquals(1, winners.get());
        } finally {
            pool.shutdownNow();
        }
    }

}
