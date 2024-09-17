package org.dromara.web.domain.bo;

import org.dromara.web.domain.EqShare;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 分享业务对象 eq_share
 *
 * @author zzc
 * @date 2024-07-19
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = EqShare.class, reverseConvertGenerate = false)
public class EqShareBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long shareId;

    /**
     * 分享者ID
     */
    @NotNull(message = "分享者ID不能为空", groups = { EditGroup.class })
    private Long shareUserId;

    /**
     * 分享者名称
     */
    @NotBlank(message = "分享者名称不能为空", groups = { EditGroup.class })
    private String shareUserName;

    /**
     * 被分享者ID
     */
    @NotNull(message = "被分享者ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long sharedUserId;

    /**
     * 被分享者名称
     */
    @NotBlank(message = "被分享者名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String sharedUserName;
    /**
     * 被分享的设备IDs
     */
    @NotBlank(message = "被分享的设备不能为空", groups = { AddGroup.class, EditGroup.class })
    private String sharedEquipmentIds;


}
