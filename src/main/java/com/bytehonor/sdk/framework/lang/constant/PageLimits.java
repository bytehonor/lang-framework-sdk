package com.bytehonor.sdk.framework.lang.constant;

/**
 * 分页数值常量：默认值、上限与「不限条数」标记。
 * <p>
 * 与 {@link HttpConstants} 分开的理由：HTTP 参数名（{@code limit} / {@code offset} / {@code count}）属于接入层，
 * 而这些数值属于持久化内核。{@code QueryPager} / {@code LimitClause} 只需要数值，不应该依赖 HTTP 键名，
 * 否则改一个 URL 参数名会波及 SQL 渲染层。
 * </p>
 *
 * @author lijianqiang
 */
public final class PageLimits {

    /**
     * 不限条数标记：查询时不拼接 LIMIT。
     */
    public static final int LIMIT_NON = -1;

    /**
     * 默认每页条数。
     */
    public static final int LIMIT_DEF = 20;

    /**
     * 单页常规上限。
     */
    public static final int LIMIT_MAX = 200;

    /**
     * 单次查询硬上限，用于批量拉取时分片。
     */
    public static final int LIMIT_MAX_TOP = 1000;

    /**
     * 默认偏移量。
     */
    public static final int OFFSET_DEF = 0;

    /**
     * 默认页码。
     */
    public static final int PAGE_DEF = 1;

    private PageLimits() {
    }
}
