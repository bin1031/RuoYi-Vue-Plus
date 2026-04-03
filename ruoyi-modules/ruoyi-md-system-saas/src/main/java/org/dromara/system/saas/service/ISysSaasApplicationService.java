package org.dromara.system.saas.service;

import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.system.saas.domain.bo.SysSaasApplicationBo;
import org.dromara.system.saas.domain.vo.SysSaasApplicationVo;

import java.util.Collection;
import java.util.List;

/**
 * 应用Service接口
 *
 * @author Lion Li
 * @date 2024-10-14
 */
public interface ISysSaasApplicationService {

    /**
     * 查询应用
     *
     * @param applicationId 主键
     * @return 应用
     */
    SysSaasApplicationVo queryById(Long applicationId);

    /**
     * 分页查询应用列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 应用分页列表
     */
    TableDataInfo<SysSaasApplicationVo> queryPageList(SysSaasApplicationBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的应用列表
     *
     * @param bo 查询条件
     * @return 应用列表
     */
    List<SysSaasApplicationVo> queryList(SysSaasApplicationBo bo);

    /**
     * 新增应用
     *
     * @param bo 应用
     * @return 是否新增成功
     */
    Boolean insertByBo(SysSaasApplicationBo bo);

    /**
     * 修改应用
     *
     * @param bo 应用
     * @return 是否修改成功
     */
    Boolean updateByBo(SysSaasApplicationBo bo);

    /**
     * 校验并批量删除应用信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
