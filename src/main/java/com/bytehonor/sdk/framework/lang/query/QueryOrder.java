package com.bytehonor.sdk.framework.lang.query;

import java.util.Objects;

import com.bytehonor.sdk.framework.lang.constant.ValueOperator;

/**
 * 单条排序项：列名 + 排序方向。不可变。
 *
 * @author lijianqiang
 */
public final class QueryOrder {

    private final String column;

    private final String sorter;

    private QueryOrder(String column, String sorter) {
        this.column = column;
        this.sorter = sorter;
    }

    public static QueryOrder of(String column, String sorter) {
        Objects.requireNonNull(column, "column");
        Objects.requireNonNull(sorter, "sorter");
        return new QueryOrder(column, sorter);
    }

    public static QueryOrder desc(String column) {
        return of(column, ValueOperator.DESC.opt());
    }

    public static QueryOrder asc(String column) {
        return of(column, ValueOperator.ASC.opt());
    }

    public String getColumn() {
        return column;
    }

    public String getSorter() {
        return sorter;
    }
}
