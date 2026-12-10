package com.bytehonor.sdk.framework.lang.bean.meta;

import com.bytehonor.sdk.framework.lang.constant.ValueKind;

/**
 * 描述单个 Java Bean 字段的驼峰名、列名与值类型。
 *
 * @author lijianqiang
 *
 */
public class MetaField {

    /**
     * 如：updateAt
     */
    private String camel;

    /**
     * 如：update_at
     */
    private String column;

    /**
     * 值类型
     */
    private ValueKind kind;

    public MetaField() {
        this.camel = "";
        this.column = "";
        this.kind = null;
    }

    public String getCamel() {
        return camel;
    }

    public void setCamel(String camel) {
        this.camel = camel;
    }

    public String getColumn() {
        return column;
    }

    public void setColumn(String column) {
        this.column = column;
    }

    public ValueKind getKind() {
        return kind;
    }

    public void setKind(ValueKind kind) {
        this.kind = kind;
    }

}
