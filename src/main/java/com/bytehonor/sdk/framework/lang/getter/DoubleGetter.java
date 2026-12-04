package com.bytehonor.sdk.framework.lang.getter;

import com.bytehonor.sdk.framework.lang.string.StringKit;

/**
 * 解析小数：允许首尾空白，{@code NaN} 与 {@code Infinity} 视为无法解析。
 *
 * @author lijianqiang
 *
 */
public class DoubleGetter {

    /** 解析小数，无法解析时抛 {@link IllegalArgumentException}。 */
    public static Double require(String src) {
        return parse(src);
    }

    /** 解析小数，无法解析时抛 {@link IllegalArgumentException}。 */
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

    public static Double safe(Double val, Double def) {
        return val != null ? val : def;
    }
}
