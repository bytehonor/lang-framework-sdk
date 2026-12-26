package com.bytehonor.sdk.framework.lang.cache;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.Duration;

import org.junit.jupiter.api.Test;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.CacheLoader;
import com.github.benmanes.caffeine.cache.LoadingCache;

public class CacheCreatorTest {

    @Test
    public void buildAppliesMaximumSize() {
        Cache<String, String> cache = CacheCreator.build(CacheRule.afterWrite(4, 3L, Duration.ofMinutes(10)));

        for (int i = 0; i < 10; i++) {
            cache.put("k" + i, "v" + i);
        }
        cache.cleanUp();

        assertEquals(3, cache.asMap().size());
    }

    @Test
    public void buildAppliesRecordStats() {
        Cache<String, String> cache = CacheCreator
                .build(CacheRule.afterWrite(4, 16L, Duration.ofMinutes(10)).withRecordStats(true));

        cache.put("k", "v");
        cache.getIfPresent("k");
        cache.getIfPresent("missing");

        assertEquals(1L, cache.stats().hitCount());
        assertEquals(1L, cache.stats().missCount());
    }

    @Test
    public void buildLoadingLoadsValueOnce() {
        CacheLoader<String, String> loader = new CacheLoader<String, String>() {
            @Override
            public String load(String key) {
                return "v-" + key;
            }
        };
        LoadingCache<String, String> cache = CacheCreator.buildLoading(
                CacheRule.afterWrite(4, 16L, Duration.ofMinutes(10)), loader);

        assertEquals("v-a", cache.get("a"));
        assertEquals("v-a", cache.get("a"));
        assertEquals(1, cache.asMap().size());
    }

}
