package com.bytehonor.sdk.framework.lang.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/**
 * {@link DoubleMathUtils} 单元测试：十进制精确运算、舍入规则与参数校验。
 */
public class DoubleMathUtilsTest {

    private static final double DOU1 = 9.87654321;

    private static final double DOU2 = 6.78912345;

    @Test
    public void testAdd() {
        assertEquals(0.3, DoubleMathUtils.add(0.1, 0.2));
        assertEquals(16.66566666, DoubleMathUtils.add(DOU1, DOU2));
        assertEquals(-1.5, DoubleMathUtils.add(-2.0, 0.5));
    }

    @Test
    public void testSub() {
        assertEquals(0.1, DoubleMathUtils.sub(0.3, 0.2));
        assertEquals(3.08741976, DoubleMathUtils.sub(DOU1, DOU2));
        assertEquals(-0.3, DoubleMathUtils.sub(0.1, 0.4));
    }

    @Test
    public void testMul() {
        assertEquals(0.02, DoubleMathUtils.mul(0.1, 0.2));
        assertEquals(1.21, DoubleMathUtils.mul(1.1, 1.1));
        assertEquals(67.05307111194928, DoubleMathUtils.mul(DOU1, DOU2));
        assertEquals(0.0, DoubleMathUtils.mul(0.0, 123.456));
    }

    @Test
    public void testDivideDefaultScale() {
        assertEquals(0.3333333, DoubleMathUtils.divide(1.0, 3.0));
        assertEquals(0.6666667, DoubleMathUtils.divide(2.0, 3.0));
        assertEquals(1.4547597, DoubleMathUtils.divide(DOU1, DOU2));
        assertEquals(2.5, DoubleMathUtils.divide(10.0, 4.0));
        assertEquals(0.125, DoubleMathUtils.divide(1.0, 8.0));
    }

    @Test
    public void testDivideWithScale() {
        assertEquals(1.45, DoubleMathUtils.divide(DOU1, DOU2, 2));
        assertEquals(0.13, DoubleMathUtils.divide(1.0, 8.0, 2));
        assertEquals(0.125, DoubleMathUtils.divide(1.0, 8.0, 3));
        assertEquals(3.0, DoubleMathUtils.divide(5.0, 2.0, 0));
        // HALF_UP：负数远离零舍入
        assertEquals(-0.13, DoubleMathUtils.divide(-1.0, 8.0, 2));
        assertEquals(-0.13, DoubleMathUtils.divide(1.0, -8.0, 2));
    }

    @Test
    public void testDivideByZero() {
        ArithmeticException ex = assertThrows(ArithmeticException.class,
                () -> DoubleMathUtils.divide(1.0, 0.0));
        assertEquals("Division by zero", ex.getMessage());

        assertThrows(ArithmeticException.class, () -> DoubleMathUtils.divide(1.0, -0.0));
        assertThrows(ArithmeticException.class, () -> DoubleMathUtils.divide(1.0, 0.0, 2));
    }

    @Test
    public void testDivideInvalidScale() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> DoubleMathUtils.divide(1.0, 2.0, -1));
        assertEquals("The scale must be a positive integer or zero", ex.getMessage());
    }

    @Test
    public void testRoundDouble() {
        assertEquals(9.9, DoubleMathUtils.round(DOU1, 1));
        assertEquals(9.88, DoubleMathUtils.round(DOU1, 2));
        assertEquals(9.877, DoubleMathUtils.round(DOU1, 3));
        assertEquals(10.0, DoubleMathUtils.round(DOU1, 0));
        // HALF_UP：典型浮点陷阱值与负数舍入
        assertEquals(2.68, DoubleMathUtils.round(2.675, 2));
        assertEquals(1.01, DoubleMathUtils.round(1.005, 2));
        assertEquals(-2.68, DoubleMathUtils.round(-2.675, 2));
        assertEquals(3.0, DoubleMathUtils.round(2.5, 0));
        assertEquals(-3.0, DoubleMathUtils.round(-2.5, 0));
    }

    @Test
    public void testRoundDoubleInvalidScale() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> DoubleMathUtils.round(DOU1, -1));
        assertEquals("The scale must be a positive integer or zero", ex.getMessage());
    }

    @Test
    public void testRoundString() {
        assertEquals(9.9, DoubleMathUtils.round("9.87654321", 1));
        assertEquals(9.88, DoubleMathUtils.round(" 9.87654321 ", 2));
        assertEquals(2.68, DoubleMathUtils.round("2.675", 2));
        assertEquals(1.01, DoubleMathUtils.round("1.005", 2));
        assertEquals(-2.68, DoubleMathUtils.round("-2.675", 2));
        assertEquals(3.0, DoubleMathUtils.round("2.5", 0));
        assertEquals(0.0, DoubleMathUtils.round((String) null, 2));
        assertEquals(0.0, DoubleMathUtils.round("", 2));
        // 直接按十进制文本舍入，不受 double 二进制表示影响
        assertEquals(2.67, DoubleMathUtils.round("2.6749999999999999999", 2));
        assertEquals(2.68, DoubleMathUtils.round("2.6750000000000000001", 2));
    }

    @Test
    public void testRoundStringInvalid() {
        assertThrows(NumberFormatException.class, () -> DoubleMathUtils.round("abc", 2));
        assertThrows(NumberFormatException.class, () -> DoubleMathUtils.round("  ", 2));

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> DoubleMathUtils.round("", -1));
        assertEquals("The scale must be a positive integer or zero", ex.getMessage());
    }
}
