package com.bytehonor.sdk.framework.lang.query;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.bytehonor.sdk.framework.lang.constant.PageLimits;

public class QueryPagerTest {

    @Test
    public void of_shouldNormalizeNegativeOffset() {
        QueryPager pager = QueryPager.of(-10, 5);

        assertEquals(PageLimits.OFFSET_DEF, pager.getOffset());
    }

    @Test
    public void of_shouldKeepLimitNon() {
        QueryPager pager = QueryPager.of(0, PageLimits.LIMIT_NON);

        assertEquals(PageLimits.LIMIT_NON, pager.getLimit());
    }

    @Test
    public void of_shouldNormalizeInvalidLimitToDefault() {
        QueryPager pager = QueryPager.of(0, 0);

        assertEquals(PageLimits.LIMIT_DEF, pager.getLimit());
    }
}
