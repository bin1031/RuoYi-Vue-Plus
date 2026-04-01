package org.dromara.md.form.mybatis.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.dromara.md.form.api.dto.DictCodesDTO;
import org.dromara.md.form.mybatis.entity.FormFieldDict;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 表单字段字典Mapper接口
 *
 * @author lizhw
 */
@Mapper
public interface FormFieldDictMapper extends BaseMapper<FormFieldDict> {
    /**
     * 根据编码列表获取字典项
     *
     * @param dtos 编码DTO列表
     * @return 字典项列表
     */
    List<FormFieldDict> getByCodes(@Param("list") List<DictCodesDTO> dtos);

}
