package com.bytehonor.sdk.framework.lang.getter;

import java.util.Locale;

import com.bytehonor.sdk.framework.lang.exception.SpringLangException;
import com.bytehonor.sdk.framework.lang.string.StringKit;

/**
 * 从字符串等原始输入安全解析 {@link Boolean} 的工具类。
 * <p>
 * 只认四组字面量：{@code true / yes} → {@code TRUE}，{@code false / no} → {@code FALSE}（忽略大小写与首尾空白）。
 * <b>其余输入一律视为「无法解析」并回落默认值</b>，不再像旧实现那样统一返回 {@code false}——否则
 * {@code "abc"} 与 {@code "false"} 无法区分，脏数据会被当成明确的否定。
 * </p>
 *
 * @author lijianqiang
 *
 */
public class BooleanGetter {

    private static final String TRUE = "true";

    private static final String YES = "yes";

    private static final String FALSE = "false";

    private static final String NO = "no";

    /**
     * 解析布尔：无法解析时抛 {@link SpringLangException}，消息带原始输入。
     * <p>
     * 旧实现是 {@code optional(src, null) + requireNonNull}，而 {@code optional} 对任何非空输入都返回
     * {@code TRUE/FALSE}，导致这里的判空永不触发——{@code require("maybe")} 会静默返回 {@code false}。
     * </p>
     */
    public static Boolean require(String src) {
        Boolean val = optional(src, null);
        if (val == null) {
            throw new SpringLangException("not Boolean, src:" + src);
        }
        return val;
    }

    public static Boolean optional(String src) {
        return optional(src, null);
    }

    /**
     * 解析布尔，无法解析时返回 {@code defVal}。
     * <p>
     * 判空用 {@link StringKit#isEmpty}，之后先 {@code trim} 再按 {@link Locale#ROOT} 转小写：不带 trim 时
     * {@code " true "} 会被判为无法解析；用默认 Locale 在土耳其语环境下会得到不同的大小写映射。
     * </p>
     */
    public static Boolean optional(String src, Boolean defVal) {
        if (StringKit.isEmpty(src)) {
            return defVal;
        }
        String lc = src.trim().toLowerCase(Locale.ROOT);
        if (TRUE.equals(lc) || YES.equals(lc)) {
            return Boolean.TRUE;
        }
        if (FALSE.equals(lc) || NO.equals(lc)) {
            return Boolean.FALSE;
        }
        return defVal;
    }

    public static Boolean optional(Boolean src, Boolean def) {
        return src != null ? src : def;
    }

}
