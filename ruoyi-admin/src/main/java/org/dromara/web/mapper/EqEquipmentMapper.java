package org.dromara.web.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.dromara.web.domain.EqEquipment;
import org.dromara.web.domain.vo.EqEquipmentStatisticsVo;
import org.dromara.web.domain.vo.EqEquipmentVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.web.domain.vo.EqUserEquipmentVo;

/**
 * 设备信息Mapper接口
 *
 * @author zzc
 * @date 2024-07-19
 */
public interface EqEquipmentMapper extends BaseMapperPlus<EqEquipment, EqEquipmentVo> {

    IPage<EqUserEquipmentVo> selectEquipmentVoPage(Page<EqEquipment> page, String nickName);

    /**
     * 根据设备类型 统计设备信息 统计 总数 离线 在线 和 故障状态个数
     * @param type
     * @return
     */
    EqEquipmentStatisticsVo selectEquipmentStatistic(Integer type, String startTime, String endTime);
}
