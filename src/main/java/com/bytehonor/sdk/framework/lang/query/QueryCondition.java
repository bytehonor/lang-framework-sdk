package com.bytehonor.sdk.framework.lang.query;

import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

import com.bytehonor.sdk.framework.lang.bean.FieldNameKit;
import com.bytehonor.sdk.framework.lang.bean.Getters;
import com.bytehonor.sdk.framework.lang.bean.function.ClassGetter;
import com.bytehonor.sdk.framework.lang.bean.function.GetBoolean;
import com.bytehonor.sdk.framework.lang.bean.function.GetDouble;
import com.bytehonor.sdk.framework.lang.bean.function.GetInteger;
import com.bytehonor.sdk.framework.lang.bean.function.GetLong;
import com.bytehonor.sdk.framework.lang.bean.function.GetString;
import com.bytehonor.sdk.framework.lang.constant.HttpConstants;
import com.bytehonor.sdk.framework.lang.constant.ValueOperator;
import com.bytehonor.sdk.framework.lang.constant.ValueKind;
import com.bytehonor.sdk.framework.lang.core.CollectionKit;

/**
 * 查询条件 DSL 入口：组合分页（{@link QueryPager}）、过滤（{@link QueryFilterSet}）与排序（{@link QueryOrderSet}），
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

    private final QueryPager pager;

    private final QueryFilterSet filterSet;

    private final QueryOrderSet orderSet;

    private QueryCondition(QueryPager pager) {
        Objects.requireNonNull(pager, "pager");

        this.pager = pager;
        this.filterSet = QueryFilterSet.plain();
        this.orderSet = QueryOrderSet.plain();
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
        return create(QueryPager.of(offset, limit));
    }

    public static QueryCondition create(QueryPager pager) {
        return new QueryCondition(pager);
    }

    /**
     * 追加一个过滤项。
     *
     * @param filter 过滤项
     * @return 当前对象
     */
    public QueryCondition filter(QueryFilter filter) {
        this.filterSet.with(filter);
        return this;
    }

    public QueryCondition filters(List<QueryFilter> list) {
        if (CollectionKit.isEmpty(list)) {
            return this;
        }
        for (QueryFilter item : list) {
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
        return filter(QueryFilter.eq(columnOf(getter), value));
    }

    public <T> QueryCondition eq(GetLong<T> getter, Long value) {
        return filter(QueryFilter.eq(columnOf(getter), value));
    }

    public <T> QueryCondition eq(GetInteger<T> getter, Integer value) {
        return filter(QueryFilter.eq(columnOf(getter), value));
    }

    public <T> QueryCondition eq(GetBoolean<T> getter, Boolean value) {
        return filter(QueryFilter.eq(columnOf(getter), value));
    }

    /**
     * 不等于
     */
    public <T> QueryCondition neq(GetString<T> getter, String value) {
        return filter(QueryFilter.neq(columnOf(getter), value));
    }

    public <T> QueryCondition neq(GetLong<T> getter, Long value) {
        return filter(QueryFilter.neq(columnOf(getter), value));
    }

    public <T> QueryCondition neq(GetInteger<T> getter, Integer value) {
        return filter(QueryFilter.neq(columnOf(getter), value));
    }

    public <T> QueryCondition neq(GetBoolean<T> getter, Boolean value) {
        return filter(QueryFilter.neq(columnOf(getter), value));
    }

    /**
     * 大于
     */
    public <T> QueryCondition gt(GetLong<T> getter, Long value) {
        return filter(QueryFilter.gt(columnOf(getter), value));
    }

    public <T> QueryCondition gt(GetInteger<T> getter, Integer value) {
        return filter(QueryFilter.gt(columnOf(getter), value));
    }

    public <T> QueryCondition gt(GetDouble<T> getter, Double value) {
        return filter(QueryFilter.gt(columnOf(getter), value));
    }

    /**
     * 大于等于
     */
    public <T> QueryCondition egt(GetLong<T> getter, Long value) {
        return filter(QueryFilter.egt(columnOf(getter), value));
    }

    public <T> QueryCondition egt(GetInteger<T> getter, Integer value) {
        return filter(QueryFilter.egt(columnOf(getter), value));
    }

    /**
     * 小于
     */
    public <T> QueryCondition lt(GetLong<T> getter, Long value) {
        return filter(QueryFilter.lt(columnOf(getter), value));
    }

    public <T> QueryCondition lt(GetInteger<T> getter, Integer value) {
        return filter(QueryFilter.lt(columnOf(getter), value));
    }

    public <T> QueryCondition lt(GetDouble<T> getter, Double value) {
        return filter(QueryFilter.lt(columnOf(getter), value));
    }

    /**
     * 小于等于
     */
    public <T> QueryCondition elt(GetLong<T> getter, Long value) {
        return filter(QueryFilter.elt(columnOf(getter), value));
    }

    public <T> QueryCondition elt(GetInteger<T> getter, Integer value) {
        return filter(QueryFilter.elt(columnOf(getter), value));
    }

    public <T> QueryCondition like(GetString<T> getter, String value) {
        return filter(QueryFilter.like(columnOf(getter), value));
    }

    public <T> QueryCondition likeLeft(GetString<T> getter, String value) {
        return filter(QueryFilter.likeLeft(columnOf(getter), value));
    }

    public <T> QueryCondition likeRight(GetString<T> getter, String value) {
        return filter(QueryFilter.likeRight(columnOf(getter), value));
    }

    public <T> QueryCondition in(GetString<T> getter, Collection<String> value) {
        return filter(QueryFilter.inValues(columnOf(getter), value, ValueKind.STRING));
    }

    public <T> QueryCondition in(GetLong<T> getter, Collection<Long> value) {
        return filter(QueryFilter.inValues(columnOf(getter), value, ValueKind.LONG));
    }

    public <T> QueryCondition in(GetInteger<T> getter, Collection<Integer> value) {
        return filter(QueryFilter.inValues(columnOf(getter), value, ValueKind.INTEGER));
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

    /**
     * 追加一个排序项。
     *
     * @param order 排序项
     * @return 当前对象
     */
    public QueryCondition order(QueryOrder order) {
        this.orderSet.with(order);
        return this;
    }

    public QueryCondition orders(List<QueryOrder> list) {
        if (CollectionKit.isEmpty(list)) {
            return this;
        }
        for (QueryOrder item : list) {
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
     * @param counted true 表示需要总数
     * @return 当前对象
     */
    public QueryCondition counted(boolean counted) {
        this.pager.setCounted(counted);
        return this;
    }

    public boolean countRequired() {
        return this.pager.isCounted();
    }

    public QueryPager getPager() {
        return pager;
    }

    public QueryOrderSet getOrderSet() {
        return orderSet;
    }

    public QueryFilterSet getFilterSet() {
        return filterSet;
    }

    public <T> boolean has(ClassGetter<T, ?> getter) {
        return filterSet.contains(columnOf(getter));
    }

    public boolean canFilter() {
        return filterSet.canFilter();
    }

    public <T> String getString(GetString<T> getter, String operator) {
        return filterSet.getString(columnOf(getter), operator);
    }

    public <T> String getStringEq(GetString<T> getter) {
        return getString(getter, ValueOperator.EQ.code());
    }

    public static <T> String columnOf(ClassGetter<T, ?> getter) {
        Objects.requireNonNull(getter, "getter");
        String lambdaClassName = getter.getClass().getName();
        return KEY_CACHE.computeIfAbsent(lambdaClassName, ignored -> FieldNameKit.toColumn(Getters.field(getter)));
    }

    private <T> QueryCondition orderBy(ClassGetter<T, ?> getter, boolean desc, boolean onlyIfEmpty) {
        if (onlyIfEmpty && canOrder()) {
            return this;
        }
        String column = columnOf(getter);
        if (desc) {
            this.orderSet.desc(column);
        } else {
            this.orderSet.asc(column);
        }
        return this;
    }
}
