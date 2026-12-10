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

    private static final Map<String, ValueOperator> BY_CODE;

    private static final Map<String, String> MAPPING;

    static {
        Map<String, ValueOperator> m = new HashMap<String, ValueOperator>();
        for (ValueOperator v : values()) {
            ValueOperator prev = m.putIfAbsent(v.code, v);
            if (prev != null) {
                throw new IllegalStateException("duplicate code: " + v.code);
            }
        }
        BY_CODE = Collections.unmodifiableMap(m);

        MAPPING = new HashMap<String, String>();
        MAPPING.put("gte", EGT.code);
        MAPPING.put("lte", ELT.code);
    }

    private final String code;

    private final String opt;

    private ValueOperator(String code, String opt) {
        this.code = code;
        this.opt = opt;
    }

    /**
     * 按 code 查操作符。
     * <p>
     * 查不到返回 {@code null}，由调用方决定报错还是丢弃；本方法不做「兜底成 EQ」的静默降级——
     * 那会让拼错的操作符（如 {@code age__eqt}）变成等值查询而不报任何错。
     * </p>
     *
     * @param code 操作符 code，大小写不敏感
     * @return 操作符，未登记时返回 null
     */
    public static ValueOperator codeOf(String code) {
        if (code == null) {
            return null;
        }
        return BY_CODE.get(realCode(code));
    }

    private static String realCode(String code) {
        String lower = code.toLowerCase();
        return MAPPING.getOrDefault(lower, lower);
    }

    public String code() {
        return code;
    }

    public String opt() {
        return opt;
    }

    /**
     * 调试或对外序列化时可用；业务比较请优先用枚举引用而非字符串。
     */
    @Override
    public String toString() {
        return name() + "(" + code + ")";
    }
}
