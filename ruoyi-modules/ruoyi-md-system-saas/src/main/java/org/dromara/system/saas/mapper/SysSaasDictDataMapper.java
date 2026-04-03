package org.dromara.system.saas.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.apache.ibatis.annotations.Mapper;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.saas.domain.SysSaasDictData;
import org.dromara.system.saas.domain.vo.SysSaasDictDataVo;

import java.util.List;

/**
 * 字典表 数据层
 *
 * @author Lion Li
 */
@Mapper
public interface SysSaasDictDataMapper extends BaseMapperPlus<SysSaasDictData, SysSaasDictDataVo> {

    default List<SysSaasDictDataVo> selectDictDataByType(String dictType) {
        return selectVoList(
            new LambdaQueryWrapper<SysSaasDictData>()
                .eq(SysSaasDictData::getDictType, dictType)
                .orderByAsc(SysSaasDictData::getDictSort));
    }
}
