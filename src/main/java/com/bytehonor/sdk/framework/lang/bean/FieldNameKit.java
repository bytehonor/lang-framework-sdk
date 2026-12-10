package com.bytehonor.sdk.framework.lang.bean;

import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

import com.bytehonor.sdk.framework.lang.core.StringKit;

/**
 *
 * @author lijianqiang
 */
public class FieldNameKit {

    private static final Map<String, String> UNDERLINE_CACHE = new ConcurrentHashMap<String, String>();

    private static final Map<String, String> NAMES = new ConcurrentHashMap<String, String>();

    private static final String IS = "is";
    private static final String GET = "get";
    private static final String SET = "set";

    /**
     * <pre>
     * 解析字段名
     * 
     * 假设你的lambda表达式部分是这样写的：Person::getFirstName，
     * 那么，
     * clazz就对应Person类
     * methodName就对应getFirstName
     * fieldName就对应firstName
     * </pre>
     *
     * @param methodName 与字段相关的方法（如：该字段的getter方法）
     * @return 解析字段名
     */
    public static String parseFieldName(String methodName) {
        Objects.requireNonNull(methodName, methodName);
        if (methodName.length() < 3) {
            return methodName;
        }
        String fieldName = NAMES.get(methodName);
        if (fieldName != null) {
            return fieldName;
        }

        if (methodName.startsWith(IS)) {
            fieldName = StringKit.uncapitalize(methodName.substring(IS.length()));
        } else if (methodName.startsWith(GET)) {
            fieldName = StringKit.uncapitalize(methodName.substring(GET.length()));
        } else if (methodName.startsWith(SET)) {
            fieldName = StringKit.uncapitalize(methodName.substring(SET.length()));
        } else {
            fieldName = methodName;
        }

        NAMES.put(methodName, fieldName);
        return fieldName;
    }

    /**
     * 将驼峰形式 {@code column} 转为下划线形式；相同入参多次调用命中缓存。
     *
     * @param column 非空字段名或列名片段
     * @return 下划线风格字符串
     */
    public static String underline(String column) {
        Objects.requireNonNull(column, "column");

        String val = UNDERLINE_CACHE.get(column);
        if (StringKit.isEmpty(val) == false) {
            return val;
        }

        val = StringKit.camelToUnderline(column);
        UNDERLINE_CACHE.put(column, val);
        return val;
    }
}
