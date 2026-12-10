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
        underlines.add(field.getUnderline());

        if (map.containsKey(field.getCamel()) == false) {
            map.put(field.getCamel(), field);
        }

        if (map.containsKey(field.getUnderline()) == false) {
            map.put(field.getUnderline(), field);
        }
    }

    public void check() {
        if (CollectionKit.isEmpty(fields)) {
            throw new LangFrameworkException("no fields");
        }
    }

    public boolean hasCamel(String field) {
        Objects.requireNonNull(field, "field");
        return camels.contains(field);
    }

    public boolean hasUnderline(String field) {
        Objects.requireNonNull(field, "field");
        return underlines.contains(field);
    }

    public boolean contains(String field) {
        Objects.requireNonNull(field, "field");
        return hasCamel(field) || hasUnderline(field);
    }

    public MetaField getIfPresent(String field) {
        Objects.requireNonNull(field, "field");
        return map.get(field);
    }
}
