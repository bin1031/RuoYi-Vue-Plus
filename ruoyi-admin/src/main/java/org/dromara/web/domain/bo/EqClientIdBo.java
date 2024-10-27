package org.dromara.web.domain.bo;

import org.dromara.common.core.validate.SaveGroup;
import org.dromara.web.domain.EqClientId;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 客户端与用户关联业务对象 eq_client_id
 *
 * @author zzc
 * @date 2024-10-27
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = EqClientId.class, reverseConvertGenerate = false)
public class EqClientIdBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 用户id
     */
    @NotNull(message = "用户id不能为空", groups = { AddGroup.class, EditGroup.class, SaveGroup.class })
    private Long userId;

    /**
     * 客户端id
     */
    @NotBlank(message = "客户端id不能为空", groups = { AddGroup.class, EditGroup.class, SaveGroup.class })
    private String cid;


}
