package org.dromara.system.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.system.domain.EqEquipment;

import java.io.Serializable;

/**
 * @ClassName : EqAppHomeBo
 * @Author : ZZC
 * @Date : 2024/7/16 23:01
 * @Description :
 **/
@Data
public class EqAppHomeBo  extends BaseEntity{
    private Long userId;
    private Long areaId;
    private Long equipmentId;
}
