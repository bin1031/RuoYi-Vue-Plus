package org.dromara.system.saas.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.apache.ibatis.annotations.Mapper;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.saas.domain.Sys2DictData;
import org.dromara.system.saas.domain.vo.Sys2DictDataVo;

import java.util.List;

/**
 * 字典表 数据层
 *
 * @author Lion Li
 */
@Mapper
public interface Sys2DictDataMapper extends BaseMapperPlus<Sys2DictData, Sys2DictDataVo> {

    default List<Sys2DictDataVo> selectDictDataByType(String dictType) {
        return selectVoList(
            new LambdaQueryWrapper<Sys2DictData>()
                .eq(Sys2DictData::getDictType, dictType)
                .orderByAsc(Sys2DictData::getDictSort));
    }
}
