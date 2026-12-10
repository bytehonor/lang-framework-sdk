package com.bytehonor.sdk.framework.lang.bean.meta;

/**
 * 描述单个 Java Bean 字段的驼峰名、下划线名与类型全限定名。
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
     * java类型
     */
    private String type;

    public MetaField() {
        this.camel = "";
        this.column = "";
        this.type = "";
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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

}
