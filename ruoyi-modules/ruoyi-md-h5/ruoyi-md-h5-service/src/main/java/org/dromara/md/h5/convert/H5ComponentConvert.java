package org.dromara.md.h5.convert;

import cn.hutool.json.JSONUtil;
import org.dromara.md.h5.api.dto.H5ComponentDTO;
import org.dromara.md.h5.mapper.entity.H5Component;
import org.dromara.md.h5.api.vo.H5ComponentVO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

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
    @Mapping(target = "content", source = "content", qualifiedByName = "mapToJson")
    H5Component toEntity(H5ComponentDTO dto);

    /**
     * 将 Map 转换为 JSON 字符串
     *
     * @param map Map 对象
     * @return JSON 字符串
     */
    @org.mapstruct.Named("mapToJson")
    static String mapToJson(java.util.Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        return JSONUtil.toJsonStr(map);
    }
}
