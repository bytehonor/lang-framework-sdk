package com.bytehonor.sdk.framework.lang.getter;

import com.bytehonor.sdk.framework.lang.string.StringKit;

/**
 * 从字符串等原始输入安全解析 {@link Integer} 的工具类。
 * <p>
 * 三个取值口统一抛 {@link IllegalArgumentException}：{@code require} / {@code parse} 解析失败即抛，
 * {@code optional} 失败回落默认值。解析前先 {@code trim}，避免 {@code " 12 "} 这类上游带空白的输入被误判为脏值。
 * </p>
 *
 * @author lijianqiang
 *
 */
public class IntegerGetter {

    /**
     * 解析整数：无法解析时抛 {@link IllegalArgumentException}，消息带原始输入。
     * <p>
     * 旧实现是 {@code optional(src, null) + requireNonNull}：非法输入被 {@code optional} 吞掉后只留一个
     * {@code NullPointerException("Integer")}，原始值丢失、异常类型也不对。这里直接走 {@link #parse(String)}。
     * </p>
     */
    public static Integer require(String src) {
        return parse(src);
    }

    /**
     * 解析整数：{@code null}、空白、非数字一律抛 {@link IllegalArgumentException}。
     * <p>
     * 消息里保留未 trim 的原始输入，便于定位是哪个上游字段带了空白或脏字符。
     * </p>
     */
    public static Integer parse(String src) {
        if (src == null) {
            throw new IllegalArgumentException("not Integer, src:null");
        }
        try {
            return Integer.valueOf(src.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("not Integer, src:" + src);
        }
    }

    public static Integer optional(String src) {
        return optional(src, null);
    }

    public static Integer optional(String src, Integer def) {
        if (StringKit.isEmpty(src)) {
            return def;
        }
        try {
            return parse(src);
        } catch (IllegalArgumentException e) {
            return def;
        }
    }

    public static Integer optional(Integer src, Integer def) {
        return src != null ? src : def;
    }
}
