package com.bytehonor.sdk.framework.lang.cache;

import java.util.Objects;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.CacheLoader;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.github.benmanes.caffeine.cache.LoadingCache;

/**
 * @author lijianqiang
 */
public final class CacheCreator {

    private CacheCreator() {
    }

    public static <K, V> Cache<K, V> build(CacheRule rule) {
        Caffeine<Object, Object> builder = builderOf(rule);
        return builder.build();
    }

    public static <K, V> LoadingCache<K, V> buildLoading(CacheRule rule, CacheLoader<K, V> loader) {
        Objects.requireNonNull(loader, "loader");
        Caffeine<Object, Object> builder = builderOf(rule);
        return builder.build(loader);
    }

    private static Caffeine<Object, Object> builderOf(CacheRule rule) {
        Objects.requireNonNull(rule, "rule");
        Caffeine<Object, Object> builder = Caffeine.newBuilder()
                .initialCapacity(rule.getInitialCapacity())
                .maximumSize(rule.getMaximumSize());

        switch (rule.getExpireType()) {
            case AFTER_WRITE:
                builder.expireAfterWrite(rule.getExpireDuration());
                break;
            case AFTER_ACCESS:
                builder.expireAfterAccess(rule.getExpireDuration());
                break;
            default:
                throw new IllegalArgumentException("Unsupported expireType: " + rule.getExpireType());
        }

        if (rule.isRecordStats()) {
            builder.recordStats();
        }
        return builder;
    }
}
