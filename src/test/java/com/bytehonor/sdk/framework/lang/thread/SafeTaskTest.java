package com.bytehonor.sdk.framework.lang.thread;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.concurrent.atomic.AtomicInteger;

import org.junit.jupiter.api.Test;

/**
 * 安全任务测试：业务异常必须被吞掉，不能冒泡到线程池。
 * <p>
 * 这个约定是整个异步链路的地基——如果 SafeTask 漏抛异常，线程池的 worker 会被回收，
 * 表现为「任务越跑越少」而不是「报错」，排查成本极高。
 * </p>
 */
public class SafeTaskTest {

    @Test
    public void runShouldInvokeHandleExactlyOnce() {
        AtomicInteger called = new AtomicInteger();

        SafeTask task = new SafeTask() {
            @Override
            public void handle() {
                called.incrementAndGet();
            }
        };

        task.run();

        assertEquals(1, called.get());
    }

    @Test
    public void runShouldSwallowBusinessException() {
        SafeTask task = new SafeTask() {
            @Override
            public void handle() {
                throw new IllegalStateException("boom");
            }
        };

        assertDoesNotThrow(task::run);
    }

    @Test
    public void runShouldSurviveNullPointerException() {
        // NPE 是最常见的业务异常（漏判空），同样不能让线程池感知
        SafeTask task = new SafeTask() {
            @SuppressWarnings("null")
            @Override
            public void handle() {
                String value = null;
                assertTrue(value.isEmpty(), "这里必然抛 NPE");
            }
        };

        assertDoesNotThrow(task::run);
    }
}
