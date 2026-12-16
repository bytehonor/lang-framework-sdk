package com.bytehonor.sdk.framework.lang.core;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;

import org.jspecify.annotations.Nullable;

import com.bytehonor.sdk.framework.lang.constant.CharConstants;
import com.bytehonor.sdk.framework.lang.constant.StringConstants;

public final class CollectionKit {

    public static boolean isEmpty(Collection<?> collection) {
        return (collection == null || collection.isEmpty());
    }

    public static boolean isNotEmpty(Collection<?> collection) {
        return (isEmpty(collection) == false);
    }

    /**
     * 拼接集合元素，每个元素用单引号包裹、英文逗号分隔；空集合或 null 返回空串。
     *
     * @param collection 待拼接集合
     * @return 拼接结果
     */
    public static String joinQuoted(Collection<?> collection) {
        return join(collection, true);
    }

    /**
     * 拼接集合元素，英文逗号分隔；空集合或 null 返回空串。
     *
     * @param collection 待拼接集合
     * @return 拼接结果
     */
    public static String join(Collection<?> collection) {
        return join(collection, false);
    }

    private static String join(Collection<?> collection, boolean quoted) {
        if (isEmpty(collection)) {
            return StringConstants.EMPTY;
        }
        StringBuilder sb = new StringBuilder();
        for (Object val : collection) {
            if (quoted) {
                sb.append('\'');
            }
            sb.append(val);
            if (quoted) {
                sb.append('\'');
            }
            sb.append(CharConstants.COMMA);
        }
        // 去掉末尾多拼接的一个分隔符，避免 toString 后再 substring 产生额外字符串拷贝
        sb.setLength(sb.length() - 1);
        return sb.toString();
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

    public static String stringsQuoted(Collection<String> collection) {
        return joinQuoted(collection);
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
