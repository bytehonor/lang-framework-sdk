package com.bytehonor.sdk.framework.lang.cache;

import java.time.Duration;
import java.util.Objects;

import com.bytehonor.sdk.framework.lang.core.StringKit;
import com.github.benmanes.caffeine.cache.Cache;

/**
 * 基于 {@link CacheCreator} 的进程内互斥标记：同一 key 在过期前仅允许首次 {@link #lock(String)} 成功。
 *
 * @author lijianqiang
 */
public class SpringLocker {

    private final Cache<String, Boolean> cache;

    /**
     * @param size     初始容量（同时影响最大条目数上限为 200 * size）
     * @param duration 写入后经过多久条目过期
     */
    public SpringLocker(int size, Duration duration) {
        cache = CacheCreator.build(CacheRule.afterWrite(size, duration));
    }

    /**
     * 尝试占用 key：若 key 为空、已存在或刚被占用则返回 false，否则写入 true 并返回 true。
     *
     * @param key 非空非空白字符串
     * @return 是否成功获得“锁”标记
     */
    public boolean lock(String key) {
        Objects.requireNonNull(key, "key");

        if (StringKit.isEmpty(key)) {
            return false;
        }
        return cache.asMap().putIfAbsent(key, Boolean.TRUE) == null;
    }

    /**
     * 立即移除 key 对应的缓存条目，便于提前释放“锁”。
     *
     * @param key 非空 key
     */
    public void invalidate(String key) {
        Objects.requireNonNull(key, "key");

        cache.invalidate(key);
    }
}
