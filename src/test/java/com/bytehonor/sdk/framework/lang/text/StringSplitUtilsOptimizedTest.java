package com.bytehonor.sdk.framework.lang.text;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;

import com.bytehonor.sdk.framework.lang.constant.CharConstants;

public class StringSplitUtilsOptimizedTest {

    @Test
    public void split_shouldNormalizeChineseCommaAndSkipEmptyParts() {
        String src = "aaa,bbb ，c cc,ddd，d，，   ，，,,,x";
        List<String> words = TextSpliter.split(src);
        assertEquals(Arrays.asList("aaa", "bbb ", "c cc", "ddd", "d", "   ", "x"), words);
    }

    @Test
    public void splitWithBlank_shouldSkipRepeatedAndBoundaryBlanks() {
        String text = " 1 a bc def       adsfasdfasdf ";
        List<String> words = TextSpliter.splitWithBlank(text);
        assertEquals(Arrays.asList("1", "a", "bc", "def", "adsfasdfasdf"), words);
    }

    @Test
    public void split_shouldReturnSinglePartWhenNoDelimiter() {
        assertEquals(Arrays.asList("aaaaa"), TextSpliter.split("aaaaa"));
    }

    @Test
    public void split_shouldReturnEmptyForNullOrBlankInput() {
        assertTrue(TextSpliter.split((String) null).isEmpty());
        assertTrue(TextSpliter.split("").isEmpty());
    }

    @Test
    public void toSet_shouldUseSameDelimiterRulesAsSplit() {
        Set<String> words = TextSpliter.toSet("a  b a ", CharConstants.BLANK);
        assertEquals(new HashSet<>(Arrays.asList("a", "b")), words);
    }
}
