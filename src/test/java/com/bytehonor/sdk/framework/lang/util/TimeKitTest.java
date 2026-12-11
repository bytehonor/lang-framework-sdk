package com.bytehonor.sdk.framework.lang.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;

import com.bytehonor.sdk.framework.lang.constant.DateConstants;

/**
 * 时间转换测试。
 * <p>
 * {@link #toTimestampShouldUseFixedPlusEightZone()} 是这里最重要的一条：{@code toTimestamp} 用的是
 * 固定 +8 偏移，而 {@code format(long)} 用的是系统默认时区。两者在中国机器上恰好一致，
 * 部署到其他时区就会差 8 小时——这条断言把固定协商定住，避免有人「顺手」改成系统时区。
 * </p>
 */
public class TimeKitTest {

    @Test
    public void formatShouldUseStandardPattern() {
        String formatted = TimeKit.format(LocalDateTime.of(2024, 1, 1, 12, 30, 5));

        assertEquals("2024-01-01 12:30:05", formatted);
    }

    @Test
    public void formatShouldHonorCustomFormatter() {
        String formatted = TimeKit.format(LocalDateTime.of(2024, 1, 1, 12, 30, 5), DateConstants.YYYYMMDD);

        assertEquals("2024-01-01", formatted);
    }

    @Test
    public void toTimestampShouldUseFixedPlusEightZone() {
        // 2024-01-01 00:00:00 +08:00 == 2023-12-31 16:00:00 UTC
        long timestamp = TimeKit.toTimestamp(LocalDateTime.of(2024, 1, 1, 0, 0, 0));

        assertEquals(1704038400000L, timestamp);
    }

    @Test
    public void stringAndLocalDateTimeShouldRoundTrip() {
        LocalDateTime source = LocalDateTime.of(2024, 6, 15, 8, 0, 0);
        String text = TimeKit.format(source);

        assertEquals(TimeKit.toTimestamp(source), TimeKit.toTimestamp(text));
    }

    @Test
    public void fromTimestampShouldInvertToTimestamp() {
        LocalDateTime source = LocalDateTime.of(2024, 6, 15, 8, 0, 0);
        long timestamp = TimeKit.toTimestamp(source);

        // fromTimestamp 走系统时区，这里只验证取回的是同一时刻（同一进程时区一致）
        assertEquals(timestamp, TimeKit.toTimestamp(TimeKit.fromTimestamp(timestamp)));
    }

    @Test
    public void toTimestampShouldRejectNull() {
        assertThrows(NullPointerException.class, () -> TimeKit.toTimestamp((LocalDateTime) null));
    }
}
