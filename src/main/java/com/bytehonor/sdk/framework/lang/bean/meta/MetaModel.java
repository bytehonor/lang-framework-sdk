package com.bytehonor.sdk.framework.lang.bean.meta;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import com.bytehonor.sdk.framework.lang.core.CollectionKit;
import com.bytehonor.sdk.framework.lang.exception.LangFrameworkException;

/**
 * 某类型的字段元信息集合（驼峰/下划线索引、按名查找等）。
 *
 * @author lijianqiang
 *
 */
public class MetaModel {

    private String name;

    private final List<MetaField> fields;

    private final Set<String> camels;

    private final Set<String> underlines;

    private final Map<String, MetaField> map;

    public MetaModel() {
        this.name = "";
        this.fields = new ArrayList<MetaField>();
        this.camels = new HashSet<String>();
        this.underlines = new HashSet<String>();
        this.map = new HashMap<String, MetaField>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<MetaField> getFields() {
        return fields;
    }

    public Set<String> getCamels() {
        return camels;
    }

    public Set<String> getUnderlines() {
        return underlines;
    }

    public void add(MetaField field) {
        Objects.requireNonNull(field, "field");

        fields.add(field);
        camels.add(field.getCamel());
        underlines.add(field.getColumn());

        if (map.containsKey(field.getCamel()) == false) {
            map.put(field.getCamel(), field);
        }

        if (map.containsKey(field.getColumn()) == false) {
            map.put(field.getColumn(), field);
        }
    }

    public void check() {
        if (CollectionKit.isEmpty(fields)) {
            throw new LangFrameworkException("no fields");
        }
    }

    public boolean hasCamel(String camel) {
        Objects.requireNonNull(camel, "camel");
        return camels.contains(camel);
    }

    public boolean hasColumn(String column) {
        Objects.requireNonNull(column, "column");
        return underlines.contains(column);
    }

    /**
     * 判断实体是否包含该成员，驼峰或下划线形式均可。
     *
     * @param camelOrColumn 驼峰属性名或下划线列名
     * @return true 表示存在
     */
    public boolean contains(String camelOrColumn) {
        Objects.requireNonNull(camelOrColumn, "camelOrColumn");
        return hasCamel(camelOrColumn) || hasColumn(camelOrColumn);
    }

    /**
     * 按成员名取元数据，驼峰或下划线形式均可。
     *
     * @param camelOrColumn 驼峰属性名或下划线列名
     * @return 元数据，不存在时返回 null
     */
    public MetaField getIfPresent(String camelOrColumn) {
        Objects.requireNonNull(camelOrColumn, "camelOrColumn");
        return map.get(camelOrColumn);
    }
}
