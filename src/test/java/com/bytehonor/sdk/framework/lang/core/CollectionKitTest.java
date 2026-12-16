package com.bytehonor.sdk.framework.lang.core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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

    @Test
    public void isNotEmptyHandlesNullAndEmpty() {
        assertFalse(CollectionKit.isNotEmpty(null));
        assertFalse(CollectionKit.isNotEmpty(new ArrayList<String>()));

        List<String> items = new ArrayList<String>();
        items.add("a");
        assertTrue(CollectionKit.isNotEmpty(items));
    }

    @Test
    public void joinReturnsEmptyForNullOrEmptyCollection() {
        assertEquals("", CollectionKit.join(null));
        assertEquals("", CollectionKit.join(new ArrayList<String>()));
    }

    @Test
    public void joinJoinsElementsWithComma() {
        assertEquals("a", CollectionKit.join(Arrays.asList("a")));
        assertEquals("a,b,c", CollectionKit.join(Arrays.asList("a", "b", "c")));
        assertEquals(",a,", CollectionKit.join(Arrays.asList("", "a", "")));
        assertEquals("a,a", CollectionKit.join(Arrays.asList("a", "a")));
    }

    @Test
    public void joinHandlesNullElementAsNullText() {
        assertEquals("a,null,b", CollectionKit.join(Arrays.asList("a", null, "b")));
        assertEquals("null", CollectionKit.join(Arrays.asList((String) null)));
    }

    @Test
    public void joinHandlesLargeCollectionWithoutTrailingSeparator() {
        List<Integer> values = new ArrayList<Integer>();
        StringBuilder expected = new StringBuilder();
        for (int i = 0; i < 100; i++) {
            values.add(i);
            if (i > 0) {
                expected.append(',');
            }
            expected.append(i);
        }

        assertEquals(expected.toString(), CollectionKit.join(values));
    }

    @Test
    public void joinQuotedReturnsEmptyForNullOrEmptyCollection() {
        assertEquals("", CollectionKit.joinQuoted(null));
        assertEquals("", CollectionKit.joinQuoted(new ArrayList<String>()));
    }

    @Test
    public void joinQuotedWrapsEachElementWithSingleQuote() {
        assertEquals("'a'", CollectionKit.joinQuoted(Arrays.asList("a")));
        assertEquals("'a','b','c'", CollectionKit.joinQuoted(Arrays.asList("a", "b", "c")));
        assertEquals("''", CollectionKit.joinQuoted(Arrays.asList("")));
        // 当前实现仅加单引号包裹，不处理元素内部的单引号转义
        assertEquals("'o'b'", CollectionKit.joinQuoted(Arrays.asList("o'b")));
    }

    @Test
    public void joinQuotedHandlesNullElementAsNullText() {
        assertEquals("'a','null','b'", CollectionKit.joinQuoted(Arrays.asList("a", null, "b")));
    }

    @Test
    public void typedJoinHelpersDelegateToJoin() {
        assertEquals("1,2,3", CollectionKit.longs(Arrays.asList(1L, 2L, 3L)));
        assertEquals("1,2", CollectionKit.integers(Arrays.asList(1, 2)));
        assertEquals("a,null,b", CollectionKit.strings(Arrays.asList("a", null, "b")));
        assertEquals("'a','b'", CollectionKit.stringsQuoted(Arrays.asList("a", "b")));

        assertEquals("", CollectionKit.longs(null));
        assertEquals("", CollectionKit.integers(null));
        assertEquals("", CollectionKit.strings(null));
        assertEquals("", CollectionKit.stringsQuoted(null));
    }

    @Test
    public void listOfReturnsEmptyForNoArgsAndNullInput() {
        ArrayList<String> empty = CollectionKit.<String>listOf();
        assertInstanceOf(ArrayList.class, empty);
        assertTrue(empty.isEmpty());

        assertTrue(CollectionKit.<String>listOf((String[]) null).isEmpty());
        assertTrue(CollectionKit.<String>listOf((String) null).isEmpty());

        String nullValue = null;
        assertTrue(CollectionKit.<String>listOf(nullValue, nullValue).isEmpty());
    }

    @Test
    public void listOfFiltersNullsAndPreservesOrderAndDuplicates() {
        String nullValue = null;
        ArrayList<String> list = CollectionKit.listOf("a", nullValue, "b", "a", nullValue, "c");

        assertEquals(Arrays.asList("a", "b", "a", "c"), list);
    }

    @Test
    public void listOfReturnsMutableCopyIndependentOfInputArray() {
        String[] source = new String[] { "a", "b" };
        ArrayList<String> list = CollectionKit.listOf(source);

        source[0] = "changed";
        assertEquals(Arrays.asList("a", "b"), list);

        list.add("c");
        assertEquals(Arrays.asList("a", "b", "c"), list);
        assertTrue(list.remove("a"));
        assertEquals(Arrays.asList("b", "c"), list);
    }

    @Test
    public void listOfHandlesMoreThanDefaultCapacity() {
        Integer[] source = new Integer[25];
        List<Integer> expected = new ArrayList<Integer>(source.length);
        for (int i = 0; i < source.length; i++) {
            source[i] = i;
            expected.add(i);
        }

        ArrayList<Integer> list = CollectionKit.listOf(source);

        assertEquals(source.length, list.size());
        assertEquals(expected, list);
    }

    @Test
    public void setOfReturnsEmptyForNoArgsAndNullInput() {
        HashSet<String> empty = CollectionKit.<String>setOf();
        assertInstanceOf(HashSet.class, empty);
        assertTrue(empty.isEmpty());

        assertTrue(CollectionKit.<String>setOf((String[]) null).isEmpty());
        assertTrue(CollectionKit.<String>setOf((String) null).isEmpty());

        String nullValue = null;
        assertTrue(CollectionKit.<String>setOf(nullValue, nullValue).isEmpty());
    }

    @Test
    public void setOfDeduplicatesAndFiltersNulls() {
        String nullValue = null;
        HashSet<String> set = CollectionKit.setOf("a", nullValue, "b", "a", nullValue, "b");

        assertInstanceOf(HashSet.class, set);
        assertEquals(2, set.size());
        assertTrue(set.contains("a"));
        assertTrue(set.contains("b"));
        assertFalse(set.contains(null));
    }

    @Test
    public void setOfReturnsMutableCopyIndependentOfInputArray() {
        String[] source = new String[] { "a", "b", "a" };
        HashSet<String> set = CollectionKit.setOf(source);

        source[0] = "changed";
        assertEquals(Set.of("a", "b"), set);

        assertTrue(set.add("c"));
        assertTrue(set.contains("c"));
        assertTrue(set.remove("a"));
        assertFalse(set.contains("a"));
    }

    @Test
    public void setOfHandlesMoreThanDefaultCapacity() {
        Integer[] source = new Integer[32];
        for (int i = 0; i < source.length; i++) {
            source[i] = i;
        }
        source[5] = null;
        source[6] = 1; // duplicate

        HashSet<Integer> set = CollectionKit.setOf(source);

        assertEquals(30, set.size());
        assertFalse(set.contains(null));
        assertFalse(set.contains(5));
        assertFalse(set.contains(6));
        for (int i = 0; i < source.length; i++) {
            if (i != 5 && i != 6) {
                assertTrue(set.contains(i), "missing " + i);
            }
        }
    }
}
