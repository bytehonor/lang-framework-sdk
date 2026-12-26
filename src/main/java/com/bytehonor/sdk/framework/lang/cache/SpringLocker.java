package com.bytehonor.sdk.framework.lang.cache;

import java.time.Duration;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;

import com.bytehonor.sdk.framework.lang.core.StringKit;
import com.github.benmanes.caffeine.cache.Cache;

/**
 * 基于 {@link CacheCreator} 的进程内互斥标记：同一 key 在过期前仅允许首次 {@link #lock(String)} 成功。
 * <p>
 * 需要显式释放的场景优先使用 {@link #tryLock(String)} + {@link #unlock(String, String)}，
 * 避免旧持有者在锁过期或失效后误释放新持有者的锁。
 * </p>
 *
 * @author lijianqiang
 */
public class SpringLocker {

    private final Cache<String, String> cache;

    private final AtomicLong sequence = new AtomicLong();

    /**
     * @param size     初始容量（同时影响最大条目数上限为 200 * size）
     * @param duration 写入后经过多久条目过期
     */
    public SpringLocker(int size, Duration duration) {
        this.cache = CacheCreator.build(CacheRule.afterWrite(size, duration));
    }

    /**
     * 尝试占用 key：若 key 为空、已存在或刚被占用则返回 false，否则占用成功并返回 true。
     *
     * @param key 非空字符串
     * @return 是否成功获得“锁”标记
     */
    public boolean lock(String key) {
        return tryLock(key) != null;
    }

    /**
     * 尝试占用 key，成功时返回本次持有的凭证，失败返回 null。
     *
     * @param key 非空字符串
     * @return 持有凭证；获取失败时为 null
     */
    public String tryLock(String key) {
        Objects.requireNonNull(key, "key");

        if (StringKit.isEmpty(key)) {
            return null;
        }
        String token = Long.toString(sequence.incrementAndGet());
        return cache.asMap().putIfAbsent(key, token) == null ? token : null;
    }

    /**
     * 仅当 key 仍由指定凭证持有时释放，避免误删其他持有者的锁。
     *
     * @param key   非空 key
     * @param token {@link #tryLock(String)} 返回的凭证
     * @return 是否由本次调用释放成功
     */
    public boolean unlock(String key, String token) {
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(token, "token");

        if (StringKit.isEmpty(key)) {
            return false;
        }
        return cache.asMap().remove(key, token);
    }

    /**
     * 立即移除 key 对应的缓存条目，便于提前释放“锁”。
     * <p>
     * 该操作不校验持有者，存在误释放新持有者的风险；需要所有权校验时使用
     * {@link #unlock(String, String)}。
     * </p>
     *
     * @param key 非空 key
     */
    public void invalidate(String key) {
        Objects.requireNonNull(key, "key");

        cache.invalidate(key);
    }
}
