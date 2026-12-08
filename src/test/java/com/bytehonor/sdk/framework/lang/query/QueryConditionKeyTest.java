package com.bytehonor.sdk.framework.lang.query;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.bytehonor.sdk.framework.lang.bean.meta.Student;

public class QueryConditionKeyTest {

    @Test
    public void key_shouldBeStableAcrossRepeatedCalls() {
        String key1 = QueryCondition.key(Student::getCreateAt);
        String key2 = QueryCondition.key(Student::getCreateAt);

        assertEquals(key1, "create_at");
        assertEquals(key1, key2);
    }
}
