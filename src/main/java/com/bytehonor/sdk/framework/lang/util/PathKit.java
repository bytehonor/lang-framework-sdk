package com.bytehonor.sdk.framework.lang.util;

import java.util.Objects;

import com.bytehonor.sdk.framework.lang.constant.CharConstants;
import com.bytehonor.sdk.framework.lang.core.StringKit;

/**
 * 20211130
 *
 * 路径片段连接与文件扩展名提取工具。
 *
 * @author lijianqiang
 *
 */
public class PathKit {

    public static String connect(String... paths) {
        Objects.requireNonNull(paths, "paths");

        StringBuilder sb = new StringBuilder();
        for (String path : paths) {
            if (StringKit.isBlank(path)) {
                continue;
            }
            sb.append(format(path));
        }
        return sb.toString();
    }

    /**
     * 返回 /path 格式，仅保留左侧一个斜杠，并去除首尾多余斜杠。
     * 
     * @param path
     * @return
     */
    public static String format(String path) {
        StringKit.requireText(path, "path");
        path = clearLeftSlash(path);
        if (path.isEmpty()) {
            return "";
        }
        path = clearRightSlash(path);
        return withLeftSlash(path);
    }

    /**
     * 保证以单个斜杠开头，多余的前导斜杠会被合并。
     *
     * @param text
     * @return
     */
    public static String withLeftSlash(String text) {
        StringKit.requireText(text, "text");
        int i = 0;
        int length = text.length();
        while (i < length && text.charAt(i) == CharConstants.SLASH) {
            i++;
        }
        return CharConstants.SLASH + text.substring(i);
    }

    /**
     * 保证以单个斜杠结尾，多余的尾部斜杠会被合并。
     *
     * @param text
     * @return
     */
    public static String withRightSlash(String text) {
        StringKit.requireText(text, "text");
        int end = text.length();
        while (end > 0 && text.charAt(end - 1) == CharConstants.SLASH) {
            end--;
        }
        return text.substring(0, end) + CharConstants.SLASH;
    }

    /**
     * 去除所有前导斜杠。
     *
     * @param text
     * @return
     */
    public static String clearLeftSlash(String text) {
        StringKit.requireText(text, "text");
        int i = 0;
        int length = text.length();
        while (i < length && text.charAt(i) == CharConstants.SLASH) {
            i++;
        }
        return text.substring(i);
    }

    /**
     * 去除所有尾部斜杠。
     *
     * @param text
     * @return
     */
    public static String clearRightSlash(String text) {
        StringKit.requireText(text, "text");
        int end = text.length();
        while (end > 0 && text.charAt(end - 1) == CharConstants.SLASH) {
            end--;
        }
        return text.substring(0, end);
    }

    /**
     * 提取路径或 URL 最后一段的后缀（小写，不含点号）。
     * 仅解析路径部分，忽略查询串、片段以及主机名/目录名中的点。
     */
    public static String subfix(String path) {
        Objects.requireNonNull(path, "path");
        String clean = cleanPath(path);
        int at = clean.lastIndexOf(CharConstants.DOT);
        int slash = clean.lastIndexOf(CharConstants.SLASH);
        if (at < 0 || at <= slash) {
            return "";
        }
        return clean.substring(at + 1).toLowerCase();
    }

    /**
     * 与 {@link #subfix(String)} 同规则，但返回值包含点号。
     */
    public static String subfixWithDot(String path) {
        Objects.requireNonNull(path, "path");
        String clean = cleanPath(path);
        int at = clean.lastIndexOf(CharConstants.DOT);
        int slash = clean.lastIndexOf(CharConstants.SLASH);
        if (at < 0 || at <= slash || at == clean.length() - 1) {
            return "";
        }
        return clean.substring(at).toLowerCase();
    }

    /**
     * 去掉查询串、片段，并截取 URL 的路径部分；无协议/主机时视为路径原样返回。
     */
    private static String cleanPath(String path) {
        int end = path.length();
        int question = path.indexOf(CharConstants.QUT);
        if (question >= 0 && question < end) {
            end = question;
        }
        int hash = path.indexOf(CharConstants.HASH);
        if (hash >= 0 && hash < end) {
            end = hash;
        }
        String clean = path.substring(0, end);
        int hostStart;
        int scheme = clean.indexOf("://");
        if (scheme >= 0) {
            hostStart = scheme + 3;
        } else if (clean.startsWith("//")) {
            hostStart = 2;
        } else {
            return clean;
        }
        int slash = clean.indexOf(CharConstants.SLASH, hostStart);
        if (slash < 0) {
            return "";
        }
        return clean.substring(slash);
    }
}
