package com.bytehonor.sdk.framework.lang.query;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.bytehonor.sdk.framework.lang.core.CollectionKit;
import com.bytehonor.sdk.framework.lang.core.StringKit;

/**
 * 排序项集合，按添加顺序保存 {@link ColumnOrder}。
 *
 * @author lijianqiang
 */
public final class OrderSet {

    private final List<ColumnOrder> orders;

    public OrderSet() {
        this.orders = new ArrayList<ColumnOrder>();
    }

    public static OrderSet plain() {
        return new OrderSet();
    }

    public OrderSet desc(String column) {
        Objects.requireNonNull(column, "column");
        return with(ColumnOrder.desc(column));
    }

    public OrderSet asc(String column) {
        Objects.requireNonNull(column, "column");
        return with(ColumnOrder.asc(column));
    }

    public OrderSet with(ColumnOrder order) {
        if (order == null) {
            return this;
        }
        if (StringKit.isEmpty(order.getColumn()) || StringKit.isEmpty(order.getSorter())) {
            return this;
        }
        this.orders.add(order);
        return this;
    }

    public List<ColumnOrder> getOrders() {
        return orders;
    }

    public boolean canOrder() {
        return !CollectionKit.isEmpty(orders);
    }
}
