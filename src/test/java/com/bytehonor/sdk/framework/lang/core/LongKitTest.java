package com.bytehonor.sdk.framework.lang.core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.Test;

public class LongKitTest {

    @Test
    public void requireParsesValue() {
        assertEquals(Long.valueOf(1700000000000L), LongKit.require("1700000000000"));
        assertEquals(Long.valueOf(1700000000000L), LongKit.require(" 1700000000000 "));
    }

    @Test
    public void requireThrowsWithSourceOnDirtyInput() {
        try {
            LongKit.require("12L");
            fail("expect IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().contains("src:12L"));
        }
    }

    @Test
    public void requireNonzeroRejectsZeroAndNull() {
        LongKit.requireNonzero(Long.valueOf(1L), "markAt");

        try {
            LongKit.requireNonzero(Long.valueOf(0L), "markAt");
            fail("expect IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertEquals(e.getMessage(), "markAt must be nonzero");
        }

        try {
            LongKit.requireNonzero(null, "markAt");
            fail("expect IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertEquals(e.getMessage(), "markAt must be nonzero");
        }
    }

    @Test
    public void optionalFallsBackForBlankAndDirty() {
        assertEquals(Long.valueOf(0L), LongKit.optional("", 0L));
        assertEquals(Long.valueOf(0L), LongKit.optional("x", 0L));
        assertEquals(Long.valueOf(9L), LongKit.optional("9", 0L));
        // trim 生效
        assertEquals(Long.valueOf(9L), LongKit.optional(" 9 ", 0L));
    }
}
