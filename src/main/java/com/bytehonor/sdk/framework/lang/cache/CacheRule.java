package com.bytehonor.sdk.framework.lang.cache;

import java.time.Duration;
import java.util.Objects;

public final class CacheRule {

    public static final String EXPIRE_AFTER_WRTIRE = "EXPIRE_AFTER_WRTIRE";
    public static final String EXPIRE_AFTER_ACCESS = "EXPIRE_AFTER_ACCESS";

    private final int initialCapacity;

    private final int maximumSize;

    private final String expireType;

    private final Duration expireDuration;

    private CacheRule(int initialCapacity, int maximumSize, String expireType, Duration expireDuration) {
        Objects.requireNonNull(expireType, "expireType");
        Objects.requireNonNull(expireDuration, "expireDuration");

        this.initialCapacity = initialCapacity;
        this.maximumSize = maximumSize;
        this.expireType = expireType;
        this.expireDuration = expireDuration;
    }

    public static CacheRule afterWrite(int initialCapacity, int maximumSize, Duration expireDuration) {
        return new CacheRule(initialCapacity, maximumSize, EXPIRE_AFTER_WRTIRE, expireDuration);
    }

    public static CacheRule afterWrite(int initialCapacity, Duration expireDuration) {
        return new CacheRule(initialCapacity, initialCapacity * 200, EXPIRE_AFTER_WRTIRE, expireDuration);
    }

    public static CacheRule afterAccess(int initialCapacity, int maximumSize, Duration expireDuration) {
        return new CacheRule(initialCapacity, maximumSize, EXPIRE_AFTER_ACCESS, expireDuration);
    }

    public static CacheRule afterAccess(int initialCapacity, Duration expireDuration) {
        return new CacheRule(initialCapacity, initialCapacity * 200, EXPIRE_AFTER_ACCESS, expireDuration);
    }

    public int getInitialCapacity() {
        return initialCapacity;
    }

    public int getMaximumSize() {
        return maximumSize;
    }

    public String getExpireType() {
        return expireType;
    }

    public Duration getExpireDuration() {
        return expireDuration;
    }

}
