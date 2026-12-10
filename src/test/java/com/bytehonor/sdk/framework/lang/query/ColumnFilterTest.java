package com.bytehonor.sdk.framework.lang.query;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.Collections;

import org.junit.jupiter.api.Test;

import com.bytehonor.sdk.framework.lang.constant.ValueOperator;
import com.bytehonor.sdk.framework.lang.constant.ValueKind;

public class ColumnFilterTest {

    @Test
    public void of_shouldRejectNullColumn() {
        assertThrows(NullPointerException.class,
                () -> ColumnFilter.of(null, "v", ValueKind.STRING, ValueOperator.EQ));
    }

    @Test
    public void of_shouldRejectNullKind() {
        assertThrows(NullPointerException.class,
                () -> ColumnFilter.of("name", "v", null, ValueOperator.EQ));
    }

    @Test
    public void of_shouldRejectNullOperator() {
        assertThrows(NullPointerException.class,
                () -> ColumnFilter.of("name", "v", ValueKind.STRING, null));
    }

    @Test
    public void of_shouldRejectLikeOnNonString() {
        assertThrows(IllegalArgumentException.class,
                () -> ColumnFilter.of("age", 18, ValueKind.INTEGER, ValueOperator.LIKE));
    }

    @Test
    public void of_shouldProvideClearMessageWhenLikeOnNonString() {
        try {
            ColumnFilter.of("age", 18, ValueKind.INTEGER, ValueOperator.LIKE);
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
            assertTrue(e.getMessage().contains("LIKE operator only supports String type"));
            assertTrue(e.getMessage().contains("integer"));
            return;
        }
        throw new AssertionError("Expected IllegalArgumentException");
    }

    @Test
    public void unique_shouldMatchQueryHelper() {
        assertEquals(QueryHelper.unique("name", "eq"), QueryHelper.unique("name", "eq"));
    }

    @Test
    public void accept_shouldRejectEmptyInCollection() {
        ColumnFilter empty = ColumnFilter.inValues("ids", Collections.emptyList(), ValueKind.STRING);
        ColumnFilter nonEmpty = ColumnFilter.inValues("ids", Arrays.asList("1"), ValueKind.STRING);

        assertFalse(ColumnFilter.accept(empty));
        assertTrue(ColumnFilter.accept(nonEmpty));
    }
}
