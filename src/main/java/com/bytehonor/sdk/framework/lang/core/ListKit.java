package com.bytehonor.sdk.framework.lang.core;

import java.util.List;

import com.bytehonor.sdk.framework.lang.constant.StringConstants;

public class ListKit {

    public static boolean isEmpty(List<?> collection) {
        return (collection == null || collection.isEmpty());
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
