package com.bytehonor.sdk.framework.lang.core;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;

import org.jspecify.annotations.Nullable;

import com.bytehonor.sdk.framework.lang.constant.StringConstants;

public final class CollectionKit {

    public static boolean isEmpty(Collection<?> collection) {
        return (collection == null || collection.isEmpty());
    }

    public static boolean isNotEmpty(Collection<?> collection) {
        return (isEmpty(collection) == false);
    }

    /**
     * with quote ''
     * 
     * @param list
     * @return
     */
    public static String joinSafe(Collection<?> collection) {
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

    public static String join(Collection<?> collection) {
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

    public static String longs(Collection<Long> collection) {
        return join(collection);
    }

    public static String integers(Collection<Integer> collection) {
        return join(collection);
    }

    public static String strings(Collection<String> collection) {
        return join(collection);
    }

    public static String stringsSafe(Collection<String> collection) {
        return joinSafe(collection);
    }

    @SafeVarargs
    public static <T extends @Nullable Object> ArrayList<T> listOf(T... items) {
        if (items == null || items.length == 0) {
            return new ArrayList<T>();
        }
        // 按入参长度预分配容量，避免首次 add 时分配默认容量 10 及后续扩容
        ArrayList<T> list = new ArrayList<T>(items.length);
        for (T item : items) {
            if (item != null) {
                list.add(item);
            }
        }
        return list;
    }

    @SafeVarargs
    public static <T extends @Nullable Object> HashSet<T> setOf(T... items) {
        if (items == null || items.length == 0) {
            return new HashSet<T>();
        }
        // 按 0.75 负载因子预留容量，避免 add 过程中多次扩容
        int initialCapacity = (int) (items.length / 0.75f) + 1;
        HashSet<T> set = new HashSet<T>(initialCapacity);
        for (T item : items) {
            if (item != null) {
                set.add(item);
            }
        }
        return set;
    }
}
