package com.bytehonor.sdk.framework.lang.getter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.Test;

public class IntegerGetterTest {

    @Test
    public void requireParsesValue() {
        assertEquals(Integer.valueOf(12), IntegerGetter.require("12"));
        assertEquals(Integer.valueOf(-3), IntegerGetter.require("-3"));
        // trim 后再解析
        assertEquals(Integer.valueOf(12), IntegerGetter.require(" 12 "));
    }

    @Test
    public void requireThrowsWithSourceOnDirtyInput() {
        try {
            IntegerGetter.require("12a");
            fail("expect IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().contains("src:12a"));
        }
    }

    @Test
    public void requireThrowsForNullAndBlank() {
        try {
            IntegerGetter.require(null);
            fail("expect IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().contains("not Integer"));
        }

        try {
            IntegerGetter.require("   ");
            fail("expect IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().contains("not Integer"));
        }
    }

    @Test
    public void optionalFallsBackForBlankAndDirty() {
        assertNull(IntegerGetter.optional(""));
        assertEquals(Integer.valueOf(0), IntegerGetter.optional("", 0));
        assertEquals(Integer.valueOf(0), IntegerGetter.optional("12a", 0));
        // trim 生效：不再因为首尾空格静默回落默认值
        assertEquals(Integer.valueOf(7), IntegerGetter.optional(" 7 ", 0));
    }
}
