package com.bytehonor.sdk.framework.lang.text;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.bytehonor.sdk.framework.lang.constant.CharConstants;

public class TextSplitterTest {

    private static final Logger LOG = LoggerFactory.getLogger(TextSplitterTest.class);

    @Test
    public void test() {
        String src = "aaa,bbb ，c cc,ddd，d，，   ，，,,,x";
        List<String> parts = TextSplitter.split(src);
        for (String s : parts) {
            LOG.info("0:({})", s);
        }

        assertTrue(true, "*test*");
    }

    @Test
    public void testSplitString() {
        String src = " 1 a bc def       adsfasdfasdf ";
        List<String> list = TextSplitter.splitWithBlank(src);
        for (String s : list) {
            LOG.info("1.({})", s);
        }
        String[] arr = src.split(" ");
        for (String s : arr) {
            LOG.info("2.({})", s);
        }

        int total = 1000000;
        long start1 = System.nanoTime();
        for (int i = 0; i < total; i++) {
            TextSplitter.split(src, CharConstants.BLANK);
        }
        long cost1 = System.nanoTime() - start1;

        long start2 = System.nanoTime();
        for (int i = 0; i < total; i++) {
            src.split(" ");
        }
        long cost2 = System.nanoTime() - start2;

        LOG.info("cost1:{}, cost2:{}, diff:{}", cost1, cost2, (cost1 - cost2));
        assertTrue(true, "*testSplitString*");
    }

    @Test
    public void test3() {
        String src = "aaaaa";
        List<String> parts = TextSplitter.split(src);
        for (String s : parts) {
            LOG.info("test3:({})", s);
        }

        assertTrue(true, "*test*");
    }

}
