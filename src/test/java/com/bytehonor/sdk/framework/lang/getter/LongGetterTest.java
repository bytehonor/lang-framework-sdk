package com.bytehonor.sdk.framework.lang.getter;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import org.junit.Test;

public class LongGetterTest {

    @Test
    public void requireParsesValue() {
        assertEquals(Long.valueOf(1700000000000L), LongGetter.require("1700000000000"));
        assertEquals(Long.valueOf(1700000000000L), LongGetter.require(" 1700000000000 "));
    }

    @Test
    public void requireThrowsWithSourceOnDirtyInput() {
        try {
            LongGetter.require("12L");
            fail("expect IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().contains("src:12L"));
        }
    }

    @Test
    public void requireNonzeroRejectsZeroAndNull() {
        LongGetter.requireNonzero(Long.valueOf(1L), "markAt");

        try {
            LongGetter.requireNonzero(Long.valueOf(0L), "markAt");
            fail("expect IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertEquals("markAt must be nonzero", e.getMessage());
        }

        try {
            LongGetter.requireNonzero(null, "markAt");
            fail("expect IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertEquals("markAt must be nonzero", e.getMessage());
        }
    }

    @Test
    public void optionalFallsBackForBlankAndDirty() {
        assertEquals(Long.valueOf(0L), LongGetter.optional("", 0L));
        assertEquals(Long.valueOf(0L), LongGetter.optional("x", 0L));
        assertEquals(Long.valueOf(9L), LongGetter.optional("9", 0L));
        // trim 生效
        assertEquals(Long.valueOf(9L), LongGetter.optional(" 9 ", 0L));
    }
}
