package com.bytehonor.sdk.framework.lang;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

public class JavaTest {

    @Test
    public void requirePassesWhenTrue() {
        Java.require(true, "ignored");
    }

    @Test
    public void requireKeepsRawMessage() {
        try {
            Java.require(false, "order id required");
            fail("expect IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertEquals("order id required", e.getMessage());
        }
    }

    @Test
    public void requireTextRejectsBlankAndNull() {
        Java.requireText("ok", "name");

        try {
            Java.requireText("   ", "name");
            fail("expect IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertEquals("name required", e.getMessage());
        }

        try {
            Java.requireText(null, "name");
            fail("expect IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertEquals("name required", e.getMessage());
        }
    }

    @Test
    public void requireNonzeroRejectsZeroAndNull() {
        Java.requireNonzero(Long.valueOf(1L), "markAt");

        try {
            Java.requireNonzero(Long.valueOf(0L), "markAt");
            fail("expect IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertEquals("markAt must be nonzero", e.getMessage());
        }

        try {
            Java.requireNonzero(null, "markAt");
            fail("expect IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertEquals("markAt must be nonzero", e.getMessage());
        }
    }
}
