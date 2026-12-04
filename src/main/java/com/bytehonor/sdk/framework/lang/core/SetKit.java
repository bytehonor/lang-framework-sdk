package com.bytehonor.sdk.framework.lang.core;

import java.util.Collections;
import java.util.Set;

import com.bytehonor.sdk.framework.lang.constant.StringConstants;

public class SetKit {

    public static boolean isEmpty(Set<?> collection) {
        return (collection == null || collection.isEmpty());
    }

    /**
     * 空安全：{@code null} 返回空集合，否则原样返回（同一实例，不复制）。
     * <p>
     * 与 {@link ListKit#safe(java.util.List)} 同义；返回的空集合不可变。
     * </p>
     */
    public static <T> Set<T> safe(Set<T> items) {
        return items == null ? Collections.<T>emptySet() : items;
    }

    /**
     * with quote ''
     * 
     * @param list
     * @return
     */
    public static String joinSafe(Set<?> collection) {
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

    public static String join(Set<?> collection) {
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

    public static String longs(Set<Long> collection) {
        return join(collection);
    }

    public static String integers(Set<Integer> collection) {
        return join(collection);
    }

    public static String strings(Set<String> collection) {
        return join(collection);
    }
}
