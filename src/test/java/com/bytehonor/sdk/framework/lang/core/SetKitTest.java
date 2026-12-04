package com.bytehonor.sdk.framework.lang.core;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.Test;

public class SetKitTest {

    @Test
    public void isEmptyHandlesNullAndEmpty() {
        assertTrue(SetKit.isEmpty(null));
        assertTrue(SetKit.isEmpty(new HashSet<String>()));

        Set<String> items = new HashSet<String>();
        items.add("a");
        assertFalse(SetKit.isEmpty(items));
    }

    @Test
    public void safeTurnsNullIntoEmptySet() {
        Set<String> safe = SetKit.safe(null);
        assertTrue(safe.isEmpty());
        try {
            safe.add("a");
            fail("expect UnsupportedOperationException");
        } catch (UnsupportedOperationException e) {
            // 返回不可变空集合：调用方要写入需自行包装
        }
    }

    @Test
    public void safeReturnsSameInstanceWhenNotNull() {
        Set<String> items = new HashSet<String>();
        items.add("a");
        assertSame(items, SetKit.safe(items));
    }
}
