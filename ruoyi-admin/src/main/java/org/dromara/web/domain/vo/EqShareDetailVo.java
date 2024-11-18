package org.dromara.web.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.web.domain.EqShare;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;


/**
 * 分享明细视图对象
 *
 * @author zzc
 * @date 2024-07-19
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ExcelIgnoreUnannotated
public class EqShareDetailVo extends EqShareVo {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 家庭名称
     */
    private String familyName;

    /**
     * 分布（区域）个数
     */
    private int areaNum;

    /**
     * 设备个数
     */
    private int eqNum;

    /**
     * 分布列表
     */
    private List<EqAreaVo> eqAreaVos;

    /**
     * 设备列表
     */
    private List<EqEquipmentVo> eqEquipmentVos;

}
