package com.bytehonor.sdk.framework.lang.constant;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * <pre>
 * eq 等于
 * neq 不等于
 * gt 大于
 * egt 大于等于
 * lt 小于
 * elt 小于等于
 * like LIKE
 * between BETWEEN
 * notnull IS NUT NULL
 * null IS NULL
 * </pre>
 * 
 * @author lijianqiang
 *
 */
public enum ValueOperator {

    EQ("eq", "="),

    NEQ("neq", "!="),

    GT("gt", ">"),

    EGT("egt", ">="),

    LT("lt", "<"),

    ELT("elt", "<="),

    LIKE("like", "LIKE"),

    LIKE_LEFT("like_left", "LIKE"),

    LIKE_RIGHT("like_right", "LIKE"),

    BETWEEN("between", "BETWEEN"),

    IN("in", "IN"),

    ASC("asc", "ASC"),

    DESC("desc", "DESC"),

    ;

    private static final Map<String, ValueOperator> BY_KEY;

    private static final Map<String, String> MAPPING;

    static {
        Map<String, ValueOperator> m = new HashMap<String, ValueOperator>();
        for (ValueOperator v : values()) {
            ValueOperator prev = m.putIfAbsent(v.key, v);
            if (prev != null) {
                throw new IllegalStateException("duplicate key: " + v.key);
            }
        }
        BY_KEY = Collections.unmodifiableMap(m);

        MAPPING = new HashMap<String, String>();
        MAPPING.put("gte", EGT.key);
        MAPPING.put("lte", ELT.key);
    }

    private final String key;

    private final String opt;

    private ValueOperator(String key, String opt) {
        this.key = key;
        this.opt = opt;
    }

    /**
     * 按 key 查操作符。
     * <p>
     * 查不到返回 {@code null}，由调用方决定报错还是丢弃；本方法不做「兜底成 EQ」的静默降级——
     * 那会让拼错的操作符（如 {@code age__eqt}）变成等值查询而不报任何错。
     * </p>
     *
     * @param key 操作符 key，大小写不敏感
     * @return 操作符，未登记时返回 null
     */
    public static ValueOperator keyOf(String key) {
        if (key == null) {
            return null;
        }
        return BY_KEY.get(realKey(key));
    }

    private static String realKey(String key) {
        String lower = key.toLowerCase();
        return MAPPING.getOrDefault(lower, lower);
    }

    public String key() {
        return key;
    }

    public String opt() {
        return opt;
    }

    /**
     * 调试或对外序列化时可用；业务比较请优先用枚举引用而非字符串。
     */
    @Override
    public String toString() {
        return name() + "(" + key + ")";
    }
}
