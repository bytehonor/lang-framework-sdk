package com.bytehonor.sdk.framework.lang.bean;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SerializedLambdaKitTest {

    private static final Logger LOG = LoggerFactory.getLogger(SerializedLambdaKitTest.class);

    @Test
    public void test() {
        String name = SerializedLambdaKit.getFieldName(Student::getUpdateAt);
        LOG.info("test:{}", name);

        assertTrue("updateAt".equals(name), "test");
    }

    @Test
    public void test2() {
        String name = SerializedLambdaKit.getFieldName(Student::isVeryRich);
        LOG.info("test2:{}", name);

        assertTrue("veryRich".equals(name), "test2");
    }
}
