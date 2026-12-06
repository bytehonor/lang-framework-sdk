package com.bytehonor.sdk.framework.lang.core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.Test;

public class DoubleKitTest {

    @Test
    public void requireParsesValue() {
        assertEquals(Double.valueOf(1.5), DoubleKit.require("1.5"));
        assertEquals(Double.valueOf(-0.25), DoubleKit.require("-0.25"));
        assertEquals(Double.valueOf(1.5), DoubleKit.require(" 1.5 "));
    }

    @Test
    public void parseRejectsNonFinite() {
        // Double.valueOf 接受 NaN / Infinity，返回后参与比较恒为 false，属静默错误
        for (String src : new String[] { "NaN", "Infinity", "-Infinity" }) {
            try {
                DoubleKit.parse(src);
                fail("expect IllegalArgumentException: " + src);
            } catch (IllegalArgumentException e) {
                assertTrue(e.getMessage().contains("not finite"));
                assertTrue(e.getMessage().contains("src:" + src));
            }
        }
    }

    @Test
    public void parseRejectsDirtyAndNull() {
        try {
            DoubleKit.parse("1.5x");
            fail("expect IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().contains("src:1.5x"));
        }

        try {
            DoubleKit.parse(null);
            fail("expect IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().contains("not Double"));
        }
    }

    @Test
    public void optionalFallsBackForNonFiniteAndDirty() {
        assertEquals(Double.valueOf(0.0), DoubleKit.optional("NaN", 0.0));
        assertEquals(Double.valueOf(0.0), DoubleKit.optional("abc", 0.0));
        assertEquals(Double.valueOf(2.5), DoubleKit.optional("2.5", 0.0));
        // trim 生效
        assertEquals(Double.valueOf(2.5), DoubleKit.optional(" 2.5 ", 0.0));
    }
}
