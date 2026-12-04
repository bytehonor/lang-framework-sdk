package com.bytehonor.sdk.framework.lang.getter;

import com.bytehonor.sdk.framework.lang.exception.SpringLangException;
import com.bytehonor.sdk.framework.lang.string.StringKit;

/**
 * 从字符串等原始输入安全解析 {@link Double} 的工具类。
 *
 * @author lijianqiang
 *
 */
public class DoubleGetter {

    /**
     * 解析小数：无法解析时抛 {@link SpringLangException}，消息带原始输入。
     * <p>
     * 旧实现是 {@code optional(src, null) + requireNonNull}：非法输入被 {@code optional} 吞掉后只留一个
     * {@code NullPointerException("Double")}，原始值丢失、异常类型也不对。这里直接走 {@link #parse(String)}。
     * </p>
     */
    public static Double require(String src) {
        return parse(src);
    }

    /**
     * 严格解析小数：非数字、{@code NaN}、{@code Infinity} 一律抛 {@link SpringLangException}。
     * <p>
     * {@link Double#valueOf(String)} 接受 {@code "NaN"} 与 {@code "Infinity"}，返回后参与任何比较都是
     * {@code false}，属静默错误；本方法把它们与普通脏值同等对待。{@code null} 显式判掉，保证与其它
     * 数字解析类的异常类型一致，不把 NPE 漏给调用方。
     * </p>
     */
    public static Double parse(String src) {
        if (src == null) {
            throw new SpringLangException("not Double, src:null");
        }
        double val;
        try {
            val = Double.parseDouble(src);
        } catch (NumberFormatException e) {
            throw new SpringLangException("not Double, src:" + src);
        }
        if (Double.isFinite(val) == false) {
            throw new SpringLangException("not finite Double, src:" + src);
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
        } catch (Exception e) {
            return def;
        }
    }

    public static Double optional(Double val, Double def) {
        return val != null ? val : def;
    }
}
