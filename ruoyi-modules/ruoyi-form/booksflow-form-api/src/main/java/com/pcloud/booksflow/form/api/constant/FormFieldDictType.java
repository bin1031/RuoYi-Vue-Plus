package com.pcloud.booksflow.form.api.constant;


import lombok.AllArgsConstructor;

import java.util.HashMap;
import java.util.Map;

@AllArgsConstructor
public enum FormFieldDictType {

    unitContact("单位类型"),
    contactUnit("往来单位"),
    expense("税率"),
    expenseCategory("办公费用"),
    expenseSubject("费用科目"),
    warehouse("仓库管理");

    private final String desc;


    /**
     * 获取所有枚举返map
     * @return map
     */
    public static Map<String, String> getMap() {
        FormFieldDictType[] values = FormFieldDictType.values();

        Map<String, String> map = new HashMap<>();
        for (int i = 0; i < values.length; i++) {
            map.put(values[i].name(), values[i].desc);
        }
        return map;
    }

    /**
     * getByName
     * @param name name
     * @return FormFieldDictType
     */
    public static FormFieldDictType getByName(String name) {
        for (FormFieldDictType value : FormFieldDictType.values()) {
            if (value.name().equals(name)) {
                return value;
            }
        }
        return null;
    }

}
