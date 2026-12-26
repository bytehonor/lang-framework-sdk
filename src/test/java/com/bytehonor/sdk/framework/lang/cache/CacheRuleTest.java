package com.bytehonor.sdk.framework.lang.cache;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;

import org.junit.jupiter.api.Test;

public class CacheRuleTest {

    @Test
    public void afterWriteUsesDefaultMaximumSize() {
        Duration duration = Duration.ofMinutes(5);
        CacheRule rule = CacheRule.afterWrite(100, duration);

        assertEquals(100, rule.getInitialCapacity());
        assertEquals(20000L, rule.getMaximumSize());
        assertEquals(CacheRule.ExpireType.AFTER_WRITE, rule.getExpireType());
        assertEquals(duration, rule.getExpireDuration());
        assertFalse(rule.isRecordStats());
    }

    @Test
    public void afterAccessKeepsExplicitMaximumSize() {
        Duration duration = Duration.ofMinutes(3);
        CacheRule rule = CacheRule.afterAccess(10, 33L, duration);

        assertEquals(10, rule.getInitialCapacity());
        assertEquals(33L, rule.getMaximumSize());
        assertEquals(CacheRule.ExpireType.AFTER_ACCESS, rule.getExpireType());
        assertEquals(duration, rule.getExpireDuration());
        assertFalse(rule.isRecordStats());
    }

    @Test
    public void withRecordStatsReturnsNewRule() {
        CacheRule rule = CacheRule.afterWrite(10, Duration.ofMinutes(1));
        CacheRule statsRule = rule.withRecordStats(true);

        assertFalse(rule.isRecordStats());
        assertTrue(statsRule.isRecordStats());
        assertEquals(rule.getInitialCapacity(), statsRule.getInitialCapacity());
        assertEquals(rule.getMaximumSize(), statsRule.getMaximumSize());
    }

    @Test
    public void rejectsInvalidArguments() {
        Duration oneMinute = Duration.ofMinutes(1);

        assertThrows(IllegalArgumentException.class, () -> CacheRule.afterWrite(-1, oneMinute));
        assertThrows(IllegalArgumentException.class, () -> CacheRule.afterWrite(1, 0L, oneMinute));
        assertThrows(NullPointerException.class, () -> CacheRule.afterWrite(1, 10L, null));
        assertThrows(IllegalArgumentException.class, () -> CacheRule.afterAccess(1, Duration.ZERO));
        assertThrows(IllegalArgumentException.class,
                () -> CacheRule.afterAccess(1, 10L, Duration.ofSeconds(-1)));
    }

}
