package com.bytehonor.sdk.framework.lang.getter;

import com.bytehonor.sdk.framework.lang.core.Tools;
import com.bytehonor.sdk.framework.lang.string.StringKit;

/**
 * 从字符串等原始输入安全解析 {@link Long} 的工具类。
 * <p>
 * 三个取值口统一抛 {@link IllegalArgumentException}：{@code require} / {@code parse} 解析失败即抛，
 * {@code optional} 失败回落默认值。解析前先 {@code trim}，避免 {@code " 12 "} 这类上游带空白的输入被误判为脏值。
 * </p>
 *
 * @author lijianqiang
 *
 */
public class LongGetter {

    /** 非零断言：{@code null} 与 {@code 0} 同义，均为非法主键 / 时点。 */
    public static void requireNonzero(Long value, String name) {
        Tools.require(value != null && value.longValue() != 0L, name + " must be nonzero");
    }

    /**
     * 解析长整数：无法解析时抛 {@link IllegalArgumentException}，消息带原始输入。
     * <p>
     * 旧实现是 {@code optional(src, null) + requireNonNull}：非法输入被 {@code optional} 吞掉后只留一个
     * {@code NullPointerException("Long")}，原始值丢失、异常类型也不对。这里直接走 {@link #parse(String)}。
     * </p>
     */
    public static Long require(String src) {
        return parse(src);
    }

    /**
     * 解析长整数：{@code null}、空白、非数字一律抛 {@link IllegalArgumentException}。
     * <p>
     * 消息里保留未 trim 的原始输入，便于定位是哪个上游字段带了空白或脏字符。
     * </p>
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

    public static Long optional(Long val, Long def) {
        return val != null ? val : def;
    }
}
