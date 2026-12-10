package com.bytehonor.sdk.framework.lang.query;

import com.bytehonor.sdk.framework.lang.constant.HttpConstants;

/**
 * 分页参数：offset、limit，以及是否需要总数。
 * <p>
 * {@code countRequired} 有两个来源，语义必须显式给出，不要依赖默认值：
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
public final class Pager {

    private boolean countRequired;

    private int offset;

    private int limit;

    public Pager() {
        this.countRequired = false;
        this.offset = HttpConstants.OFFSET_DEF;
        this.limit = HttpConstants.LIMIT_DEF;
    }

    public static Pager def() {
        return new Pager();
    }

    public static Pager of(int offset, int limit) {
        return of(false, offset, limit);
    }

    public static Pager of(boolean countRequired, int offset, int limit) {
        Pager model = new Pager();
        model.setCountRequired(countRequired);
        model.setOffset(offset);
        model.setLimit(limit);
        return model;
    }

    public boolean countRequired() {
        return countRequired;
    }

    public void setCountRequired(boolean countRequired) {
        this.countRequired = countRequired;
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
