package com.bytehonor.sdk.framework.lang.core;

import java.util.Comparator;
import java.util.Objects;

/**
 * 语言级工具的统一入口：{@link Objects} 常用方法的薄封装 + 参数断言。
 */
public final class Tools {

    private Tools() {
        throw new AssertionError("No Tools instances for you!");
    }

    /**
     * 参数断言：表达式为 {@code false} 时抛 {@link IllegalArgumentException}。
     *
     * @param expression 断言表达式
     * @param message    失败消息，原样作为异常 message
     */
    public static void require(boolean expression, String message) {
        if (expression == false) {
            throw new IllegalArgumentException(message);
        }
    }

    public static <T> T requireNonNull(T obj) {
        return Objects.requireNonNull(obj);
    }

    public static <T> T requireNonNull(T obj, String message) {
        return Objects.requireNonNull(obj, message);
    }

    public static boolean isNull(Object obj) {
        return obj == null;
    }

    public static boolean nonNull(Object obj) {
        return obj != null;
    }

    public static boolean equals(Object a, Object b) {
        return Objects.equals(a, b);
    }

    public static boolean deepEquals(Object a, Object b) {
        return Objects.deepEquals(a, b);
    }

    public static int hashCode(Object o) {
        return Objects.hashCode(o);
    }

    public static int hash(Object... values) {
        return Objects.hash(values);
    }

    public static String toString(Object o) {
        return String.valueOf(o);
    }

    public static String toString(Object o, String nullDefault) {
        return Objects.toString(o, nullDefault);
    }

    public static <T> int compare(T a, T b, Comparator<? super T> c) {
        return Objects.compare(a, b, c);
    }
}
