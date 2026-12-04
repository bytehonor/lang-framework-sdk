package com.bytehonor.sdk.framework.lang.getter;

import java.util.Locale;
import java.util.Set;

import com.bytehonor.sdk.framework.lang.string.StringKit;

/**
 * 从字符串等原始输入安全解析 {@link Boolean} 的工具类。
 * <p>
 * 认两组字面量（忽略大小写与首尾空白）：
 * </p>
 * <ul>
 * <li>{@code TRUE}：{@code true / yes / y / 1 / on}</li>
 * <li>{@code FALSE}：{@code false / no / n / 0 / off}</li>
 * </ul>
 * <p>
 * <b>其余输入一律视为「无法解析」并回落默认值</b>，不再像旧实现那样统一返回 {@code false}——否则
 * {@code "abc"} 与 {@code "false"} 无法区分，脏数据会被当成明确的否定。
 * </p>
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

    public static Boolean optional(Boolean src, Boolean def) {
        return src != null ? src : def;
    }

}
