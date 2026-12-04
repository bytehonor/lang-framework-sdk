package com.bytehonor.sdk.framework.lang.getter;

import com.bytehonor.sdk.framework.lang.core.Tools;
import com.bytehonor.sdk.framework.lang.string.StringKit;

/**
 * 解析长整数：允许首尾空白，解析前 {@code trim}。
 *
 * @author lijianqiang
 *
 */
public class LongGetter {

    /** 非零断言，{@code null} 与 {@code 0} 均视为非法。 */
    public static void requireNonzero(Long value, String name) {
        Tools.require(value != null && value.longValue() != 0L, name + " must be nonzero");
    }

    /**
     * 解析长整数：无法解析时抛 {@link IllegalArgumentException}，消息带原始输入。
     */
    public static Long require(String src) {
        return parse(src);
    }

    /**
     * 解析长整数：{@code null}、空白、非数字一律抛 {@link IllegalArgumentException}。
     */
    public static Long parse(String src) {
        if (src == null) {
            throw new IllegalArgumentException("not Long, src:null");
        }
        try {
            return Long.valueOf(src.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("not Long, src:" + src);
        }
    }

    public static Long optional(String src) {
        return optional(src, null);
    }

    public static Long optional(String src, Long def) {
        if (StringKit.isEmpty(src)) {
            return def;
        }
        try {
            return parse(src);
        } catch (IllegalArgumentException e) {
            return def;
        }
    }

    public static Long safe(Long val, Long def) {
        return val != null ? val : def;
    }
}
