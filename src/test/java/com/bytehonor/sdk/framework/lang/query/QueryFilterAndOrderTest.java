package com.bytehonor.sdk.framework.lang.query;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class QueryFilterAndOrderTest {

    @Test
    public void getString_shouldFindByOperator() {
        QueryFilter filter = QueryFilter.plain()
                .with(QueryFilterColumn.eq("name", "alice"))
                .with(QueryFilterColumn.like("name", "ali"));

        assertEquals(filter.getString("name", "eq"), "alice");
        assertEquals(filter.getString("name", "like"), "ali");
        assertEquals(filter.getString("name", "gt"), "");
    }

    @Test
    public void getString_shouldReturnEmptyForNullOrBlankOperator() {
        QueryFilter filter = QueryFilter.plain().with(QueryFilterColumn.eq("name", "alice"));

        assertEquals(filter.getString("name", null), "");
        assertEquals(filter.getString("name", ""), "");
    }

    @Test
    public void getString_shouldKeepFirstWhenDuplicateOperator() {
        QueryFilter filter = QueryFilter.plain()
                .with(QueryFilterColumn.eq("name", "first"))
                .with(QueryFilterColumn.eq("name", "second"));

        assertEquals(filter.getString("name", "eq"), "first");
    }

    @Test
    public void with_shouldIgnoreNullColumn() {
        QueryOrder order = QueryOrder.plain().with(null);

        assertTrue(order.getColumns().isEmpty());
    }
}
