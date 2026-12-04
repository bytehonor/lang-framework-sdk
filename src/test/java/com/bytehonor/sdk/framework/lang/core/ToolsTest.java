package com.bytehonor.sdk.framework.lang.core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.Test;

import com.bytehonor.sdk.framework.lang.getter.LongGetter;
import com.bytehonor.sdk.framework.lang.string.StringKit;

public class ToolsTest {

    @Test
    public void requirePassesWhenTrue() {
        Tools.require(true, "ignored");
    }

    @Test
    public void requireKeepsRawMessage() {
        try {
            Tools.require(false, "order id required");
            fail("expect IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertEquals(e.getMessage(), "order id required");
        }
    }

    @Test
    public void requireTextRejectsBlankAndNull() {
        StringKit.requireText("ok", "name");

        try {
            StringKit.requireText("   ", "name");
            fail("expect IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertEquals(e.getMessage(), "name required");
        }

        try {
            StringKit.requireText(null, "name");
            fail("expect IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertEquals(e.getMessage(), "name required");
        }
    }

    @Test
    public void requireNonzeroRejectsZeroAndNull() {
        LongGetter.requireNonzero(Long.valueOf(1L), "markAt");

        try {
            LongGetter.requireNonzero(Long.valueOf(0L), "markAt");
            fail("expect IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertEquals(e.getMessage(), "markAt must be nonzero");
        }

        try {
            LongGetter.requireNonzero(null, "markAt");
            fail("expect IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertEquals(e.getMessage(), "markAt must be nonzero");
        }
    }

    @Test
    public void wrappedObjectsMethodsKeepTheirSemantics() {
        assertTrue(Tools.equals(Integer.valueOf(1), Integer.valueOf(1)));
        assertFalse(Tools.equals("a", null));
        assertTrue(Tools.isNull(null));
        assertTrue(Tools.nonNull("a"));
        assertEquals(Tools.toString(null, "null"), "null");
        assertEquals(Tools.toString(null), "null");
        assertEquals(0, Tools.compare("a", "a", String::compareTo));

        Object obj = new Object();
        assertSame(obj, Tools.requireNonNull(obj));
    }

    @Test
    public void requireNonNullKeepsMessage() {
        try {
            Tools.requireNonNull(null, "body");
            fail("expect NullPointerException");
        } catch (NullPointerException e) {
            assertEquals(e.getMessage(), "body");
        }
    }
}
