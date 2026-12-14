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
        ArrayList<T> list = new ArrayList<T>();
        if (items == null) {
            return list;
        }
        for (T item : items) {
            if (item != null) {
                list.add(item);
            }
        }
        return list;
    }

    @SafeVarargs
    public static <T extends @Nullable Object> HashSet<T> setOf(T... items) {
        HashSet<T> list = new HashSet<T>();
        if (items == null) {
            return list;
        }
        for (T item : items) {
            if (item != null) {
                list.add(item);
            }
        }
        return list;
    }
}
