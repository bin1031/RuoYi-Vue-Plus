package org.dromara.system.domain.bo;

import org.dromara.system.domain.BSeller;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 卖家信息业务对象 b_seller
 *
 * @author Lion Li
 * @date 2025-09-12
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = BSeller.class, reverseConvertGenerate = false)
public class BSellerBo extends BaseEntity {

    /**
     *
     */
    private Long id;

    /**
     * 卖家昵称
     */
    @NotBlank(message = "卖家昵称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String nickName;

    /**
     * 卖家电话
     */
    private String phone;

    /**
     * 真实姓名
     */
    private String name;

    /**
     * 卖家地址
     */
    private String address;

    /**
     * 卖家备注
     */
    private String remark;


}
