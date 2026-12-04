package com.bytehonor.sdk.framework.lang.getter;

import java.util.Locale;
import java.util.Set;

import com.bytehonor.sdk.framework.lang.string.StringKit;

/**
 * 解析布尔：{@code true/yes/y/1/on} 为真，{@code false/no/n/0/off} 为假，忽略大小写与首尾空白。
 *
 * @author lijianqiang
 *
 */
public class BooleanGetter {

    private static final Set<String> TRUES = Set.of("true", "yes", "y", "1", "on");

    private static final Set<String> FALSES = Set.of("false", "no", "n", "0", "off");

    /**
     * 解析布尔：无法解析时抛 {@link IllegalArgumentException}，消息带原始输入。
     */
    public static Boolean require(String src) {
        Boolean val = optional(src, null);
        if (val == null) {
            throw new IllegalArgumentException("not Boolean, src:" + src);
        }
        return val;
    }

    public static Boolean optional(String src) {
        return optional(src, null);
    }

    /**
     * 解析布尔，无法解析时返回 {@code defVal}。
     */
    public static Boolean optional(String src, Boolean defVal) {
        if (StringKit.isEmpty(src)) {
            return defVal;
        }
        String lc = src.trim().toLowerCase(Locale.ROOT);
        if (TRUES.contains(lc)) {
            return Boolean.TRUE;
        }
        if (FALSES.contains(lc)) {
            return Boolean.FALSE;
        }
        return defVal;
    }

    public static Boolean safe(Boolean src, Boolean def) {
        return src != null ? src : def;
    }

}
