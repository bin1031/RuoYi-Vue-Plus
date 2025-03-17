package org.dromara.business.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.tenant.core.TenantEntity;

import java.io.Serial;

/**
 * @Author zengdy
 * @Description TODO
 * @Date 2025/3/17 15:22
 * @Version 1.0
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("bc_cargo_location")
public class BcCargoLocation extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 货位ID
     */
    @TableId(value = "location_id")
    private Long locationId;

    /**
     * 仓库ID
     */
    private Long warehouseId;
    /**
     * 货位名称
     */
    private String locationName;

    /**
     * 显示顺序
     */
    private Long locationSort;

    /**
     * 状态（0正常 1停用）
     */
    private String status;

    /**
     * 备注
     */
    private String remark;


}
