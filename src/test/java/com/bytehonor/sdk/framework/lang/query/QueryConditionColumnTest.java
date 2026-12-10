package com.bytehonor.sdk.framework.lang.query;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.bytehonor.sdk.framework.lang.bean.meta.Student;

public class QueryConditionColumnTest {

    @Test
    public void columnOf_shouldBeStableAcrossRepeatedCalls() {
        String column1 = QueryCondition.columnOf(Student::getCreateAt);
        String column2 = QueryCondition.columnOf(Student::getCreateAt);

        assertEquals(column1, "create_at");
        assertEquals(column1, column2);
    }
}
