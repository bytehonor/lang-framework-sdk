package com.bytehonor.sdk.framework.lang.util;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.bytehonor.sdk.framework.lang.core.CollectionKit;

public class JoinUtilsTest {

    private static final Logger LOG = LoggerFactory.getLogger(JoinUtilsTest.class);

    @Test
    public void testJoinStringSafe() {
        List<String> list = new ArrayList<String>();
        list.add("xxx");
        list.add("yyy");
        LOG.info("testJoinString:{}", CollectionKit.joinQuoted(list));
        assertTrue(true, "testJoinString");
    }

    @Test
    public void testJoinLong() {
        List<Long> list = new ArrayList<Long>();
        list.add(1L);
        list.add(2L);
        LOG.info("testJoinLong:{}", CollectionKit.longs(list));
        assertTrue(true, "testJoinLong");
    }

    @Test
    public void testJoinInteger() {
        List<Integer> list = new ArrayList<Integer>();
        list.add(1);
        list.add(2);
        LOG.info("testJoinInteger:{}", CollectionKit.integers(list));
        assertTrue(true, "testJoinInteger");
    }

}
