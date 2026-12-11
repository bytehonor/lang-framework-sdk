package com.bytehonor.sdk.framework.lang.constant;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * 分页常量契约测试。
 * <p>
 * 这几个常量被所有 server 的列表接口共享，一旦关系被改乱（比如 LIMIT_MAX 小于 LIMIT_DEF），
 * 表现是「默认页就超限」或「截断阈值失效」，且不会有任何编译错误提示。
 * </p>
 */
public class PageLimitsTest {

    @Test
    public void limitsShouldBeStrictlyOrdered() {
        assertTrue(PageLimits.LIMIT_NON < 0, "LIMIT_NON 用来表示不分页，必须是负数");
        assertTrue(PageLimits.LIMIT_DEF > 0, "默认页大小必须为正");
        assertTrue(PageLimits.LIMIT_DEF < PageLimits.LIMIT_MAX, "默认值不能超过单页上限");
        assertTrue(PageLimits.LIMIT_MAX < PageLimits.LIMIT_MAX_TOP, "单页上限必须小于批量拉取硬顶");
    }

    @Test
    public void offsetsAndPageShouldStartFromDefinedOrigin() {
        assertEquals(0, PageLimits.OFFSET_DEF);
        assertEquals(1, PageLimits.PAGE_DEF, "页码从 1 开始，0 会让 offset 变负");
    }

    @Test
    public void requestKeysShouldBeStable() {
        // 这三个 key 是前后端约定的契约，改名等于改接口
        assertNotNull(HttpConstants.LIMIT_KEY);
        assertNotNull(HttpConstants.OFFSET_KEY);
        assertNotNull(HttpConstants.COUNT_KEY);
        assertEquals("limit", HttpConstants.LIMIT_KEY);
        assertEquals("offset", HttpConstants.OFFSET_KEY);
    }
}
