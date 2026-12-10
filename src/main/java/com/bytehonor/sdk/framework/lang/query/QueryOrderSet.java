package com.bytehonor.sdk.framework.lang.query;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.bytehonor.sdk.framework.lang.core.CollectionKit;
import com.bytehonor.sdk.framework.lang.core.StringKit;

/**
 * 排序项集合，按添加顺序保存 {@link QueryOrder}。
 *
 * @author lijianqiang
 */
public final class QueryOrderSet {

    private final List<QueryOrder> orders;

    public QueryOrderSet() {
        this.orders = new ArrayList<QueryOrder>();
    }

    public static QueryOrderSet plain() {
        return new QueryOrderSet();
    }

    public QueryOrderSet desc(String column) {
        Objects.requireNonNull(column, "column");
        return with(QueryOrder.desc(column));
    }

    public QueryOrderSet asc(String column) {
        Objects.requireNonNull(column, "column");
        return with(QueryOrder.asc(column));
    }

    public QueryOrderSet with(QueryOrder order) {
        if (order == null) {
            return this;
        }
        if (StringKit.isEmpty(order.getColumn()) || StringKit.isEmpty(order.getSorter())) {
            return this;
        }
        this.orders.add(order);
        return this;
    }

    public List<QueryOrder> getOrders() {
        return orders;
    }

    public boolean canOrder() {
        return !CollectionKit.isEmpty(orders);
    }
}
