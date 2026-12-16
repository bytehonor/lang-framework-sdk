package com.bytehonor.sdk.framework.lang.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

import com.bytehonor.sdk.framework.lang.core.StringKit;

/**
 * 基于 {@link BigDecimal} 的 double 十进制精确运算工具。
 * <p>
 * 先通过 {@link BigDecimal#valueOf(double)} 转为十进制再计算，避免二进制浮点误差（如 {@code 0.1 + 0.2}）。
 * 入参需为有限 double：{@code NaN}/{@code Infinity} 会由 {@link BigDecimal#valueOf(double)} 抛
 * {@link NumberFormatException}。返回值仍为 double，结果精度最终受 double 表示范围限制。
 * </p>
 *
 * @author lijianqiang
 */
public class DoubleMathUtils {

    /**
     * 默认除法运算精度（小数点后位数）
     */
    public static final int SCALE_DEFAULT = 7;

    /**
     * 提供精确的加法运算。
     *
     * @param value1 被加数
     * @param value2 加数
     * @return 两个参数的和
     */
    public static double add(double value1, double value2) {
        return BigDecimal.valueOf(value1).add(BigDecimal.valueOf(value2)).doubleValue();
    }

    /**
     * 提供精确的减法运算。
     *
     * @param value1 被减数
     * @param value2 减数
     * @return 两个参数的差
     */
    public static double sub(double value1, double value2) {
        return BigDecimal.valueOf(value1).subtract(BigDecimal.valueOf(value2)).doubleValue();
    }

    /**
     * 提供精确的乘法运算。
     *
     * @param value1 被乘数
     * @param value2 乘数
     * @return 两个参数的积
     */
    public static double mul(double value1, double value2) {
        return BigDecimal.valueOf(value1).multiply(BigDecimal.valueOf(value2)).doubleValue();
    }

    /**
     * 提供（相对）精确的除法运算，使用默认精度 {@value #SCALE_DEFAULT} 位小数，四舍五入。
     *
     * @param dividend 被除数
     * @param divisor  除数
     * @return 两个参数的商
     */
    public static double divide(double dividend, double divisor) {
        return divide(dividend, divisor, SCALE_DEFAULT);
    }

    /**
     * 提供（相对）精确的除法运算，当发生除不尽的情况时，由 scale 参数指定精度，之后的数字四舍五入。
     *
     * @param dividend 被除数
     * @param divisor  除数，不能为 0
     * @param scale    需要精确到小数点以后几位，必须大于等于 0
     * @return 两个参数的商
     * @throws IllegalArgumentException scale 小于 0
     * @throws ArithmeticException      除数为 0
     */
    public static double divide(double dividend, double divisor, int scale) {
        requireScale(scale);
        if (divisor == 0.0) {
            throw new ArithmeticException("Division by zero");
        }
        return BigDecimal.valueOf(dividend).divide(BigDecimal.valueOf(divisor), scale, RoundingMode.HALF_UP)
                .doubleValue();
    }

    /**
     * 提供指定数值的（精确）小数位四舍五入处理。
     *
     * @param value 需要四舍五入的数字
     * @param scale 小数点后保留几位，必须大于等于 0
     * @return 四舍五入后的结果
     * @throws IllegalArgumentException scale 小于 0
     */
    public static double round(double value, int scale) {
        requireScale(scale);
        return BigDecimal.valueOf(value).setScale(scale, RoundingMode.HALF_UP).doubleValue();
    }

    /**
     * 按十进制文本直接四舍五入，避免经 double 中转造成的精度损失；{@code null} 或空串返回 0.0。
     *
     * @param value 十进制数值文本（首尾空白会被忽略）
     * @param scale 小数点后保留几位，必须大于等于 0
     * @return 四舍五入后的结果
     * @throws IllegalArgumentException scale 小于 0 或文本不是合法十进制数
     */
    public static double round(String value, int scale) {
        requireScale(scale);
        if (StringKit.isEmpty(value)) {
            return 0.0;
        }
        return new BigDecimal(value.trim()).setScale(scale, RoundingMode.HALF_UP).doubleValue();
    }

    private static void requireScale(int scale) {
        if (scale < 0) {
            throw new IllegalArgumentException("The scale must be a positive integer or zero");
        }
    }
}
