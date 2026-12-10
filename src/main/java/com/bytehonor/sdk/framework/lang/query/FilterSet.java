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
 * 过滤项集合：维护有效 {@link ColumnFilter} 列表、已出现列名与「列名-操作符」唯一索引。
 * <p>
 * 与 {@link ColumnFilter} 分工：本类回答「有哪些过滤项」，单个过滤项回答「哪一列、什么操作符、什么值」。
 * 不变量：进入集合的过滤项必须通过 {@link ColumnFilter#accept(ColumnFilter)}，因此集合内不存在空列或空值项。
 * </p>
 *
 * @author lijianqiang
 */
public final class FilterSet {

    private final Set<String> columns;

    private final List<ColumnFilter> filters;

    private final Map<String, ColumnFilter> uniqueFilters;

    private FilterSet() {
        this.columns = new HashSet<String>();
        this.filters = new ArrayList<ColumnFilter>();
        this.uniqueFilters = new HashMap<String, ColumnFilter>();
    }

    public static FilterSet plain() {
        return new FilterSet();
    }

    public List<ColumnFilter> getFilters() {
        return filters;
    }

    public FilterSet with(ColumnFilter filter) {
        if (ColumnFilter.accept(filter)) {
            this.columns.add(filter.getColumn());
            this.filters.add(filter);
            this.uniqueFilters.putIfAbsent(filter.unique(), filter);
        }
        return this;
    }

    public boolean contains(String column) {
        if (StringKit.isEmpty(column)) {
            return false;
        }
        return this.columns.contains(column);
    }

    public boolean canFilter() {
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
        ColumnFilter filter = uniqueFilters.get(QueryHelper.unique(column, operator));
        if (filter == null || filter.getValue() == null) {
            return "";
        }
        return Objects.toString(filter.getValue(), "");
    }
}
