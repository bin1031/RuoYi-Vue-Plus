package org.dromara.workflow.service;

import org.dromara.workflow.domain.vo.DynamicFormInstanceVo;
import org.dromara.workflow.domain.bo.DynamicFormInstanceBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 表单实例Service接口
 *
 * @author Yann
 * @date 2025-05-10
 */
public interface IDynamicFormInstanceService {

    /**
     * 查询表单实例
     *
     * @param id 主键
     * @return 表单实例
     */
    DynamicFormInstanceVo queryById(Long id);

    /**
     * 分页查询表单实例列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 表单实例分页列表
     */
    TableDataInfo<DynamicFormInstanceVo> queryPageList(DynamicFormInstanceBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的表单实例列表
     *
     * @param bo 查询条件
     * @return 表单实例列表
     */
    List<DynamicFormInstanceVo> queryList(DynamicFormInstanceBo bo);

    /**
     * 新增表单实例
     *
     * @param bo 表单实例
     * @return 是否新增成功
     */
    DynamicFormInstanceVo insertByBo(DynamicFormInstanceBo bo);

    /**
     * 修改表单实例
     *
     * @param bo 表单实例
     * @return 是否修改成功
     */
    DynamicFormInstanceVo updateByBo(DynamicFormInstanceBo bo);

    /**
     * 校验并批量删除表单实例信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
