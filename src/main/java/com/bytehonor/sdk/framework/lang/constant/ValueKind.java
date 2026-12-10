package com.bytehonor.sdk.framework.lang.constant;

import java.util.Objects;

import com.bytehonor.sdk.framework.lang.core.BooleanKit;
import com.bytehonor.sdk.framework.lang.core.DoubleKit;
import com.bytehonor.sdk.framework.lang.core.IntegerKit;
import com.bytehonor.sdk.framework.lang.core.LongKit;

/**
 * 查询与持久化共用的值类型。
 * <p>
 * 本枚举是「一个值是什么类型」的单一表示：条件项（{@code QueryFilter}）与写入字段（{@code ModelField}）
 * 都只持有本枚举，不再同时保存 Java 类名字符串与 JDBC 类型码。JDBC 类型码由 jdbc-repository-sdk
 * 侧一次性映射，因此本类不依赖 {@code java.sql}。
 * </p>
 * <p>
 * 字符串到真值的转换也收在这里：HTTP 参数只能是字符串，转换点必须早于条件对象生成，
 * 否则类型错误会被推迟到 JDBC 绑定那一刻。转换失败直接抛 {@link IllegalArgumentException}，不做默认值兜底。
 * </p>
 *
 * @author lijianqiang
 */
public enum ValueKind {

    STRING(String.class),

    LONG(Long.class),

    INTEGER(Integer.class),

    BOOLEAN(Boolean.class),

    DOUBLE(Double.class),

    ;

    private final Class<?> type;

    private ValueKind(Class<?> type) {
        this.type = type;
    }

    /**
     * 声明类型转值类型，包含基本类型。
     *
     * @param clazz 声明类型，非空
     * @return 值类型
     */
    public static ValueKind of(Class<?> clazz) {
        Objects.requireNonNull(clazz, "clazz");

        if (String.class.equals(clazz)) {
            return STRING;
        }
        if (Long.class.equals(clazz) || long.class.equals(clazz)) {
            return LONG;
        }
        if (Integer.class.equals(clazz) || int.class.equals(clazz)) {
            return INTEGER;
        }
        if (Boolean.class.equals(clazz) || boolean.class.equals(clazz)) {
            return BOOLEAN;
        }
        if (Double.class.equals(clazz) || double.class.equals(clazz)) {
            return DOUBLE;
        }
        throw new IllegalArgumentException("unsupported value type: " + clazz.getName());
    }

    /**
     * 运行时值转值类型，取值的实际类型，不接受 null。
     *
     * @param value 值，非空
     * @return 值类型
     */
    public static ValueKind ofValue(Object value) {
        Objects.requireNonNull(value, "value");
        return of(value.getClass());
    }

    /**
     * 按 Java 类型全限定名（或基本类型名）转值类型，供反射拿到的 {@code field.getType().getName()} 使用。
     *
     * @param typeName 类型名，如 {@code java.lang.Long}、{@code int}
     * @return 值类型
     */
    public static ValueKind ofName(String typeName) {
        Objects.requireNonNull(typeName, "typeName");

        switch (typeName) {
            case "java.lang.String":
                return STRING;
            case "java.lang.Long":
            case "long":
                return LONG;
            case "java.lang.Integer":
            case "int":
                return INTEGER;
            case "java.lang.Boolean":
            case "boolean":
                return BOOLEAN;
            case "java.lang.Double":
            case "double":
                return DOUBLE;
            default:
                throw new IllegalArgumentException("unsupported value type: " + typeName);
        }
    }

    /**
     * 字符串转真值，空字符按原文返回（是否采纳由调用方判断）。
     *
     * @param raw 原始字符串
     * @return 与当前类型一致的值
     */
    public Object parse(String raw) {
        Objects.requireNonNull(raw, "raw");

        switch (this) {
            case STRING:
                return raw;
            case LONG:
                return LongKit.parse(raw);
            case INTEGER:
                return IntegerKit.parse(raw);
            case BOOLEAN:
                return BooleanKit.require(raw);
            case DOUBLE:
                return DoubleKit.parse(raw);
            default:
                throw new IllegalArgumentException("unsupported value kind: " + name());
        }
    }

    /**
     * 声明类型，供结果映射与断言使用。
     */
    public Class<?> type() {
        return type;
    }

    /**
     * 小写 code，用于日志与错误信息。
     */
    public String code() {
        return name().toLowerCase();
    }
}
