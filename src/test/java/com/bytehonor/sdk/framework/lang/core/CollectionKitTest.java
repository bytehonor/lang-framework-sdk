package com.bytehonor.sdk.framework.lang.core;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

public class CollectionKitTest {

    @Test
    public void isEmptyHandlesNullAndEmpty() {
        assertTrue(CollectionKit.isEmpty(null));
        assertTrue(CollectionKit.isEmpty(new ArrayList<String>()));

        List<String> items = new ArrayList<String>();
        items.add("a");
        assertFalse(CollectionKit.isEmpty(items));
    }
}
