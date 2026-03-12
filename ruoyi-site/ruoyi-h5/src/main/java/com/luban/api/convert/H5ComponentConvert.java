package com.luban.api.convert;

import com.luban.api.dto.H5ComponentDTO;
import com.luban.api.entity.H5Component;
import com.luban.api.vo.H5ComponentVO;
import org.mapstruct.Mapper;

/**
 * H5 组件转换类
 *
 * @author system
 * @since 2026-03-06
 */
@Mapper
public interface H5ComponentConvert {

    H5ComponentConvert INSTANCE = org.mapstruct.factory.Mappers.getMapper(H5ComponentConvert.class);

    /**
     * Entity 转 VO
     *
     * @param entity 实体
     * @return VO
     */
    H5ComponentVO toVO(H5Component entity);

    /**
     * DTO 转 Entity
     *
     * @param dto 数据传输对象
     * @return 实体
     */
    H5Component toEntity(H5ComponentDTO dto);
}
