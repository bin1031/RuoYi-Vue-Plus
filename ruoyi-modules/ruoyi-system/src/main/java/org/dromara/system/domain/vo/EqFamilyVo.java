package org.dromara.system.domain.vo;

import org.dromara.system.domain.EqFamily;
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
 * 【请填写功能名称】视图对象 eq_family
 *
 * @author Lion Li
 * @date 2024-07-14
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = EqFamily.class)
public class EqFamilyVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 家庭id
     */
    @ExcelProperty(value = "家庭id")
    private Long familyId;

    /**
     * 用户id
     */
    @ExcelProperty(value = "用户id")
    private Long userId;

    /**
     * 家庭名称
     */
    @ExcelProperty(value = "家庭名称")
    private String familyName;


}
