package com.bytehonor.sdk.framework.lang.getter;

import com.bytehonor.sdk.framework.lang.string.StringKit;

/**
 * 取字符串，空串与 {@code null} 均视为缺失。
 *
 * @author lijianqiang
 *
 */
public class StringGetter {

    /** 取非空字符串，{@code null}、空串、全空白时抛 {@link IllegalArgumentException}。 */
    public static String require(String src) {
        StringKit.requireText(src, "String");
        return src;
    }

    public static String optionals(String src) {
        return optional(src, "");
    }

    /** 缺失时返回默认值。 */
    public static String optional(String src, String def) {
        return StringKit.isEmpty(src) ? def : src;
    }

    public static String getOrNull(String src) {
        return StringKit.isEmpty(src) ? null : src;
    }

}
