package com.bytehonor.sdk.framework.lang.text;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.bytehonor.sdk.framework.lang.core.StringKit;

public class StringKitTest {

    @Test
    public void testIsBlank() {
        assertTrue(StringKit.isBlank(null));
        assertTrue(StringKit.isBlank(""));
        assertTrue(StringKit.isBlank("   "));
        assertTrue(StringKit.isBlank(" \t\n"));
        assertFalse(StringKit.isBlank(" a "));
    }

    @Test
    public void testNotEmptyAndNotBlank() {
        // isEmpty 只看「有没有字符」，isBlank 连空白一起判缺失
        assertFalse(StringKit.isNotEmpty(null));
        assertFalse(StringKit.isNotEmpty(""));
        assertTrue(StringKit.isNotEmpty(" "));
        assertTrue(StringKit.isNotEmpty(" a "));

        assertFalse(StringKit.isNotBlank(null));
        assertFalse(StringKit.isNotBlank(" "));
        assertTrue(StringKit.isNotBlank(" a "));
    }

    @Test
    public void testCamelToUnderline() {
        boolean ok1 = StringKit.camelToUnderline("AbbbCddd").equals("abbb_cddd");
        boolean ok2 = StringKit.camelToUnderline("Abbbcddd").equals("abbbcddd");
        boolean ok3 = StringKit.camelToUnderline("abbbC").equals("abbb_c");
        boolean ok4 = StringKit.camelToUnderline("abbbc").equals("abbbc");
        assertTrue(ok1 && ok2 && ok3 && ok4, "test");
    }

    @Test
    public void testCamelToUnderline2() {
        boolean ok1 = StringKit.camelToUnderline("Ab_bbCddd").equals("ab_bb_cddd");
        boolean ok2 = StringKit.camelToUnderline("A!@#bbbcddd").equals("a!@#bbbcddd");
        boolean ok3 = StringKit.camelToUnderline("ab bbC").equals("ab bb_c");
        boolean ok4 = StringKit.camelToUnderline("abbbc").equals("abbbc");
        assertTrue(ok1 && ok2 && ok3 && ok4, "test");
    }
}
