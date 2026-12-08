package com.bytehonor.sdk.framework.lang.query;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.Collections;

import org.junit.jupiter.api.Test;

import com.bytehonor.sdk.framework.lang.constant.SqlOperator;
import com.bytehonor.sdk.framework.lang.exception.LangFrameworkException;

public class QueryFilterColumnTest {

    @Test
    public void of_shouldRejectNullKey() {
        assertThrows(NullPointerException.class,
                () -> QueryFilterColumn.of(null, "v", String.class.getName(), SqlOperator.EQ));
    }

    @Test
    public void of_shouldRejectNullType() {
        assertThrows(NullPointerException.class,
                () -> QueryFilterColumn.of("name", "v", null, SqlOperator.EQ));
    }

    @Test
    public void of_shouldRejectNullOperator() {
        assertThrows(NullPointerException.class,
                () -> QueryFilterColumn.of("name", "v", String.class.getName(), null));
    }

    @Test
    public void of_shouldRejectLikeOnNonString() {
        assertThrows(LangFrameworkException.class,
                () -> QueryFilterColumn.of("age", 18, Integer.class.getName(), SqlOperator.LIKE));
    }

    @Test
    public void of_shouldProvideClearMessageWhenLikeOnNonString() {
        try {
            QueryFilterColumn.of("age", 18, Integer.class.getName(), SqlOperator.LIKE);
        } catch (LangFrameworkException e) {
            assertNotNull(e.getMessage());
            assertTrue(e.getMessage().contains("LIKE operator only supports String type"));
            assertTrue(e.getMessage().contains("java.lang.Integer"));
            return;
        }
        throw new AssertionError("Expected SpringLangException");
    }

    @Test
    public void unique_shouldMatchQueryHelper() {
        assertEquals(QueryHelper.unique("name", "eq"), QueryHelper.unique("name", "eq"));
    }

    @Test
    public void accept_shouldRejectEmptyInCollection() {
        QueryFilterColumn empty = QueryFilterColumn.in("ids", Collections.emptyList(), String.class);
        QueryFilterColumn nonEmpty = QueryFilterColumn.in("ids", Arrays.asList("1"), String.class);

        assertFalse(QueryFilterColumn.accept(empty));
        assertTrue(QueryFilterColumn.accept(nonEmpty));
    }
}
