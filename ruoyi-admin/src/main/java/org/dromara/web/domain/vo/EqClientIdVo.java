package org.dromara.web.domain.vo;

import org.dromara.web.domain.EqClientId;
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
 * 客户端与用户关联视图对象 eq_client_id
 *
 * @author zzc
 * @date 2024-10-27
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = EqClientId.class)
public class EqClientIdVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    private Long id;

    /**
     * 用户id
     */
    @ExcelProperty(value = "用户id")
    private Long userId;

    /**
     * 客户端id
     */
    @ExcelProperty(value = "客户端id")
    private String cid;


}
