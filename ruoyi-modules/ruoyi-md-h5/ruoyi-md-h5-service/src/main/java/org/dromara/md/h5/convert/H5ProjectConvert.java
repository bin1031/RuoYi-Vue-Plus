package org.dromara.md.h5.convert;

import org.dromara.md.h5.mapper.entity.H5Project;
import org.dromara.md.h5.api.vo.H5ProjectVO;
import org.springframework.beans.BeanUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * H5项目转换器
 *
 * @author your-name
 */
public class H5ProjectConvert {

    /**
     * 将H5Project实体转换为H5ProjectVO视图对象
     *
     * @param entity H5Project实体
     * @return H5ProjectVO视图对象
     */
    public static H5ProjectVO toVO(H5Project entity) {
        H5ProjectVO vo = new H5ProjectVO();
        BeanUtils.copyProperties(entity, vo);
        return vo;
    }

    /**
     * 将H5Project实体列表转换为H5ProjectVO视图对象列表
     *
     * @param entitys H5Project实体列表
     * @return H5ProjectVO视图对象列表
     */
    public static List<H5ProjectVO> toVO(List<H5Project> entitys) {
        List<H5ProjectVO> voList = new ArrayList<>();
        for (H5Project entity : entitys) {
            voList.add(toVO(entity));
        }
        return voList;
    }

    /**
     * 将H5ProjectVO视图对象转换为H5Project实体
     *
     * @param vo H5ProjectVO视图对象
     * @return H5Project实体
     */
    public static H5Project toEntity(H5ProjectVO vo) {
        H5Project entity = new H5Project();
        BeanUtils.copyProperties(vo, entity);
        return entity;
    }
}
