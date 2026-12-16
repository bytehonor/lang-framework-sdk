package com.bytehonor.sdk.framework.lang.text;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;

import com.bytehonor.sdk.framework.lang.constant.CharConstants;

public class TextSplitterOptimizedTest {

    @Test
    public void split_shouldNormalizeChineseCommaAndSkipEmptyParts() {
        String src = "aaa,bbb ，c cc,ddd，d，，   ，，,,,x";
        List<String> parts = TextSplitter.split(src);
        assertEquals(Arrays.asList("aaa", "bbb ", "c cc", "ddd", "d", "   ", "x"), parts);
    }

    @Test
    public void splitWithBlank_shouldSkipRepeatedAndBoundaryBlanks() {
        String text = " 1 a bc def       adsfasdfasdf ";
        List<String> parts = TextSplitter.splitWithBlank(text);
        assertEquals(Arrays.asList("1", "a", "bc", "def", "adsfasdfasdf"), parts);
    }

    @Test
    public void split_shouldReturnSinglePartWhenNoDelimiter() {
        assertEquals(Arrays.asList("aaaaa"), TextSplitter.split("aaaaa"));
    }

    @Test
    public void split_shouldReturnEmptyForNullOrBlankInput() {
        assertTrue(TextSplitter.split((String) null).isEmpty());
        assertTrue(TextSplitter.split("").isEmpty());
    }

    @Test
    public void toSet_shouldUseSameDelimiterRulesAsSplit() {
        Set<String> parts = TextSplitter.toSet("a  b a ", CharConstants.BLANK);
        assertEquals(new HashSet<>(Arrays.asList("a", "b")), parts);
    }
}
