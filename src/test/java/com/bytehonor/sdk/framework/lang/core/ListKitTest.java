package com.bytehonor.sdk.framework.lang.core;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

public class ListKitTest {

    @Test
    public void isEmptyHandlesNullAndEmpty() {
        assertTrue(ListKit.isEmpty(null));
        assertTrue(ListKit.isEmpty(new ArrayList<String>()));

        List<String> items = new ArrayList<String>();
        items.add("a");
        assertFalse(ListKit.isEmpty(items));
    }

    @Test
    public void safeTurnsNullIntoEmptyList() {
        List<String> safe = ListKit.safe(null);
        assertTrue(safe.isEmpty());
        try {
            safe.add("a");
            fail("expect UnsupportedOperationException");
        } catch (UnsupportedOperationException e) {
            // 返回不可变空列表：调用方要写入需自行包装
        }
    }

    @Test
    public void safeReturnsSameInstanceWhenNotNull() {
        List<String> items = new ArrayList<String>();
        items.add("a");
        assertSame(items, ListKit.safe(items));
    }
}
