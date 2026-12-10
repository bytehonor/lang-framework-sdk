package com.bytehonor.sdk.framework.lang.constant;

/**
 * HTTP 请求中分页、排序等常用参数名与参数值常量。
 * <p>
 * 只放「接入层的词汇」：URL 参数名与参数值文本。分页数值（默认值、上限、不限条数标记）见
 * {@link PageLimits}，持久化内核不应依赖本类。
 * </p>
 *
 * @author lijianqiang
 *
 */
public class HttpConstants {

    public static final String COUNT_KEY = "count";

    public static final String LIMIT_KEY = "limit";

    public static final String OFFSET_KEY = "offset";

    public static final String ORDER_KEY = "order";

    public static final String ORDER_DEF = "id";

    public static final String SORT_KEY = "sort";

    public static final String SORT_ASC = "asc";

    public static final String SORT_DESC = "desc";

    public static final String PAGE_KEY = "page";

    public static final String TOKEN_KEY = "token";
}
