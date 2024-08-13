package org.dromara.web.domain.bo;

import org.dromara.common.mybatis.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 设备信息业务对象 eq_user_equipment
 *
 * @author zzc
 * @date 2024-08-13
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class EqUserEquipmentBo extends BaseEntity {

    /**
     * 客户名称
     */
    private String nickName;


}
