package com.bytehonor.sdk.framework.lang.core;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import org.junit.Test;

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
            assertEquals("order id required", e.getMessage());
        }
    }

    @Test
    public void requireTextRejectsBlankAndNull() {
        StringKit.requireText("ok", "name");

        try {
            StringKit.requireText("   ", "name");
            fail("expect IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertEquals("name required", e.getMessage());
        }

        try {
            StringKit.requireText(null, "name");
            fail("expect IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertEquals("name required", e.getMessage());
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
    public void wrappedObjectsMethodsKeepTheirSemantics() {
        assertTrue(Tools.equals(Integer.valueOf(1), Integer.valueOf(1)));
        assertFalse(Tools.equals("a", null));
        assertTrue(Tools.isNull(null));
        assertTrue(Tools.nonNull("a"));
        assertEquals("null", Tools.toString(null, "null"));
        assertEquals("null", Tools.toString(null));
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
            assertEquals("body", e.getMessage());
        }
    }
}
