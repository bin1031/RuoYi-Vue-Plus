package com.pcloud.booksflow.form.api.constant;


import lombok.AllArgsConstructor;

import java.util.HashMap;
import java.util.Map;

@AllArgsConstructor
public enum FormTemplateFieldType {

    group("字段分组"),
    table("表格分组");
    private final String desc;


    /**
     * 获取所有枚举返map
     *
     * @return map
     */
    public static Map<String, String> getMap() {
        FormTemplateFieldType[] values = FormTemplateFieldType.values();

        Map<String, String> map = new HashMap<>();
        for (int i = 0; i < values.length; i++) {
            map.put(values[i].name(), values[i].desc);
        }
        return map;
    }

    /**
     * getByName
     *
     * @param name name
     * @return FormFieldDictType
     */
    public static FormTemplateFieldType getByName(String name) {
        for (FormTemplateFieldType value : FormTemplateFieldType.values()) {
            if (value.name().equals(name)) {
                return value;
            }
        }
        return null;
    }

}
