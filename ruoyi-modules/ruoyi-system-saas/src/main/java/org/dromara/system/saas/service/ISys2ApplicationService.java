package org.dromara.system.saas.service;

import org.dromara.system.saas.domain.vo.Sys2ApplicationVo;
import org.dromara.system.saas.domain.bo.Sys2ApplicationBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 应用Service接口
 *
 * @author Lion Li
 * @date 2024-09-22
 */
public interface ISys2ApplicationService {

    /**
     * 查询应用
     *
     * @param applicationId 主键
     * @return 应用
     */
    Sys2ApplicationVo queryById(Long applicationId);

    /**
     * 分页查询应用列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 应用分页列表
     */
    TableDataInfo<Sys2ApplicationVo> queryPageList(Sys2ApplicationBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的应用列表
     *
     * @param bo 查询条件
     * @return 应用列表
     */
    List<Sys2ApplicationVo> queryList(Sys2ApplicationBo bo);

    /**
     * 新增应用
     *
     * @param bo 应用
     * @return 是否新增成功
     */
    Boolean insertByBo(Sys2ApplicationBo bo);

    /**
     * 修改应用
     *
     * @param bo 应用
     * @return 是否修改成功
     */
    Boolean updateByBo(Sys2ApplicationBo bo);

    /**
     * 校验并批量删除应用信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
