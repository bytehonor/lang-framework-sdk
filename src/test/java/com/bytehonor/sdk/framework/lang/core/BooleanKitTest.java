package com.bytehonor.sdk.framework.lang.core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.Test;

public class BooleanKitTest {

    @Test
    public void requireAcceptsAllTrueTokens() {
        String[] tokens = new String[] { "true", "TRUE", "yes", "Yes", "y", "1", "on", " on ", "\t1\n" };
        for (String token : tokens) {
            assertEquals(Boolean.TRUE, BooleanKit.require(token), "token:" + token);
        }
    }

    @Test
    public void requireAcceptsAllFalseTokens() {
        String[] tokens = new String[] { "false", "FALSE", "no", "No", "n", "0", "off", " OFF ", " 0 " };
        for (String token : tokens) {
            assertEquals(Boolean.FALSE, BooleanKit.require(token), "token:" + token);
        }
    }

    @Test
    public void requireRejectsUnknownWithSource() {
        try {
            BooleanKit.require("maybe");
            fail("expect IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().contains("src:maybe"));
        }
    }

    @Test
    public void optionalFallsBackForBlankAndUnknown() {
        // 空输入：回落调用方给的默认值
        assertEquals(Boolean.TRUE, BooleanKit.optional("", Boolean.TRUE));
        assertNull(BooleanKit.optional(null));

        // 无法解析：不再静默返回 false，与「明确的 false」区分开
        assertNull(BooleanKit.optional("maybe"));
        assertEquals(Boolean.FALSE, BooleanKit.optional("maybe", Boolean.FALSE));

        // 大小写与空白不影响识别
        assertEquals(Boolean.TRUE, BooleanKit.optional("  ON  ", Boolean.FALSE));
        assertEquals(Boolean.FALSE, BooleanKit.optional(" 0 ", Boolean.TRUE));
    }
}
