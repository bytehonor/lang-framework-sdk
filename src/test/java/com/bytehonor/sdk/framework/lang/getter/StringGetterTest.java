package com.bytehonor.sdk.framework.lang.getter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.Test;

public class StringGetterTest {

    @Test
    public void requireKeepsContentAsIs() {
        // 不 trim：取值语义是「原样取出」，去空白由调用方决定
        assertEquals(StringGetter.require(" a "), " a ");
    }

    @Test
    public void requireRejectsEmptyAndBlank() {
        for (String src : new String[] { "", "   ", null }) {
            try {
                StringGetter.require(src);
                fail("expect IllegalArgumentException: " + src);
            } catch (IllegalArgumentException e) {
                assertTrue(e.getMessage().contains("String required"));
            }
        }
    }

    @Test
    public void optionalTreatsEmptyAsMissing() {
        // 与 getOrNull 同口径：null 与空串都算缺失
        assertEquals(StringGetter.optional("", "d"), "d");
        assertEquals(StringGetter.optional(null, "d"), "d");
        assertEquals(StringGetter.optional("x", "d"), "x");
    }

    @Test
    public void optionalsFallsBackToEmptyString() {
        assertEquals(StringGetter.optionals(null), "");
        assertEquals(StringGetter.optionals(""), "");
        assertEquals(StringGetter.optionals("v"), "v");
    }

    @Test
    public void getOrNullNormalizesEmpty() {
        assertNull(StringGetter.getOrNull(""));
        assertNull(StringGetter.getOrNull(null));
        assertEquals(StringGetter.getOrNull("v"), "v");
    }
}
