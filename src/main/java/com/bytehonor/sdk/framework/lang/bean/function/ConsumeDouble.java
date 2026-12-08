package com.bytehonor.sdk.framework.lang.bean.function;

import java.util.function.Consumer;

/**
 * 接受单个 {@link Double} 参数的 {@link Consumer}（可序列化）。
 *
 * @author lijianqiang
 */
@FunctionalInterface
public interface ConsumeDouble extends Consumer<Double> {

}
