package com.bytehonor.sdk.framework.lang.constant;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ValueOperatorTest {

    private static final Logger LOG = LoggerFactory.getLogger(ValueOperatorTest.class);

    @Test
    public void test() {
        for (ValueOperator item : ValueOperator.values()) {
            LOG.info("key:{}, name:{}, to:{}", item.code(), item.name(), item);
        }

    }

}
