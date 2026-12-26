package com.bytehonor.sdk.framework.lang.cache;

import java.util.Objects;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;

public final class CacheCreator {

    private CacheCreator() {
    }

    public static <K, V> Cache<K, V> build(CacheRule rule) {
        CacheBuilder<Object, Object> builder = builderOf(rule);
        return builder.build();
    }

    public static <K, V> LoadingCache<K, V> buildLoading(CacheRule rule, CacheLoader<K, V> loader) {
        Objects.requireNonNull(loader, "loader");
        CacheBuilder<Object, Object> builder = builderOf(rule);
        return builder.build(loader);
    }

    private static CacheBuilder<Object, Object> builderOf(CacheRule rule) {
        Objects.requireNonNull(rule, "rule");
        CacheBuilder<Object, Object> builder = CacheBuilder.newBuilder()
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
