package com.bytehonor.sdk.framework.lang.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

/**
 * {@link JacksonKit} 的读写不变量。
 *
 * <p>
 * 重点是「getter-only 集合」：Jackson 3 起 {@code MapperFeature.USE_GETTERS_AS_SETTERS} 默认为
 * {@code false}，若 {@link JacksonKit} 不显式开启，这类模型读回后集合恒为空且不报错。
 * </p>
 */
public class JacksonKitTest {

    /** final 集合 + 仅 getter，无 setter：平台模型的最小形状。 */
    public static class Inner {

        private String key = "";

        public String getKey() {
            return key;
        }

        public void setKey(String key) {
            this.key = key;
        }
    }

    public static class ReadOnlyList {

        private boolean accept;

        private final List<Inner> inners = new ArrayList<Inner>();

        public boolean isAccept() {
            return accept;
        }

        public void setAccept(boolean accept) {
            this.accept = accept;
        }

        public List<Inner> getInners() {
            return inners;
        }

        public void add(Inner inner) {
            this.inners.add(inner);
        }
    }

    /** 可变集合 + setter：普通 DTO 形状，作为对照。 */
    public static class MutableList {

        private List<Inner> inners;

        public List<Inner> getInners() {
            return inners;
        }

        public void setInners(List<Inner> inners) {
            this.inners = inners;
        }
    }

    @Test
    public void readValueFillsGetterOnlyCollection() {
        Inner inner = new Inner();
        inner.setKey("rule-1");
        ReadOnlyList model = new ReadOnlyList();
        model.setAccept(true);
        model.add(inner);

        String json = JacksonKit.toJson(model);
        ReadOnlyList back = JacksonKit.fromJson(json, ReadOnlyList.class);

        assertEquals(true, back.isAccept());
        assertEquals(1, back.getInners().size());
        assertEquals("rule-1", back.getInners().get(0).getKey());
    }

    @Test
    public void readValueFillsMutableCollection() {
        Inner inner = new Inner();
        inner.setKey("rule-2");
        MutableList model = new MutableList();
        model.setInners(new ArrayList<Inner>(List.of(inner)));

        String json = JacksonKit.toJson(model);
        MutableList back = JacksonKit.fromJson(json, MutableList.class);

        assertEquals(1, back.getInners().size());
        assertEquals("rule-2", back.getInners().get(0).getKey());
    }

    @Test
    public void readValueIgnoresUnknownField() {
        ReadOnlyList back = JacksonKit.fromJson("{\"accept\":true,\"unknown\":1}", ReadOnlyList.class);

        assertNotNull(back);
        assertEquals(true, back.isAccept());
        assertEquals(0, back.getInners().size());
    }

    @Test
    public void readValueKeepsNullCollection() {
        // 显式 null 不替换为构造器初始值，可空语义由调用方判断
        MutableList back = JacksonKit.fromJson("{\"inners\":null}", MutableList.class);

        assertNull(back.getInners());
    }
}
