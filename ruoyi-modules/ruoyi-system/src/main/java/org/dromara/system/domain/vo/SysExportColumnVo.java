package org.dromara.system.domain.vo;

import cn.hutool.core.util.ReflectUtil;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/**
 * 表列信息
 *
 * @author Toired
 * */
@Slf4j
@Data
public class SysExportColumnVo {

    private String label;

    private String value;

    /**
     * 根据类的全限定名获取Excel列信息
     *
     * @param className 类的全限定名
     * @return List<SysExportColumnVo> Excel列信息列表
     */
    public static List<SysExportColumnVo> parseExcelColumns(String className) {
        List<SysExportColumnVo> columns = new ArrayList<>();
        try {
            // 获取类对象
            Class<?> clazz = Class.forName(className);
            // 获取所有字段，包括私有字段
            Field[] fields = ReflectUtil.getFields(clazz);

            for (Field field : fields) {
                // 获取ExcelProperty注解
                ExcelProperty excelProperty = field.getAnnotation(ExcelProperty.class);
                if (excelProperty != null) {
                    SysExportColumnVo column = new SysExportColumnVo();
                    // 设置label为ExcelProperty注解的value值
                    column.setLabel(excelProperty.value()[0]);
                    // 设置value为字段名
                    column.setValue(field.getName());
                    columns.add(column);
                }
            }
        } catch (ClassNotFoundException e) {
            log.error("类不存在: {}" + className, e);
        }
        return columns;
    }

}
