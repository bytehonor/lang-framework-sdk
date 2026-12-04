package com.bytehonor.sdk.framework.lang.getter;

import com.bytehonor.sdk.framework.lang.string.StringKit;

/**
 * 从字符串等原始输入安全获取非空 {@link String} 或带默认值的工具类。
 *
 * @author lijianqiang
 *
 */
public class StringGetter {

    /**
     * 取非空字符串：{@code null}、空串、全空白一律抛 {@link IllegalArgumentException}。
     * <p>
     * 旧实现只判 {@code null}，{@code require("")} 会原样返回空串，与「非空」的语义不符。
     * </p>
     */
    public static String require(String src) {
        StringKit.requireText(src, "String");
        return src;
    }

    public static String optionals(String src) {
        return optional(src, "");
    }

    /**
     * 取字符串，缺失时返回默认值。
     * <p>
     * 判据从「只判 {@code null}」改为 {@link StringKit#isEmpty}：空串同样视为缺失，与
     * {@link #getOrNull(String)} 保持同一口径。
     * </p>
     */
    public static String optional(String src, String def) {
        return StringKit.isEmpty(src) ? def : src;
    }

    public static String getOrNull(String src) {
        return StringKit.isEmpty(src) ? null : src;
    }

}
