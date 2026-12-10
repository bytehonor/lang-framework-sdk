package com.bytehonor.sdk.framework.lang.query;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

import com.bytehonor.sdk.framework.lang.bean.FieldNameKit;
import com.bytehonor.sdk.framework.lang.constant.ValueOperator;
import com.bytehonor.sdk.framework.lang.constant.ValueKind;
import com.bytehonor.sdk.framework.lang.core.StringKit;

/**
 * 单条过滤项：列名 + 操作符 + 值类型 + 值。
 * <p>
 * 本类是查询过滤项的唯一表示：声明层（query）与渲染层（jdbc）共用同一个对象，不再各自维护一份同构类。
 * 类名不按「条件」命名，避免与 {@link QueryCondition}（条件根）混淆。
 * </p>
 * <p>
 * 值 {@link #getValue()} 保存的是**真值**（{@code Long} / {@code Integer} 等），不是 HTTP 原始字符串；
 * 字符串到真值的转换发生在条件生成处（见 {@link ValueKind#parse(String)}）。{@code IN} 的值为元素真值集合。
 * </p>
 * <p>
 * {@link #accept(ColumnFilter)} 只做结构校验（非空、集合非空）；列名是否可安全进入 SQL、LIKE 值是否非空，
 * 属渲染层职责。
 * </p>
 *
 * @author lijianqiang
 */
public final class ColumnFilter {

    private static final String LIKE_ONLY_SUPPORT_STRING = "LIKE operator only supports String type";

    /**
     * 列名，统一转下划线
     */
    private final String column;

    /**
     * 值：标量为真值；IN 为真值集合
     */
    private final Object value;

    private final ValueKind kind;

    private final ValueOperator operator;

    private ColumnFilter(String column, Object value, ValueKind kind, ValueOperator operator) {
        this.column = FieldNameKit.underline(column);
        this.value = value;
        this.kind = kind;
        this.operator = operator;
    }

    public static ColumnFilter non() {
        return new ColumnFilter("", "", ValueKind.STRING, ValueOperator.EQ);
    }

    /**
     * 通用构造：值必须是真值。
     *
     * @param column   列名（驼峰或下划线）
     * @param value    真值
     * @param kind     值类型
     * @param operator 操作符
     * @return 过滤项
     */
    public static ColumnFilter of(String column, Object value, ValueKind kind, ValueOperator operator) {
        Objects.requireNonNull(column, "column");
        Objects.requireNonNull(kind, "kind");
        Objects.requireNonNull(operator, "operator");

        if (isLikeOperator(operator) && ValueKind.STRING.equals(kind) == false) {
            throw new IllegalArgumentException(column + " " + LIKE_ONLY_SUPPORT_STRING + ", but was: " + kind.key());
        }
        return new ColumnFilter(column, value, kind, operator);
    }

    private static boolean isLikeOperator(ValueOperator operator) {
        return ValueOperator.LIKE.equals(operator) || ValueOperator.LIKE_LEFT.equals(operator)
                || ValueOperator.LIKE_RIGHT.equals(operator);
    }

    /**
     * 条件是否有效：列名、操作符、值齐全；集合值非空。
     * <p>
     * 字符串空值视为有效（与历史行为一致）；空集合被拒绝，避免产生非法 {@code IN ()}。
     * </p>
     *
     * @param filter 过滤项
     * @return true 表示有效
     */
    public static boolean accept(ColumnFilter filter) {
        if (filter == null) {
            return false;
        }
        if (filter.getOperator() == null) {
            return false;
        }
        if (StringKit.isEmpty(filter.getColumn())) {
            return false;
        }
        if (filter.getValue() == null) {
            return false;
        }
        if (filter.getValue() instanceof Collection<?>) {
            return !((Collection<?>) filter.getValue()).isEmpty();
        }
        return true;
    }

    public static ColumnFilter eq(String column, String value) {
        return of(column, value, ValueKind.STRING, ValueOperator.EQ);
    }

    public static ColumnFilter eq(String column, Long value) {
        return of(column, value, ValueKind.LONG, ValueOperator.EQ);
    }

    public static ColumnFilter eq(String column, Integer value) {
        return of(column, value, ValueKind.INTEGER, ValueOperator.EQ);
    }

    public static ColumnFilter eq(String column, Boolean value) {
        return of(column, value, ValueKind.BOOLEAN, ValueOperator.EQ);
    }

    public static ColumnFilter neq(String column, String value) {
        return of(column, value, ValueKind.STRING, ValueOperator.NEQ);
    }

    public static ColumnFilter neq(String column, Long value) {
        return of(column, value, ValueKind.LONG, ValueOperator.NEQ);
    }

    public static ColumnFilter neq(String column, Integer value) {
        return of(column, value, ValueKind.INTEGER, ValueOperator.NEQ);
    }

    public static ColumnFilter neq(String column, Boolean value) {
        return of(column, value, ValueKind.BOOLEAN, ValueOperator.NEQ);
    }

    public static ColumnFilter gt(String column, Long value) {
        return of(column, value, ValueKind.LONG, ValueOperator.GT);
    }

    public static ColumnFilter gt(String column, Integer value) {
        return of(column, value, ValueKind.INTEGER, ValueOperator.GT);
    }

    public static ColumnFilter gt(String column, Double value) {
        return of(column, value, ValueKind.DOUBLE, ValueOperator.GT);
    }

    public static ColumnFilter egt(String column, Long value) {
        return of(column, value, ValueKind.LONG, ValueOperator.EGT);
    }

    public static ColumnFilter egt(String column, Integer value) {
        return of(column, value, ValueKind.INTEGER, ValueOperator.EGT);
    }

    public static ColumnFilter lt(String column, Long value) {
        return of(column, value, ValueKind.LONG, ValueOperator.LT);
    }

    public static ColumnFilter lt(String column, Integer value) {
        return of(column, value, ValueKind.INTEGER, ValueOperator.LT);
    }

    public static ColumnFilter lt(String column, Double value) {
        return of(column, value, ValueKind.DOUBLE, ValueOperator.LT);
    }

    public static ColumnFilter elt(String column, Long value) {
        return of(column, value, ValueKind.LONG, ValueOperator.ELT);
    }

    public static ColumnFilter elt(String column, Integer value) {
        return of(column, value, ValueKind.INTEGER, ValueOperator.ELT);
    }

    public static ColumnFilter like(String column, String value) {
        return of(column, value, ValueKind.STRING, ValueOperator.LIKE);
    }

    public static ColumnFilter likeLeft(String column, String value) {
        return of(column, value, ValueKind.STRING, ValueOperator.LIKE_LEFT);
    }

    public static ColumnFilter likeRight(String column, String value) {
        return of(column, value, ValueKind.STRING, ValueOperator.LIKE_RIGHT);
    }

    /**
     * IN 条件：入参为原始字符串集合，逐个转换成真值。
     * <p>
     * HTTP 参数只能给字符串，因此解析放在这里而不是渲染层；转换失败即抛错。
     * </p>
     *
     * @param column    列名
     * @param rawValues 原始字符串集合
     * @param kind      元素值类型
     * @return 过滤项
     */
    public static ColumnFilter in(String column, Collection<String> rawValues, ValueKind kind) {
        Objects.requireNonNull(kind, "kind");

        List<Object> values = new ArrayList<Object>();
        if (rawValues != null) {
            for (String raw : rawValues) {
                if (raw == null) {
                    continue;
                }
                values.add(kind.parse(raw));
            }
        }
        return of(column, values, kind, ValueOperator.IN);
    }

    /**
     * IN 条件：入参已是真值集合。
     *
     * @param column 列名
     * @param values 真值集合
     * @param kind   元素值类型
     * @return 过滤项
     */
    public static ColumnFilter inValues(String column, Collection<?> values, ValueKind kind) {
        Objects.requireNonNull(kind, "kind");
        return of(column, values, kind, ValueOperator.IN);
    }

    public String getColumn() {
        return column;
    }

    public Object getValue() {
        return value;
    }

    public ValueKind getKind() {
        return kind;
    }

    public ValueOperator getOperator() {
        return operator;
    }

    public String unique() {
        return QueryHelper.unique(column, operator.key());
    }
}
