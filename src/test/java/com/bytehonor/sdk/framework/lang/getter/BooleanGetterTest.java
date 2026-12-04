package com.bytehonor.sdk.framework.lang.getter;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import org.junit.Test;

import com.bytehonor.sdk.framework.lang.exception.SpringLangException;

public class BooleanGetterTest {

    @Test
    public void requireAcceptsTrueAndFalseTokens() {
        assertEquals(Boolean.TRUE, BooleanGetter.require("true"));
        assertEquals(Boolean.TRUE, BooleanGetter.require("YES"));
        assertEquals(Boolean.FALSE, BooleanGetter.require("false"));
        assertEquals(Boolean.FALSE, BooleanGetter.require("No"));
    }

    @Test
    public void requireTrimsBeforeMatch() {
        assertEquals(Boolean.TRUE, BooleanGetter.require("  true  "));
        assertEquals(Boolean.FALSE, BooleanGetter.require("\tno\n"));
    }

    @Test
    public void requireRejectsUnparsableWithSource() {
        try {
            BooleanGetter.require("maybe");
            fail("expect SpringLangException");
        } catch (SpringLangException e) {
            assertTrue(e.getMessage().contains("src:maybe"));
        }
    }

    @Test
    public void optionalFallsBackForBlankAndUnparsable() {
        // 空输入：回落调用方给的默认值
        assertEquals(Boolean.TRUE, BooleanGetter.optional("", Boolean.TRUE));
        assertNull(BooleanGetter.optional(null));

        // 无法解析：不再静默返回 false，与「明确的 false」区分开
        assertNull(BooleanGetter.optional("maybe"));
        assertEquals(Boolean.FALSE, BooleanGetter.optional("maybe", Boolean.FALSE));

        // 明确的 false 仍然返回 FALSE
        assertEquals(Boolean.FALSE, BooleanGetter.optional("no"));
    }
}
