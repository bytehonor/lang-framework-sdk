package com.bytehonor.sdk.framework.lang.match;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TextMatcherTest {

    private static final Logger LOG = LoggerFactory.getLogger(TextMatcherTest.class);

    @Test
    public void test1() {
        TextMatcher matcher = TextMatcher.plain().exclude("one").exclude("two").include("three")
                .include("four", "five");
        LOG.info("test1 matcher:{}", matcher);

        List<Boolean> list = new ArrayList<Boolean>();
        list.add(matcher.match("one two three four five") == false);
        list.add(matcher.match("one     three four five") == false);
        list.add(matcher.match("    two three four five") == false);
        list.add(matcher.match("        three four five"));
        list.add(matcher.match("        thre  four five"));
        list.add(matcher.match("        thre  fou  five") == false);
        list.add(matcher.match("        three fou  five"));
        list.add(matcher.match("        three fou  fiv"));

        boolean isOk = true;
        for (Boolean res : list) {
            isOk = isOk && res;
            LOG.info("test1 {}", res);
        }
        assertTrue(isOk, "test1");
    }

    @Test
    public void test2() {
        TextMatcher matcher = TextMatcher.plain().exclude("one").exclude("two").exclude("three", "four")
                .include("five");
        LOG.info("test2 matcher:{}", matcher);

        List<Boolean> list = new ArrayList<Boolean>();
        list.add(matcher.match("one two three four five") == false);
        list.add(matcher.match("one     three four five") == false);
        list.add(matcher.match("    two three four five") == false);
        list.add(matcher.match("        three four five") == false);
        list.add(matcher.match("        thre  four five"));
        list.add(matcher.match("        thre  fou  five"));
        list.add(matcher.match("        three fou  five"));
        list.add(matcher.match("        three fou  fiv") == false);
        list.add(matcher.match("one tw  thre  four five") == false);

        boolean isOk = true;
        for (Boolean res : list) {
            isOk = isOk && res;
            LOG.info("test2 {}", res);
        }
        assertTrue(isOk, "test2");
    }

    @Test
    public void test3() {

        TextMatcher matcher = TextMatcher.plain().exclude("拒绝").exclude("双否", "双拒").include("满足");
        LOG.info("test3 matcher:{}", matcher);

        List<Boolean> list = new ArrayList<Boolean>();
        list.add(matcher.match("拒绝双否双拒满足") == false);
        list.add(matcher.match("拒绝双否双拒满足") == false);
        list.add(matcher.match("只有一个中文满足"));
        list.add(matcher.match("有拒绝和满足") == false);

        boolean isOk = true;
        for (Boolean res : list) {
            isOk = isOk && res;
            LOG.info("test3 {}", res);
        }
        assertTrue(isOk, "test3");
    }

    @Test
    public void test4() {
        String text = "这是中文english夹杂 在一起的text";
        String prepare = TextMatcher.prepare(text);
        LOG.info("test4 prepare:({})", prepare);

        assertTrue("这是中文 english 夹杂 在一起的 text".equals(prepare), "test4");
    }

    @Test
    public void test5() {
        String text = "这是中文english夹杂 在一起的text";
        Set<String> words = TextMatcher.plain().words(text);
        LOG.info("test5 words:({})", words);
        assertTrue(words.contains("english") && words.contains("中文"), "test5");
    }

    @Test
    public void test6() {
        String text = "这是中文english还有123456789夹杂 在一起的text";
        String prepare = TextMatcher.prepare(text);
        LOG.info("test6 prepare:({})", prepare);

        assertTrue("这是中文 english 还有 123456789 夹杂 在一起的 text".equals(prepare), "test6");
    }

    @Test
    public void test7() {
        String text = "这是中文English还有123456789夹杂 在一起的tEXt";
        Set<String> words = TextMatcher.plain(2, 3).words(text);
        LOG.info("test7 words:({})", words);
        assertTrue(words.contains("english") && words.contains("123456789"), "test7");
    }

    @Test
    public void test8() {
        String text = "🚨 🚨 🚨 🚨 🚨 🚨 🚨 🚨 🚨 🚨4,500,000,00 #USDT transferred from Tether Treasury to #Bitfinex";
        String prepare = TextMatcher.prepare(text);
        LOG.info("test8 prepare:({})", prepare);

        assertTrue("4 500 000 00 usdt transferred from tether treasury to bitfinex".equals(prepare), "test8");
    }

    @Test
    public void test9() {
        TextMatcher matcher = TextMatcher.plain().include("web3");
        LOG.info("test9 matcher:{}", matcher);

        List<Boolean> list = new ArrayList<Boolean>();
        list.add(matcher.match("one two three four web3"));
        list.add(matcher.match("one     three four web2") == false);
        list.add(matcher.match("    two three four Web3"));
        list.add(matcher.match("        three four five") == false);
        list.add(matcher.match("        thre  four weB3"));
        list.add(matcher.match("中文WEB3的新闻"));

        boolean isOk = true;
        for (Boolean res : list) {
            isOk = isOk && res;
            LOG.info("test9 {}", res);
        }
        assertTrue(isOk, "test9");
    }

    @Test
    public void test10() {
        String text = "中a";
        String prepare = TextMatcher.prepare(text);
        LOG.info("test10 prepare:({})", prepare);
        assertTrue("中 a".equals(prepare), "test10");
    }

    @Test
    public void test11() {
        TextMatcher matcher = TextMatcher.plain().exclude("one");
        LOG.info("test11 matcher:{}", matcher);
        assertTrue(matcher.match("one two three") == false, "test11");
    }
    
    @Test
    public void test12() {
        String text = "这是中文English还有123456789夹杂 在一起的tEXt";
        Set<String> words = TextMatcher.plain(1, 1).words(text);
        LOG.info("test12 words:({})", words);
        assertTrue(words.contains("english") && words.contains("123456789"), "test12");
        assertTrue(words.contains("这"));
        assertTrue(words.contains("text"));
    }
}
