package com.bytehonor.sdk.framework.lang.query;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.bytehonor.sdk.framework.lang.constant.HttpConstants;

public class PagerTest {

    @Test
    public void of_shouldNormalizeNegativeOffset() {
        Pager pager = Pager.of(-10, 5);

        assertEquals(HttpConstants.OFFSET_DEF, pager.getOffset());
    }

    @Test
    public void of_shouldKeepLimitNon() {
        Pager pager = Pager.of(0, HttpConstants.LIMIT_NON);

        assertEquals(HttpConstants.LIMIT_NON, pager.getLimit());
    }

    @Test
    public void of_shouldNormalizeInvalidLimitToDefault() {
        Pager pager = Pager.of(0, 0);

        assertEquals(HttpConstants.LIMIT_DEF, pager.getLimit());
    }
}
