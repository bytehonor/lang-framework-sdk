package com.bytehonor.sdk.framework.lang.core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.Test;

import com.bytehonor.sdk.framework.lang.string.StringKit;

public class StringGetterTest {

    @Test
    public void requireKeepsContentAsIs() {
        // 不 trim：取值语义是「原样取出」，去空白由调用方决定
        assertEquals(StringKit.require(" a "), " a ");
    }

    @Test
    public void requireRejectsEmptyAndBlank() {
        for (String src : new String[] { "", "   ", null }) {
            try {
                StringKit.require(src);
                fail("expect IllegalArgumentException: " + src);
            } catch (IllegalArgumentException e) {
                assertTrue(e.getMessage().contains("String required"));
            }
        }
    }

    @Test
    public void optionalTreatsEmptyAsMissing() {
        // 与 getOrNull 同口径：null 与空串都算缺失
        assertEquals(StringKit.optional("", "d"), "d");
        assertEquals(StringKit.optional(null, "d"), "d");
        assertEquals(StringKit.optional("x", "d"), "x");
    }

    @Test
    public void optionalsFallsBackToEmptyString() {
        assertEquals(StringKit.optionals(null), "");
        assertEquals(StringKit.optionals(""), "");
        assertEquals(StringKit.optionals("v"), "v");
    }

    @Test
    public void getOrNullNormalizesEmpty() {
        assertNull(StringKit.getOrNull(""));
        assertNull(StringKit.getOrNull(null));
        assertEquals(StringKit.getOrNull("v"), "v");
    }
}
