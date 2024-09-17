package org.dromara.web.domain.vo;

import org.dromara.web.domain.EqShare;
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
 * 分享视图对象 eq_share
 *
 * @author zzc
 * @date 2024-07-19
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = EqShare.class)
public class EqShareVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long shareId;

    /**
     * 分享者ID
     */
    @ExcelProperty(value = "分享者ID")
    private Long shareUserId;

    /**
     * 分享者名称
     */
    @ExcelProperty(value = "分享者名称")
    private String shareUserName;

    /**
     * 被分享者ID
     */
    @ExcelProperty(value = "被分享者ID")
    private Long sharedUserId;

    /**
     * 被分享者名称
     */
    @ExcelProperty(value = "被分享者名称")
    private String sharedUserName;
    /**
     * 被分享的设备IDs
     */
    private String sharedEquipmentIds;


}
