package com.bytehonor.sdk.framework.lang.getter;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import org.junit.Test;

public class StringGetterTest {

    @Test
    public void requireKeepsContentAsIs() {
        // 不 trim：取值语义是「原样取出」，去空白由调用方决定
        assertEquals(" a ", StringGetter.require(" a "));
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
        assertEquals("d", StringGetter.optional("", "d"));
        assertEquals("d", StringGetter.optional(null, "d"));
        assertEquals("x", StringGetter.optional("x", "d"));
    }

    @Test
    public void optionalsFallsBackToEmptyString() {
        assertEquals("", StringGetter.optionals(null));
        assertEquals("", StringGetter.optionals(""));
        assertEquals("v", StringGetter.optionals("v"));
    }

    @Test
    public void getOrNullNormalizesEmpty() {
        assertNull(StringGetter.getOrNull(""));
        assertNull(StringGetter.getOrNull(null));
        assertEquals("v", StringGetter.getOrNull("v"));
    }
}
