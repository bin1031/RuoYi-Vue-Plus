package com.pcloud.booksflow.form.mybatis.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.pcloud.booksflow.form.api.dto.DictCodesDTO;
import com.pcloud.booksflow.form.mybatis.entity.FormFieldDict;
import com.pcloud.booksflow.form.mybatis.entity.FormFieldDictExample;
import com.pcloud.universe.commons.paging.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface FormFieldDictMapper extends BaseMapper<FormFieldDict> {
    List<FormFieldDict> selectByExampleWithPagingBLOBs(@Param("example") FormFieldDictExample example,
                                                       @Param("offset") int offset,
                                                       @Param("limit") int limit,
                                                       @Param("queryStr") String queryStr);

    long countByExampleExt(@Param("example") FormFieldDictExample example, @Param("queryStr") String queryStr);

    List<FormFieldDict> getByCodes(@Param("list") List<DictCodesDTO> dtos);

}
