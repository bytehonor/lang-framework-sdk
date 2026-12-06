package com.bytehonor.sdk.framework.lang.string;

import java.util.Objects;

import com.bytehonor.sdk.framework.lang.constant.CharConstants;
import com.bytehonor.sdk.framework.lang.constant.StringConstants;
import com.bytehonor.sdk.framework.lang.core.Tools;

/**
 * 常用字符串判空、比较、反转以及驼峰与下划线互转等工具方法。
 *
 * @author lijianqiang
 *
 */
public class StringKit {
    
    /**
     * 文本断言：{@code null}、空串或全空白时抛 {@link IllegalArgumentException}，消息为 {@code "<name> required"}。
     * <p>
     * 判据是 {@code isBlank}，不是 {@code isEmpty}：只含空白的入参对业务字段而言同样是缺失。
     * </p>
     *
     * @param value 待校验文本
     * @param name  字段名，只用于拼消息
     */
    public static void requireText(String value, String name) {
        Tools.require(value != null && value.isBlank() == false, name + " required");
    }

    public static boolean isEmpty(String str) {
        return (str == null || str.isEmpty());
    }

    /**
     * 空白串：{@code null}、空串或只含空白字符。
     * <p>
     * 与 {@link #isEmpty(String)} 的区别：{@code " "} 在这里为 {@code true}。业务字段判「缺失」用本方法，
     * 只判「有没有字符」用 {@link #isEmpty(String)}。
     * </p>
     */
    public static boolean isBlank(String str) {
        return (str == null || str.isBlank());
    }

    /** 非空串：{@link #isEmpty(String)} 的取反，替代调用方普遍手写的 {@code isEmpty(x) == false}。 */
    public static boolean isNotEmpty(String str) {
        return (isEmpty(str) == false);
    }

    /** 非空白串：{@link #isBlank(String)} 的取反。 */
    public static boolean isNotBlank(String str) {
        return (isBlank(str) == false);
    }

    public static boolean equals(String src1, String src2) {
        if (src1 == null || src2 == null) {
            return false;
        }
        return Objects.equals(src1, src2);
    }

    public static String reverse(String src) {
        if (isEmpty(src)) {
            return StringConstants.EMPTY;
        }
        StringBuilder sb = new StringBuilder().append(src).reverse();
        return sb.toString();
    }

    /**
     * 字符串驼峰转下划线格式
     *
     * @param src 需要转换的字符串
     * @return 转换好的字符串
     */
    public static String camelToUnderline(String src) {
        if (isEmpty(src)) {
            return StringConstants.EMPTY;
        }
        int len = src.length();
        StringBuilder sb = new StringBuilder(len);
        for (int i = 0; i < len; i++) {
            char c = src.charAt(i);
            if (Character.isUpperCase(c)) {
                if (i != 0) {
                    sb.append(CharConstants.UNDERLINE);
                }
                sb.append(Character.toLowerCase(c));
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    /**
     * 字符串下划线转驼峰格式
     *
     * @param src 需要转换的字符串
     * @return 转换好的字符串
     */
    public static String underlineToCamel(String src) {
        if (isEmpty(src)) {
            return StringConstants.EMPTY;
        }
        String temp = src.toLowerCase();
        int len = temp.length();
        StringBuilder sb = new StringBuilder(len);
        for (int i = 0; i < len; i++) {
            char c = temp.charAt(i);
            if (c == CharConstants.UNDERLINE) {
                if (++i < len) {
                    sb.append(Character.toUpperCase(temp.charAt(i)));
                }
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    /**
     * 首字母小写
     * 
     * @param str
     * @return
     */
    public static String uncapitalize(final String str) {
        final int strLen = length(str);
        if (strLen == 0) {
            return str;
        }

        final int firstCodepoint = str.codePointAt(0);
        final int newCodePoint = Character.toLowerCase(firstCodepoint);
        if (firstCodepoint == newCodePoint) {
            // already capitalized
            return str;
        }

        final int newCodePoints[] = new int[strLen]; // cannot be longer than the char array
        int outOffset = 0;
        newCodePoints[outOffset++] = newCodePoint; // copy the first codepoint
        for (int inOffset = Character.charCount(firstCodepoint); inOffset < strLen;) {
            final int codepoint = str.codePointAt(inOffset);
            newCodePoints[outOffset++] = codepoint; // copy the remaining ones
            inOffset += Character.charCount(codepoint);
        }
        return new String(newCodePoints, 0, outOffset);
    }

    public static int length(final CharSequence cs) {
        return cs == null ? 0 : cs.length();
    }
    
    /** 取非空字符串，{@code null}、空串、全空白时抛 {@link IllegalArgumentException}。 */
    public static String require(String src) {
        requireText(src, "String");
        return src;
    }

    public static String optionals(String src) {
        return optional(src, "");
    }

    /** 缺失时返回默认值。 */
    public static String optional(String src, String def) {
        return isEmpty(src) ? def : src;
    }

    public static String getOrNull(String src) {
        return isEmpty(src) ? null : src;
    }
}
