package com.luban.api.convert;

import com.luban.api.entity.H5Component;
import com.luban.api.vo.H5ComponentVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * H5 组件转换类
 *
 * @author system
 * @since 2026-03-06
 */
@Mapper
public interface H5ComponentConvert {

    H5ComponentConvert INSTANCE = Mappers.getMapper(H5ComponentConvert.class);

    /**
     * Entity 转 VO
     *
     * @param entity 实体
     * @return VO
     */
    H5ComponentVO toVO(H5Component entity);
}
