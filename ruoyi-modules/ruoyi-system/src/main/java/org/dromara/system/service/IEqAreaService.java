package org.dromara.system.service;

import org.dromara.system.domain.vo.EqAreaVo;
import org.dromara.system.domain.bo.EqAreaBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 分布管理Service接口
 *
 * @author Lion Li
 * @date 2024-07-14
 */
public interface IEqAreaService {

    /**
     * 查询分布管理
     *
     * @param areaId 主键
     * @return 分布管理
     */
    EqAreaVo queryById(Long areaId);

    /**
     * 分页查询分布管理列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 分布管理分页列表
     */
    TableDataInfo<EqAreaVo> queryPageList(EqAreaBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的分布管理列表
     *
     * @param bo 查询条件
     * @return 分布管理列表
     */
    List<EqAreaVo> queryList(EqAreaBo bo);

    /**
     * 新增分布管理
     *
     * @param bo 分布管理
     * @return 是否新增成功
     */
    Boolean insertByBo(EqAreaBo bo);

    /**
     * 修改分布管理
     *
     * @param bo 分布管理
     * @return 是否修改成功
     */
    Boolean updateByBo(EqAreaBo bo);

    /**
     * 校验并批量删除分布管理信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
