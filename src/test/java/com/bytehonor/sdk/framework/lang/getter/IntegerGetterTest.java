package com.bytehonor.sdk.framework.lang.getter;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import org.junit.Test;

import com.bytehonor.sdk.framework.lang.exception.SpringLangException;

public class IntegerGetterTest {

    @Test
    public void requireParsesValue() {
        assertEquals(Integer.valueOf(12), IntegerGetter.require("12"));
        assertEquals(Integer.valueOf(-3), IntegerGetter.require("-3"));
    }

    @Test
    public void requireThrowsWithSourceOnDirtyInput() {
        try {
            IntegerGetter.require("12a");
            fail("expect SpringLangException");
        } catch (SpringLangException e) {
            assertTrue(e.getMessage().contains("src:12a"));
        }
    }

    @Test
    public void requireThrowsForNullInsteadOfNpe() {
        // 旧实现只抛 NullPointerException("Integer")，原始值丢失
        try {
            IntegerGetter.require(null);
            fail("expect SpringLangException");
        } catch (SpringLangException e) {
            assertTrue(e.getMessage().contains("not Integer"));
        }
    }

    @Test
    public void optionalFallsBackForBlankAndDirty() {
        assertNull(IntegerGetter.optional(""));
        assertEquals(Integer.valueOf(0), IntegerGetter.optional("", 0));
        assertEquals(Integer.valueOf(0), IntegerGetter.optional("12a", 0));
        assertEquals(Integer.valueOf(7), IntegerGetter.optional("7", 0));
        // 带空白的输入仍走默认值：trim 属第二档，本轮未开
        assertEquals(Integer.valueOf(0), IntegerGetter.optional(" 7 ", 0));
    }
}
