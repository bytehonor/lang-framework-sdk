package com.bytehonor.sdk.framework.lang.query;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import com.bytehonor.sdk.framework.lang.core.CollectionKit;
import com.bytehonor.sdk.framework.lang.core.StringKit;

/**
 * 过滤项集合：维护有效 {@link QueryFilter} 列表、已出现列名与「列名-操作符」唯一索引。
 * <p>
 * 与 {@link QueryFilter} 分工：本类回答「有哪些过滤项」，单个过滤项回答「哪一列、什么操作符、什么值」。
 * 不变量：进入集合的过滤项必须通过 {@link QueryFilter#accept(QueryFilter)}，因此集合内不存在空列或空值项。
 * </p>
 *
 * @author lijianqiang
 */
public final class QueryFilterSet {

    private final Set<String> columns;

    private final List<QueryFilter> filters;

    private final Map<String, QueryFilter> uniqueFilters;

    private QueryFilterSet() {
        this.columns = new HashSet<String>();
        this.filters = new ArrayList<QueryFilter>();
        this.uniqueFilters = new HashMap<String, QueryFilter>();
    }

    public static QueryFilterSet plain() {
        return new QueryFilterSet();
    }

    public List<QueryFilter> getFilters() {
        return filters;
    }

    public QueryFilterSet with(QueryFilter filter) {
        if (QueryFilter.accept(filter)) {
            this.columns.add(filter.getColumn());
            this.filters.add(filter);
            this.uniqueFilters.putIfAbsent(filter.uniqueKey(), filter);
        }
        return this;
    }

    public boolean contains(String column) {
        if (StringKit.isEmpty(column)) {
            return false;
        }
        return this.columns.contains(column);
    }

    public boolean filtered() {
        return !CollectionKit.isEmpty(filters);
    }

    /**
     * 取指定列与操作符的原始值文本，供「条件已由前端给出则不再补默认条件」这类判断使用。
     *
     * @param column   列名（下划线）
     * @param operator 操作符 key
     * @return 值文本，缺失时返回空串
     */
    public String getString(String column, String operator) {
        if (!contains(column) || StringKit.isEmpty(operator)) {
            return "";
        }
        QueryFilter filter = uniqueFilters.get(uniqueKey(column, operator));
        if (filter == null || filter.getValue() == null) {
            return "";
        }
        return Objects.toString(filter.getValue(), "");
    }

    /**
     * 生成「列名-操作符」唯一键，供同一列上不同操作符的条件分别取值。
     *
     * @param column 列名
     * @param operator 操作符 key
     * @return 唯一键
     */
    public static String uniqueKey(String column, String operator) {
        return column + "-" + operator;
    }
}
