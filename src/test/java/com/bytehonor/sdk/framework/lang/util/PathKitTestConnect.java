package com.bytehonor.sdk.framework.lang.util;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Tag("network")
public class PathKitTestConnect {

    private static final Logger LOG = LoggerFactory.getLogger(PathKitTestConnect.class);

    @Test
    public void testConnectDirWhitEnd() {
        String rootDir = "/dir/";
        String sub1 = "name";
        String sub2 = "name";
        String sub3 = "/name";
        String sub4 = "/name/";
        String target = "/dir/name/";
        boolean res1 = target.equals(PathKit.connectWithEnd(rootDir, sub1));
        boolean res2 = target.equals(PathKit.connectWithEnd(rootDir, sub2));
        boolean res3 = target.equals(PathKit.connectWithEnd(rootDir, sub3));
        boolean res4 = target.equals(PathKit.connectWithEnd(rootDir, sub4));
        boolean res = res1 && res2 && res3 && res4;
        assertTrue(res, "*testConnectDirWhitEnd*");
    }

    @Test
    public void testConnectPath() {
        String rootDir = "/dir/";
        String sub1 = "name";
        String sub2 = "name";
        String sub3 = "/name";
        String target = "/dir/name";
        boolean res1 = target.equals(PathKit.connect(rootDir, sub1));
        boolean res2 = target.equals(PathKit.connect(rootDir, sub2));
        boolean res3 = target.equals(PathKit.connect(rootDir, sub3));

        LOG.info("{}, {}, {}", res1, res2, res3);
        boolean res = res1 && res2 && res3;
        assertTrue(res, "*testConnectPath*");
    }
}
