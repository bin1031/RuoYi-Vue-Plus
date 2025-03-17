package org.dromara.business.domain.bo;
import org.dromara.business.domain.BcCargoLocation;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
/**
 * 货位信息业务对象 bc_cargo_location
 *
 * @author Lion Li
 * @date 2025-03-17
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = BcCargoLocation.class, reverseConvertGenerate = false)
public class BcCargoLocationBo extends BaseEntity {

    /**
     * 货位ID
     */
    @NotNull(message = "货位ID不能为空", groups = { EditGroup.class })
    private Long locationId;

    /**
     * 仓库ID
     */
    @NotNull(message = "仓库ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long warehouseId;

    /**
     * 货位名称
     */
    @NotBlank(message = "货位名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String locationName;

    /**
     * 显示顺序
     */
    @NotNull(message = "显示顺序不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long locationSort;

    /**
     * 状态（0正常 1停用）
     */
    @NotBlank(message = "状态（0正常 1停用）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String status;

    /**
     * 备注
     */
    private String remark;


}
