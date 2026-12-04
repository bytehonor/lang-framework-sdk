package com.bytehonor.sdk.framework.lang;

import java.util.Comparator;
import java.util.Objects;

import com.bytehonor.sdk.framework.lang.core.Tools;
import com.bytehonor.sdk.framework.lang.string.StringKit;

/**
 * 对 {@link java.util.Objects} 常用静态方法的薄封装，便于统一从本 SDK 引用。
 * <p>
 * 除 {@link Objects} 直通方法外，另收三组参数断言（{@link #require} / {@link #requireText} /
 * {@link #requireNonzero}）：服务端此前各自在实现类里手写同款私有方法，
 * 校验文案与异常类型容易分叉，统一收到这里。
 * </p>
 *
 * @author lijianqiang
 */
public final class Java {

    private Java() {
        throw new AssertionError("No java.util.Objects instances for you!");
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

    /**
     * 参数断言：表达式为 {@code false} 时抛 {@link IllegalArgumentException}。
     * <p>
     * 与 {@link #requireNonNull(Object, String)} 同族；服务端不要再各自实现一份 {@code require}。
     * </p>
     *
     * @param expression 断言表达式
     * @param message    失败消息，直接作为异常 message，不做前缀加工
     */
    public static void require(boolean expression, String message) {
        Tools.require(expression, message);
    }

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
        StringKit.requireText(value, name);
    }

    /**
     * 非零断言：{@code null} 或 {@code 0} 时抛 {@link IllegalArgumentException}，消息为
     * {@code "<name> must be nonzero"}。
     * <p>
     * 用于 {@code id / markAt / dataAsOf / selectAt} 这类「0 与 null 同义」的字段。
     * 只提供 {@link Long} 重载：再加 {@code Integer} 会让 {@code requireNonzero(null, ...)} 产生歧义。
     * </p>
     *
     * @param value 待校验数值
     * @param name  字段名，只用于拼消息
     */
    public static void requireNonzero(Long value, String name) {
        require(value != null && value.longValue() != 0L, name + " must be nonzero");
    }

}
