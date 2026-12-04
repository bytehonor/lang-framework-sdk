package com.bytehonor.sdk.framework.lang.query;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.bytehonor.sdk.framework.lang.core.meta.Student;

public class QueryConditionTest {

    @Test
    public void test() {
        QueryCondition condition = QueryCondition.and().eq(Student::getCreateAt, 0L).gt(Student::getAge, 1);

        assertTrue(condition.has(Student::getCreateAt), "*testTime*");
    }
}
