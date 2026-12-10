package com.bytehonor.sdk.framework.lang.query;

import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

import com.bytehonor.sdk.framework.lang.bean.ClassGetter;
import com.bytehonor.sdk.framework.lang.bean.FieldNameKit;
import com.bytehonor.sdk.framework.lang.bean.Getters;
import com.bytehonor.sdk.framework.lang.bean.function.GetBoolean;
import com.bytehonor.sdk.framework.lang.bean.function.GetDouble;
import com.bytehonor.sdk.framework.lang.bean.function.GetInteger;
import com.bytehonor.sdk.framework.lang.bean.function.GetLong;
import com.bytehonor.sdk.framework.lang.bean.function.GetString;
import com.bytehonor.sdk.framework.lang.constant.HttpConstants;
import com.bytehonor.sdk.framework.lang.constant.SqlOperator;
import com.bytehonor.sdk.framework.lang.constant.ValueKind;
import com.bytehonor.sdk.framework.lang.core.CollectionKit;

/**
 * 查询条件 DSL 入口：组合分页（{@link Pager}）、过滤（{@link FilterSet}）与排序（{@link OrderSet}），
 * 支持方法引用解析字段名。
 * <p>
 * 过滤项之间**固定 AND**：本类不提供 OR 组合，也不支持 AND / OR 混用。需要「任一命中」语义时，
 * 应在业务侧拆成多次查询或使用 {@code IN}，不引入第二种条件连接方式。
 * </p>
 *
 * @author lijianqiang
 *
 */
public final class QueryCondition {

    private static final int LIMIT_DEF = HttpConstants.LIMIT_DEF;

    private static final int LIMIT_NON = HttpConstants.LIMIT_NON;

    private static final ConcurrentHashMap<String, String> KEY_CACHE = new ConcurrentHashMap<String, String>();

    private final Pager pager;

    private final FilterSet filterSet;

    private final OrderSet orderSet;

    private QueryCondition(Pager pager) {
        Objects.requireNonNull(pager, "pager");

        this.pager = pager;
        this.filterSet = FilterSet.plain();
        this.orderSet = OrderSet.plain();
    }

    public static QueryCondition one() {
        return and(0, 1);
    }

    public static QueryCondition and() {
        return and(0, LIMIT_DEF);
    }

    public static QueryCondition all() {
        return and(0, LIMIT_NON);
    }

    public static QueryCondition and(int offset, int limit) {
        return create(Pager.of(offset, limit));
    }

    public static QueryCondition create(Pager pager) {
        return new QueryCondition(pager);
    }

    public QueryCondition filter(ColumnFilter column) {
        this.filterSet.with(column);
        return this;
    }

    public QueryCondition filters(List<ColumnFilter> list) {
        if (CollectionKit.isEmpty(list)) {
            return this;
        }
        for (ColumnFilter item : list) {
            filter(item);
        }
        return this;
    }

    /**
     * 等于
     *
     * @param getter 属性引用
     * @param value  真值
     * @return 当前对象
     */
    public <T> QueryCondition eq(GetString<T> getter, String value) {
        return filter(ColumnFilter.eq(key(getter), value));
    }

    public <T> QueryCondition eq(GetLong<T> getter, Long value) {
        return filter(ColumnFilter.eq(key(getter), value));
    }

    public <T> QueryCondition eq(GetInteger<T> getter, Integer value) {
        return filter(ColumnFilter.eq(key(getter), value));
    }

    public <T> QueryCondition eq(GetBoolean<T> getter, Boolean value) {
        return filter(ColumnFilter.eq(key(getter), value));
    }

    /**
     * 不等于
     */
    public <T> QueryCondition neq(GetString<T> getter, String value) {
        return filter(ColumnFilter.neq(key(getter), value));
    }

    public <T> QueryCondition neq(GetLong<T> getter, Long value) {
        return filter(ColumnFilter.neq(key(getter), value));
    }

    public <T> QueryCondition neq(GetInteger<T> getter, Integer value) {
        return filter(ColumnFilter.neq(key(getter), value));
    }

    public <T> QueryCondition neq(GetBoolean<T> getter, Boolean value) {
        return filter(ColumnFilter.neq(key(getter), value));
    }

    /**
     * 大于
     */
    public <T> QueryCondition gt(GetLong<T> getter, Long value) {
        return filter(ColumnFilter.gt(key(getter), value));
    }

    public <T> QueryCondition gt(GetInteger<T> getter, Integer value) {
        return filter(ColumnFilter.gt(key(getter), value));
    }

    public <T> QueryCondition gt(GetDouble<T> getter, Double value) {
        return filter(ColumnFilter.gt(key(getter), value));
    }

    /**
     * 大于等于
     */
    public <T> QueryCondition egt(GetLong<T> getter, Long value) {
        return filter(ColumnFilter.egt(key(getter), value));
    }

    public <T> QueryCondition egt(GetInteger<T> getter, Integer value) {
        return filter(ColumnFilter.egt(key(getter), value));
    }

    /**
     * 小于
     */
    public <T> QueryCondition lt(GetLong<T> getter, Long value) {
        return filter(ColumnFilter.lt(key(getter), value));
    }

    public <T> QueryCondition lt(GetInteger<T> getter, Integer value) {
        return filter(ColumnFilter.lt(key(getter), value));
    }

    public <T> QueryCondition lt(GetDouble<T> getter, Double value) {
        return filter(ColumnFilter.lt(key(getter), value));
    }

    /**
     * 小于等于
     */
    public <T> QueryCondition elt(GetLong<T> getter, Long value) {
        return filter(ColumnFilter.elt(key(getter), value));
    }

    public <T> QueryCondition elt(GetInteger<T> getter, Integer value) {
        return filter(ColumnFilter.elt(key(getter), value));
    }

    public <T> QueryCondition like(GetString<T> getter, String value) {
        return filter(ColumnFilter.like(key(getter), value));
    }

    public <T> QueryCondition likeLeft(GetString<T> getter, String value) {
        return filter(ColumnFilter.likeLeft(key(getter), value));
    }

    public <T> QueryCondition likeRight(GetString<T> getter, String value) {
        return filter(ColumnFilter.likeRight(key(getter), value));
    }

    public <T> QueryCondition in(GetString<T> getter, Collection<String> value) {
        return filter(ColumnFilter.inValues(key(getter), value, ValueKind.STRING));
    }

    public <T> QueryCondition in(GetLong<T> getter, Collection<Long> value) {
        return filter(ColumnFilter.inValues(key(getter), value, ValueKind.LONG));
    }

    public <T> QueryCondition in(GetInteger<T> getter, Collection<Integer> value) {
        return filter(ColumnFilter.inValues(key(getter), value, ValueKind.INTEGER));
    }

    public <T> QueryCondition desc(ClassGetter<T, ?> getter) {
        return orderBy(getter, true, false);
    }

    public <T> QueryCondition descIfNon(ClassGetter<T, ?> getter) {
        return orderBy(getter, true, true);
    }

    public <T> QueryCondition asc(ClassGetter<T, ?> getter) {
        return orderBy(getter, false, false);
    }

    public <T> QueryCondition ascIfNon(ClassGetter<T, ?> getter) {
        return orderBy(getter, false, true);
    }

    public QueryCondition order(ColumnOrder column) {
        this.orderSet.with(column);
        return this;
    }

    public QueryCondition orders(List<ColumnOrder> list) {
        if (CollectionKit.isEmpty(list)) {
            return this;
        }
        for (ColumnOrder item : list) {
            order(item);
        }
        return this;
    }

    public boolean canOrder() {
        return orderSet.canOrder();
    }

    public int offset() {
        return this.pager.getOffset();
    }

    public QueryCondition offset(int offset) {
        this.pager.setOffset(offset);
        return this;
    }

    public QueryCondition limit(int limit) {
        this.pager.setLimit(limit);
        return this;
    }

    public int limit() {
        return this.pager.getLimit();
    }

    /**
     * 设置列表查询之外是否再取一次总数。
     *
     * @param countRequired true 表示需要总数
     * @return 当前对象
     */
    public QueryCondition countRequired(boolean countRequired) {
        this.pager.setCountRequired(countRequired);
        return this;
    }

    public boolean countRequired() {
        return this.pager.countRequired();
    }

    public Pager getPager() {
        return pager;
    }

    public OrderSet getOrderSet() {
        return orderSet;
    }

    public FilterSet getFilterSet() {
        return filterSet;
    }

    public <T> boolean has(ClassGetter<T, ?> getter) {
        return filterSet.contains(key(getter));
    }

    public boolean canFilter() {
        return filterSet.canFilter();
    }

    public <T> String getString(GetString<T> getter, String operator) {
        return filterSet.getString(key(getter), operator);
    }

    public <T> String getStringEq(GetString<T> getter) {
        return getString(getter, SqlOperator.EQ.key());
    }

    public static <T> String key(ClassGetter<T, ?> getter) {
        Objects.requireNonNull(getter, "getter");
        String lambdaClassName = getter.getClass().getName();
        return KEY_CACHE.computeIfAbsent(lambdaClassName, ignored -> FieldNameKit.underline(Getters.field(getter)));
    }

    private <T> QueryCondition orderBy(ClassGetter<T, ?> getter, boolean desc, boolean onlyIfEmpty) {
        if (onlyIfEmpty && canOrder()) {
            return this;
        }
        String key = key(getter);
        if (desc) {
            this.orderSet.desc(key);
        } else {
            this.orderSet.asc(key);
        }
        return this;
    }
}
