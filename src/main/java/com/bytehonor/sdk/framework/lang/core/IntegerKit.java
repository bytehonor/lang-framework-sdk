package com.bytehonor.sdk.framework.lang.core;

/**
 * 解析整数：允许首尾空白，解析前 {@code trim}。
 *
 * @author lijianqiang
 *
 */
public class IntegerKit {

    public static int checkNonNegative(int value, String name) {
        if (value < 0) {
            throw new IllegalArgumentException(name + " cannot be negative but was: " + value);
        }
        return value;
    }

    /**
     * 解析整数：无法解析时抛 {@link IllegalArgumentException}，消息带原始输入。
     */
    public static Integer require(String src) {
        return parse(src);
    }

    /**
     * 解析整数：{@code null}、空白、非数字一律抛 {@link IllegalArgumentException}。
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

    public static Integer safe(Integer src, Integer def) {
        return src != null ? src : def;
    }

}
