package org.dromara.workflow.service;

import org.dromara.workflow.domain.vo.DynamicFormDefinitionVo;
import org.dromara.workflow.domain.bo.DynamicFormDefinitionBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 表单定义Service接口
 *
 * @author Yann
 * @date 2025-05-10
 */
public interface IDynamicFormDefinitionService {

    /**
     * 查询表单定义
     *
     * @param id 主键
     * @return 表单定义
     */
    DynamicFormDefinitionVo queryById(Long id);

    /**
     * 分页查询表单定义列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 表单定义分页列表
     */
    TableDataInfo<DynamicFormDefinitionVo> queryPageList(DynamicFormDefinitionBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的表单定义列表
     *
     * @param bo 查询条件
     * @return 表单定义列表
     */
    List<DynamicFormDefinitionVo> queryList(DynamicFormDefinitionBo bo);

    /**
     * 新增表单定义
     *
     * @param bo 表单定义
     * @return 是否新增成功
     */
    Boolean insertByBo(DynamicFormDefinitionBo bo);

    /**
     * 修改表单定义
     *
     * @param bo 表单定义
     * @return 是否修改成功
     */
    Boolean updateByBo(DynamicFormDefinitionBo bo);

    /**
     * 修改表单版本
     * @param bo 表单定义对象
     * @return 是否成功
     */
    Boolean updateFormSchema(DynamicFormDefinitionBo bo);

    /**
     * 校验并批量删除表单定义信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 变更状态
     *
     * @param id 主键
     * @param status 状态
     * @return 是否成功
     */
    Boolean changeStatus(Long id, String status);
}
