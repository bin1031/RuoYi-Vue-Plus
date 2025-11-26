package com.luban.api.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.luban.api.entity.H5Project;
import com.luban.api.dto.query.H5ProjectQueryDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * H5项目 Mapper 接口
 * </p>
 *
 * @author your-name
 */
@Mapper
public interface H5ProjectDao extends BaseMapper<H5Project> {

    /**
     * 根据条件分页查询H5项目
     *
     * @param page 分页参数
     * @param queryDTO 查询条件
     * @return 分页结果
     */
    IPage<H5Project> selectH5ProjectPage(IPage<H5Project> page, @Param("queryDTO") H5ProjectQueryDTO queryDTO);
}
