package com.bytehonor.sdk.framework.lang.core.map;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import com.bytehonor.sdk.framework.lang.string.StringKit;

/**
 * 链式构建 {@code Map<String, String>}，最终通过 {@link #toMap()} 取出（语义与 {@link KeyValueMap} 类似，命名侧重“创建器”）。
 *
 * @author lijianqiang
 */
public class MapCreator {

    private final Map<String, String> map;

    public MapCreator() {
        this.map = new HashMap<String, String>();
    }

    public static MapCreator create() {
        return new MapCreator();
    }

    public MapCreator put(String key, Integer value) {
        Objects.requireNonNull(key, "key");
        if (value != null) {
            this.map.put(key, value.toString());
        }
        return this;
    }

    public MapCreator put(String key, Long value) {
        Objects.requireNonNull(key, "key");
        if (value != null) {
            this.map.put(key, value.toString());
        }
        return this;
    }

    public MapCreator put(String key, Boolean value) {
        Objects.requireNonNull(key, "key");
        if (value != null) {
            this.map.put(key, value.toString());
        }
        return this;
    }

    public MapCreator put(String key, Double value) {
        Objects.requireNonNull(key, "key");
        if (value != null) {
            this.map.put(key, value.toString());
        }
        return this;
    }

    public MapCreator put(String key, String value) {
        Objects.requireNonNull(key, "key");
        if (StringKit.isEmpty(value) == false) {
            this.map.put(key, value);
        }
        return this;
    }

    public Map<String, String> toMap() {
        return map;
    }

}
