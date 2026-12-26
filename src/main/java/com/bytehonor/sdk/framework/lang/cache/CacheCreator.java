package com.bytehonor.sdk.framework.lang.cache;

import java.time.Duration;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;

public final class CacheCreator {

    private CacheCreator() {
    }
    
    public static <K, V> Cache<K, V> build(int size, Duration duration) {
        return CacheBuilder.newBuilder().initialCapacity(size).maximumSize(200 * size).expireAfterWrite(duration)
                .concurrencyLevel(4).build();
    }
    
    public static <K, V> Cache<K, V> minute(int size, int minutes) {
        return build(size, Duration.ofMinutes(minutes));
    }
    
    public static <K, V> Cache<K, V> hour(int size, int hours) {
        return build(size, Duration.ofHours(hours));
    }
    
    public static <K, V> Cache<K, V> day(int size, int days) {
        return build(size, Duration.ofDays(days));
    }
}
