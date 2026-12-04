package com.bytehonor.sdk.framework.lang.getter;

import com.bytehonor.sdk.framework.lang.string.StringKit;

/**
 * 从字符串等原始输入安全解析 {@link Double} 的工具类。
 * <p>
 * 三个取值口统一抛 {@link IllegalArgumentException}：{@code require} / {@code parse} 解析失败即抛，
 * {@code optional} 失败回落默认值。解析前先 {@code trim}；{@code NaN} 与 {@code Infinity} 视为脏值。
 * </p>
 *
 * @author lijianqiang
 *
 */
public class DoubleGetter {

    /**
     * 解析小数：无法解析时抛 {@link IllegalArgumentException}，消息带原始输入。
     */
    public static Double require(String src) {
        return parse(src);
    }

    /**
     * 严格解析小数：{@code null}、空白、非数字、{@code NaN}、{@code Infinity} 一律抛
     * {@link IllegalArgumentException}。
     */
    public static Double parse(String src) {
        if (src == null) {
            throw new IllegalArgumentException("not Double, src:null");
        }
        double val;
        try {
            val = Double.parseDouble(src.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("not Double, src:" + src);
        }
        if (Double.isFinite(val) == false) {
            throw new IllegalArgumentException("not finite Double, src:" + src);
        }
        return Double.valueOf(val);
    }

    public static Double optional(String src) {
        return optional(src, null);
    }

    public static Double optional(String src, Double def) {
        if (StringKit.isEmpty(src)) {
            return def;
        }
        try {
            return parse(src);
        } catch (IllegalArgumentException e) {
            return def;
        }
    }

    public static Double optional(Double val, Double def) {
        return val != null ? val : def;
    }
}
