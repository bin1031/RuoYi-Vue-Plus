package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;
import org.dromara.common.mybatis.annotation.DataColumn;
import org.dromara.common.mybatis.annotation.DataPermission;
import org.dromara.system.domain.EqAreaEquipment;
import org.dromara.system.domain.EqEquipment;
import org.dromara.system.domain.SysUser;
import org.dromara.system.domain.vo.EqAreaEquipmentVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.vo.EqEquipmentVo;
import org.dromara.system.domain.vo.SysUserVo;

/**
 * 用户分布设备关联Mapper接口
 *
 * @author Lion Li
 * @date 2024-07-14
 */
public interface EqAreaEquipmentMapper extends BaseMapperPlus<EqAreaEquipment, EqAreaEquipmentVo> {

    Page<EqEquipmentVo> selectPageEquipmentList(@Param("page") Page<EqEquipment> page,@Param(Constants.WRAPPER) Wrapper<EqEquipment> queryWrapper);
}
