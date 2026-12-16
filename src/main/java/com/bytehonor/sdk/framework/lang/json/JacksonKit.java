package com.bytehonor.sdk.framework.lang.json;

import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.bytehonor.sdk.framework.lang.core.StringKit;
import com.bytehonor.sdk.framework.lang.exception.LangFrameworkException;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.DeserializationFeature;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.MapperFeature;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;

/**
 * 基于单例 {@link ObjectMapper} 的 JSON 读写工具（反序列化默认忽略未知字段）。
 *
 * <p>
 * 开启 {@link MapperFeature#USE_GETTERS_AS_SETTERS}：Jackson 3 起该特性默认为 {@code false}
 * （Jackson 2 为 {@code true}）。关闭时，形如「{@code final List} 字段 + 仅 getter、无 setter」的模型
 * 反序列化后集合恒为空且不抛异常。
 * Collections.unmodifiableList 的 getter，反序列化会抛 UnsupportedOperationException。
 * </p>
 *
 * @author lijianqiang
 */
public final class JacksonKit {

    private static final Logger LOG = LoggerFactory.getLogger(JacksonKit.class);

    private final JsonMapper mapper;

    private JacksonKit() {
        this.mapper = JsonMapper.builder().disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
                .enable(MapperFeature.USE_GETTERS_AS_SETTERS).build();
    }
    
    private static class LazyHolder {
        private static JacksonKit SINGLE = new JacksonKit();
    }

    private static JacksonKit self() {
        return LazyHolder.SINGLE;
    }
    
    private static JsonMapper mapper() {
        return self().mapper;
    }
    
    /**
     * 将 JSON 字符串反序列化为指定 {@code valueType}。
     */
    public static <T> T fromJson(String json, Class<T> valueType) {
        Objects.requireNonNull(json, "json");
        Objects.requireNonNull(valueType, "valueType");
        
        try {
            return mapper().readValue(json, valueType);
        } catch (Exception e) {
            LOG.error("error json:{}", cut(json));
            throw new LangFrameworkException("readValue valueType error", e);
        }
    }

    private static String cut(String text) {
        if (StringKit.isEmpty(text)) {
            return "";
        }
        return text.length() < 512 ? text : text.substring(0, 510);
    }

    /**
     * 将 JSON 字符串反序列化为泛型类型（如 {@code List<String>}、{@code Map<...>}）。
     */
    public static <T> T fromJson(String json, TypeReference<T> valueTypeRef) {
        Objects.requireNonNull(json, "json");
        Objects.requireNonNull(valueTypeRef, "valueTypeRef");
        try {
            return mapper().readValue(json, valueTypeRef);
        } catch (Exception e) {
            LOG.error("error json:{}", cut(json));
            throw new LangFrameworkException("readValue valueTypeRef error", e);
        }
    }

    /**
     * 将对象序列化为 JSON 字符串。
     */
    public static String toJson(Object value) {
        Objects.requireNonNull(value, "value");
        try {
            return mapper().writeValueAsString(value);
        } catch (Exception e) {
            throw new LangFrameworkException("writeValueAsString error", e);
        }
    }

    /**
     * 将 JSON 字符串解析为 {@link JsonNode} 树。
     */
    public static JsonNode readTree(String json) {
        Objects.requireNonNull(json, "json");
        try {
            return mapper().readTree(json);
        } catch (Exception e) {
            LOG.error("error json:{}", cut(json));
            throw new LangFrameworkException("readTree error", e);
        }
    }

    public static String get(JsonNode node, String key) {
        if (node == null) {
            LOG.warn("node null, get key:{}", key);
            return null;
        }
        return node.has(key) ? node.get(key).asString() : null;
    }
    
    public static String getOr(JsonNode node, String key, String defValue) {
        if (node == null) {
            LOG.warn("node null, get key:{}", key);
            return null;
        }
        return node.has(key) ? node.get(key).asString() : defValue;
    }

    public static String get(JsonNode node, int index) {
        if (node == null) {
            LOG.warn("node null, get index:{}", index);
            return null;
        }
        return node.has(index) ? node.get(index).asString() : null;
    }
    
    public static String getOr(JsonNode node, int index, String defValue) {
        if (node == null) {
            LOG.warn("node null, get index:{}", index);
            return null;
        }
        return node.has(index) ? node.get(index).asString() : defValue;
    }

    public static JsonNode require(JsonNode node, String field) {
        Objects.requireNonNull(node, "node");
        Objects.requireNonNull(field, "field");
        JsonNode value = node.get(field);
        if (value == null) {
            throw new LangFrameworkException("JsonNode null, field:" + field);
        }
        return value;
    }
}
