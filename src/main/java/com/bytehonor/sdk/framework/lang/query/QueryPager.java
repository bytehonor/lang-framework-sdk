package com.bytehonor.sdk.framework.lang.query;

import com.bytehonor.sdk.framework.lang.constant.HttpConstants;

/**
 * 分页参数：offset、limit，以及是否需要总数。
 * <p>
 * {@code counted} 有两个来源，语义必须显式给出，不要依赖默认值：
 * </p>
 * <ul>
 * <li>本类默认 {@code false}：由业务代码直接构造时表示「只要本页数据」；</li>
 * <li>{@code RequestParser} 默认 {@code true}：Web 列表通常需要总数，参数 {@code count} 仅在翻页时生效。</li>
 * </ul>
 * <p>
 * {@code limit == -1} 表示不限条数（由调用方承担全量读取风险）。
 * </p>
 *
 * @author lijianqiang
 */
public final class QueryPager {

    private boolean counted;

    private int offset;

    private int limit;

    public QueryPager() {
        this.counted = false;
        this.offset = HttpConstants.OFFSET_DEF;
        this.limit = HttpConstants.LIMIT_DEF;
    }

    public static QueryPager plain() {
        return new QueryPager();
    }

    public static QueryPager of(int offset, int limit) {
        return of(false, offset, limit);
    }

    public static QueryPager of(boolean counted, int offset, int limit) {
        QueryPager model = new QueryPager();
        model.setCounted(counted);
        model.setOffset(offset);
        model.setLimit(limit);
        return model;
    }

    public boolean isCounted() {
        return counted;
    }

    public void setCounted(boolean counted) {
        this.counted = counted;
    }

    public int getOffset() {
        return offset;
    }

    public void setOffset(int offset) {
        this.offset = normalizeOffset(offset);
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = normalizeLimit(limit);
    }

    public boolean unlimited() {
        return this.limit == HttpConstants.LIMIT_NON;
    }

    private static int normalizeOffset(int offset) {
        return offset > -1 ? offset : HttpConstants.OFFSET_DEF;
    }

    private static int normalizeLimit(int limit) {
        if (limit == HttpConstants.LIMIT_NON) {
            return HttpConstants.LIMIT_NON;
        }
        if (limit < 1) {
            return HttpConstants.LIMIT_DEF;
        }
        return limit;
    }
}
