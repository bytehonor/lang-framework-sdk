package com.bytehonor.sdk.framework.lang.core;

import java.util.Collections;
import java.util.List;

import com.bytehonor.sdk.framework.lang.constant.StringConstants;

public class ListKit {

    public static boolean isEmpty(List<?> collection) {
        return (collection == null || collection.isEmpty());
    }

    /**
     * 空安全：{@code null} 返回空列表，否则原样返回（同一实例，不复制）。
     * <p>
     * 用于「服务层可能返回 null、调用方只想要可遍历集合」的场景，避免每处再写一遍
     * {@code items == null ? Collections.emptyList() : items}。返回的空列表不可变；需要写入请自行包装。
     * </p>
     */
    public static <T> List<T> safe(List<T> items) {
        return items == null ? Collections.<T>emptyList() : items;
    }

    /**
     * with quote ''
     * 
     * @param list
     * @return
     */
    public static String joinSafe(List<?> collection) {
        if (isEmpty(collection)) {
            return StringConstants.EMPTY;
        }
        StringBuilder sb = new StringBuilder();
        for (Object val : collection) {
            sb.append("'").append(val).append("'").append(StringConstants.COM);
        }
        String str = sb.toString();
        return str.substring(0, str.length() - 1);
    }

    public static String join(List<?> collection) {
        if (isEmpty(collection)) {
            return StringConstants.EMPTY;
        }
        StringBuilder sb = new StringBuilder();
        for (Object val : collection) {
            sb.append(val).append(StringConstants.COM);
        }
        String str = sb.toString();
        return str.substring(0, str.length() - 1);
    }

    public static String longs(List<Long> collection) {
        return join(collection);
    }

    public static String integers(List<Integer> collection) {
        return join(collection);
    }

    public static String strings(List<String> collection) {
        return join(collection);
    }
}
