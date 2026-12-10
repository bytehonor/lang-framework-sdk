package com.bytehonor.sdk.framework.lang.query;

import java.util.Objects;

/**
 * 单条排序项：列名 + 排序方向。不可变。
 *
 * @author lijianqiang
 */
public final class QueryOrder {

    /**
     * 升序排序方向，渲染层按此文本拼接 SQL。
     */
    private static final String SORT_ASC = "ASC";

    /**
     * 降序排序方向。
     */
    private static final String SORT_DESC = "DESC";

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
        return of(column, SORT_DESC);
    }

    public static QueryOrder asc(String column) {
        return of(column, SORT_ASC);
    }

    public String getColumn() {
        return column;
    }

    public String getSorter() {
        return sorter;
    }
}
