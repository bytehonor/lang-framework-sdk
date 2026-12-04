package com.bytehonor.sdk.framework.lang.getter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.Test;

public class DoubleGetterTest {

    @Test
    public void requireParsesValue() {
        assertEquals(Double.valueOf(1.5), DoubleGetter.require("1.5"));
        assertEquals(Double.valueOf(-0.25), DoubleGetter.require("-0.25"));
        assertEquals(Double.valueOf(1.5), DoubleGetter.require(" 1.5 "));
    }

    @Test
    public void parseRejectsNonFinite() {
        // Double.valueOf 接受 NaN / Infinity，返回后参与比较恒为 false，属静默错误
        for (String src : new String[] { "NaN", "Infinity", "-Infinity" }) {
            try {
                DoubleGetter.parse(src);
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
            DoubleGetter.parse("1.5x");
            fail("expect IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().contains("src:1.5x"));
        }

        try {
            DoubleGetter.parse(null);
            fail("expect IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().contains("not Double"));
        }
    }

    @Test
    public void optionalFallsBackForNonFiniteAndDirty() {
        assertEquals(Double.valueOf(0.0), DoubleGetter.optional("NaN", 0.0));
        assertEquals(Double.valueOf(0.0), DoubleGetter.optional("abc", 0.0));
        assertEquals(Double.valueOf(2.5), DoubleGetter.optional("2.5", 0.0));
        // trim 生效
        assertEquals(Double.valueOf(2.5), DoubleGetter.optional(" 2.5 ", 0.0));
    }
}
