package org.dromara.web.service;

import org.dromara.web.domain.vo.EqShareVo;
import org.dromara.web.domain.bo.EqShareBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 分享Service接口
 *
 * @author zzc
 * @date 2024-07-19
 */
public interface IEqShareService {

    /**
     * 查询分享
     *
     * @param shareId 主键
     * @return 分享
     */
    EqShareVo queryById(Long shareId);

    /**
     * 分页查询分享列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 分享分页列表
     */
    TableDataInfo<EqShareVo> queryPageList(EqShareBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的分享列表
     *
     * @param bo 查询条件
     * @return 分享列表
     */
    List<EqShareVo> queryList(EqShareBo bo);

    /**
     * 新增分享
     *
     * @param bo 分享
     * @return 是否新增成功
     */
    Boolean insertByBo(EqShareBo bo);

    /**
     * 修改分享
     *
     * @param bo 分享
     * @return 是否修改成功
     */
    Boolean updateByBo(EqShareBo bo);

    /**
     * 校验并批量删除分享信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 删除家庭成员
     * @param sharedId
     * @return
     */
    Boolean deleteBySharedId(String sharedId);

    /**
     * 删除家庭主体
     * @param shareId
     * @return
     */
    Boolean deleteByShareId(String shareId);
}
