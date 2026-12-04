package com.bytehonor.sdk.framework.lang.match;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.bytehonor.sdk.framework.lang.exception.SpringLangException;
import com.google.common.collect.Sets;

public class WordFilterTest {

    private static final Logger LOG = LoggerFactory.getLogger(WordFilterTest.class);

    @Test
    public void test1() {
        WordFilter matcher = WordFilter.of("one    ", "     two");
        LOG.info("matcher:{}", matcher);

        boolean isOk1 = matcher.match(Sets.newHashSet("one", "two"));
        boolean isOk2 = matcher.match(Sets.newHashSet("one")) == false;
        boolean isOk3 = matcher.match(Sets.newHashSet("two")) == false;
        boolean isOk4 = matcher.match(Sets.newHashSet("one", "two", "three"));
        boolean isOk5 = matcher.match(Sets.newHashSet("one1", "two", "three")) == false;

        LOG.info("test1 {}, {}, {}, {}, {}", isOk1, isOk2, isOk3, isOk4, isOk5);
        assertTrue(isOk1 && isOk2 && isOk3 && isOk4 && isOk5, "test1");
    }

    @Test
    public void test2() {
        boolean isOk = true;
        try {
            WordFilter matcher = WordFilter.of("", "asdfasf");
            LOG.info("test2 matcher:{}", matcher);
        } catch (Exception e) {
            isOk = false;
            LOG.error("test2", e);
        }
        assertTrue(isOk, "test2");
    }

    @Test
    public void test3() {
        assertThrows(SpringLangException.class, () -> WordFilter.of("  ", ""));
    }

    @Test
    public void test4() {
        assertEquals(WordFilter.format(" WeB3 "), "web3");
    }
}
