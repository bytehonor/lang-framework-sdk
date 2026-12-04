package com.bytehonor.sdk.framework.lang.thread;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import com.bytehonor.sdk.framework.lang.constant.TimeConstants;

@Tag("slow")
public class RateLimitedExecutorTest {

    @Test
    public void test() {
        long intervals = 3000L;
        for (int i = 0; i < 100; i++) {
            RateLimitedExecutor.add(intervals, TestUser.of(i), TestUser::consume);
        }

        Sleep.millis(TimeConstants.HOUR);
    }

}
