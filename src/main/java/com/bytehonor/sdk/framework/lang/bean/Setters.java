package com.bytehonor.sdk.framework.lang.bean;

import com.bytehonor.sdk.framework.lang.bean.function.ClassSetter;
import com.bytehonor.sdk.framework.lang.bean.function.ConsumeBoolean;
import com.bytehonor.sdk.framework.lang.bean.function.ConsumeDouble;
import com.bytehonor.sdk.framework.lang.bean.function.ConsumeInteger;
import com.bytehonor.sdk.framework.lang.bean.function.ConsumeLong;
import com.bytehonor.sdk.framework.lang.bean.function.ConsumeString;
import com.bytehonor.sdk.framework.lang.bean.function.SetBoolean;
import com.bytehonor.sdk.framework.lang.bean.function.SetDouble;
import com.bytehonor.sdk.framework.lang.bean.function.SetInteger;
import com.bytehonor.sdk.framework.lang.bean.function.SetLong;
import com.bytehonor.sdk.framework.lang.bean.function.SetString;

/**
 * 针对各类 Setter / Consumer 的便捷静态方法（解析字段名、向模型赋值等）。
 *
 * @author lijianqiang
 */
public class Setters {

    public static <T> String field(ClassSetter<T, ?> setter) {
        return SerializedLambdaKit.fieldName(setter);
    }

    public static <T> void set(SetString<T> setter, T model, String val) {
        setter.accept(model, val);
    }

    public static <T> void set(SetLong<T> setter, T model, Long val) {
        setter.accept(model, val);
    }

    public static <T> void set(SetInteger<T> setter, T model, Integer val) {
        setter.accept(model, val);
    }

    public static <T> void set(SetBoolean<T> setter, T model, Boolean val) {
        setter.accept(model, val);
    }

    public static <T> void set(SetDouble<T> setter, T model, Double val) {
        setter.accept(model, val);
    }

    public static void set(ConsumeString consumer, String val) {
        consumer.accept(val);
    }

    public static void set(ConsumeLong consumer, Long val) {
        consumer.accept(val);
    }

    public static void set(ConsumeInteger consumer, Integer val) {
        consumer.accept(val);
    }

    public static void set(ConsumeBoolean consumer, Boolean val) {
        consumer.accept(val);
    }

    public static void set(ConsumeDouble consumer, Double val) {
        consumer.accept(val);
    }
}
