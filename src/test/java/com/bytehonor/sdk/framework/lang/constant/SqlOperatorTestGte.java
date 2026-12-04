package com.bytehonor.sdk.framework.lang.constant;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class SqlOperatorTestGte {

    @Test
    public void test() {
        assertTrue(SqlOperator.EGT == SqlOperator.keyOf("gte"));
        assertTrue(SqlOperator.ELT == SqlOperator.keyOf("lte"));
    }

}
