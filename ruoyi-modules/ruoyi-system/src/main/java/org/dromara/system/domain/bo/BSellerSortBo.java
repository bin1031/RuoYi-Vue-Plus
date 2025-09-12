package org.dromara.system.domain.bo;

import org.dromara.system.domain.BSellerSort;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 上麦顺序业务对象 b_seller_sort
 *
 * @author Lion Li
 * @date 2025-09-12
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = BSellerSort.class, reverseConvertGenerate = false)
public class BSellerSortBo extends BaseEntity {

    /**
     * 
     */
    private Long id;

    /**
     * 卖家id
     */
    @NotNull(message = "卖家id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long sellerId;

    /**
     * 上麦时间
     */
    @NotNull(message = "上麦时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date payDate;

    /**
     * 顺序
     */
    @NotNull(message = "顺序不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long sort;


}
