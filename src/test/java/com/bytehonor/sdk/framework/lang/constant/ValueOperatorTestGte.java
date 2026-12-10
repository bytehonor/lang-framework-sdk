package com.bytehonor.sdk.framework.lang.constant;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class ValueOperatorTestGte {

    @Test
    public void test() {
        assertTrue(ValueOperator.EGT == ValueOperator.codeOf("gte"));
        assertTrue(ValueOperator.ELT == ValueOperator.codeOf("lte"));
    }

}
