package com.bytehonor.sdk.framework.lang.query;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class QueryFilterSetOrderSetTest {

    @Test
    public void getString_shouldFindByOperator() {
        QueryFilterSet filter = QueryFilterSet.plain()
                .with(QueryFilter.eq("name", "alice"))
                .with(QueryFilter.like("name", "ali"));

        assertEquals(filter.getString("name", "eq"), "alice");
        assertEquals(filter.getString("name", "like"), "ali");
        assertEquals(filter.getString("name", "gt"), "");
    }

    @Test
    public void getString_shouldReturnEmptyForNullOrBlankOperator() {
        QueryFilterSet filter = QueryFilterSet.plain().with(QueryFilter.eq("name", "alice"));

        assertEquals(filter.getString("name", null), "");
        assertEquals(filter.getString("name", ""), "");
    }

    @Test
    public void getString_shouldKeepFirstWhenDuplicateOperator() {
        QueryFilterSet filter = QueryFilterSet.plain()
                .with(QueryFilter.eq("name", "first"))
                .with(QueryFilter.eq("name", "second"));

        assertEquals(filter.getString("name", "eq"), "first");
    }

    @Test
    public void with_shouldIgnoreNullOrder() {
        QueryOrderSet order = QueryOrderSet.plain().with(null);

        assertTrue(order.getOrders().isEmpty());
    }
}
