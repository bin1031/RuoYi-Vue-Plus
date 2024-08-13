package org.dromara.web.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.dromara.web.domain.EqEquipment;
import org.dromara.web.domain.vo.EqEquipmentVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.web.domain.vo.EqUserEquipmentVo;

import java.util.List;

/**
 * 设备信息Mapper接口
 *
 * @author zzc
 * @date 2024-07-19
 */
public interface EqEquipmentMapper extends BaseMapperPlus<EqEquipment, EqEquipmentVo> {

    IPage<EqUserEquipmentVo> selectEquipmentVoPage(Page<EqEquipment> page, String nickName);
}
