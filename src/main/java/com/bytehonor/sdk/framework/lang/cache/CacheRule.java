package com.bytehonor.sdk.framework.lang.cache;

import java.time.Duration;
import java.util.Objects;

/**
 * @author lijianqiang
 */
public final class CacheRule {

    public enum ExpireType {
        AFTER_WRITE, AFTER_ACCESS
    }

    private static final long DEFAULT_MAXIMUM_FACTOR = 200L;

    private final int initialCapacity;

    private final long maximumSize;

    private final ExpireType expireType;

    private final Duration expireDuration;

    private final boolean recordStats;

    private CacheRule(int initialCapacity, long maximumSize, ExpireType expireType, Duration expireDuration,
            boolean recordStats) {
        if (initialCapacity < 0) {
            throw new IllegalArgumentException("initialCapacity must be >= 0");
        }
        if (maximumSize < 1L) {
            throw new IllegalArgumentException("maximumSize must be >= 1");
        }
        Objects.requireNonNull(expireType, "expireType");
        Objects.requireNonNull(expireDuration, "expireDuration");
        if (expireDuration.isZero() || expireDuration.isNegative()) {
            throw new IllegalArgumentException("expireDuration must be positive");
        }

        this.initialCapacity = initialCapacity;
        this.maximumSize = maximumSize;
        this.expireType = expireType;
        this.expireDuration = expireDuration;
        this.recordStats = recordStats;
    }

    public static CacheRule afterWrite(int initialCapacity, long maximumSize, Duration expireDuration) {
        return new CacheRule(initialCapacity, maximumSize, ExpireType.AFTER_WRITE, expireDuration, false);
    }

    public static CacheRule afterWrite(int initialCapacity, Duration expireDuration) {
        return afterWrite(initialCapacity, defaultMaximumSize(initialCapacity), expireDuration);
    }

    public static CacheRule afterAccess(int initialCapacity, long maximumSize, Duration expireDuration) {
        return new CacheRule(initialCapacity, maximumSize, ExpireType.AFTER_ACCESS, expireDuration, false);
    }

    public static CacheRule afterAccess(int initialCapacity, Duration expireDuration) {
        return afterAccess(initialCapacity, defaultMaximumSize(initialCapacity), expireDuration);
    }

    private static long defaultMaximumSize(int initialCapacity) {
        return Math.multiplyExact((long) initialCapacity, DEFAULT_MAXIMUM_FACTOR);
    }

    /**
     * @return 开启/关闭缓存统计后的新规则（当前实例不可变）
     */
    public CacheRule withRecordStats(boolean recordStats) {
        return new CacheRule(initialCapacity, maximumSize, expireType, expireDuration, recordStats);
    }

    public int getInitialCapacity() {
        return initialCapacity;
    }

    public long getMaximumSize() {
        return maximumSize;
    }

    public ExpireType getExpireType() {
        return expireType;
    }

    public Duration getExpireDuration() {
        return expireDuration;
    }

    public boolean isRecordStats() {
        return recordStats;
    }

}
