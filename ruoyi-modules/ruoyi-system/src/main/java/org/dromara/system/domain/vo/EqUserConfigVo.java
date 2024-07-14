package org.dromara.system.domain.vo;

import org.dromara.system.domain.EqUserConfig;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 用户配置视图对象 eq_user_config
 *
 * @author Lion Li
 * @date 2024-07-14
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = EqUserConfig.class)
public class EqUserConfigVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long configId;

    /**
     * 用户ID
     */
    @ExcelProperty(value = "用户ID")
    private Long userId;

    /**
     * 时区类型
     */
    @ExcelProperty(value = "时区类型")
    private Integer timezoneType;

    /**
     * 时间格式
     */
    @ExcelProperty(value = "时间格式")
    private Integer timeFormat;

    /**
     * 语言种类
     */
    @ExcelProperty(value = "语言种类")
    private Integer languageType;


}
