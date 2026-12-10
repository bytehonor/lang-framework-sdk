package com.bytehonor.sdk.framework.lang.bean;

import java.util.Objects;

import com.bytehonor.sdk.framework.lang.bean.function.ClassGetter;
import com.bytehonor.sdk.framework.lang.bean.function.GetBoolean;
import com.bytehonor.sdk.framework.lang.bean.function.GetDouble;
import com.bytehonor.sdk.framework.lang.bean.function.GetInteger;
import com.bytehonor.sdk.framework.lang.bean.function.GetLong;
import com.bytehonor.sdk.framework.lang.bean.function.GetString;
import com.bytehonor.sdk.framework.lang.bean.function.SupplyBoolean;
import com.bytehonor.sdk.framework.lang.bean.function.SupplyDouble;
import com.bytehonor.sdk.framework.lang.bean.function.SupplyInteger;
import com.bytehonor.sdk.framework.lang.bean.function.SupplyLong;
import com.bytehonor.sdk.framework.lang.bean.function.SupplyString;

/**
 * 针对各类 Getter / Supplier 的便捷静态方法（解析字段名、从模型取值等）。
 *
 * @author lijianqiang
 */
public class Getters {

    /**
     * 获取getter的属性名称，getUserName: userName
     * 
     * @param <T>
     * @param getter
     * @return
     */
    public static <T> String field(ClassGetter<T, ?> getter) {
        Objects.requireNonNull(getter, "getter");

        return SerializedLambdaKit.fieldName(getter);
    }

    public static <T> String get(GetString<T> getter, T model) {
        return getter.apply(model);
    }

    public static <T> Long get(GetLong<T> getter, T model) {
        return getter.apply(model);
    }

    public static <T> Integer get(GetInteger<T> getter, T model) {
        return getter.apply(model);
    }

    public static <T> Double get(GetDouble<T> getter, T model) {
        return getter.apply(model);
    }

    public static <T> Boolean get(GetBoolean<T> getter, T model) {
        return getter.apply(model);
    }

    public static String get(SupplyString supplier) {
        return supplier.get();
    }

    public static Long get(SupplyLong supplier) {
        return supplier.get();
    }

    public static Integer get(SupplyInteger supplier) {
        return supplier.get();
    }

    public static Boolean get(SupplyBoolean supplier) {
        return supplier.get();
    }

    public static Double get(SupplyDouble supplier) {
        return supplier.get();
    }
}
