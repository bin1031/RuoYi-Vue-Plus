package org.dromara.web.service;

import org.dromara.web.domain.vo.EqFamilyVo;
import org.dromara.web.domain.bo.EqFamilyBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 我的家庭Service接口
 *
 * @author zzc
 * @date 2024-07-19
 */
public interface IEqFamilyService {

    /**
     * 查询我的家庭
     *
     * @param familyId 主键
     * @return 我的家庭
     */
    EqFamilyVo queryById(Long familyId);

    /**
     * 分页查询我的家庭列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 我的家庭分页列表
     */
    TableDataInfo<EqFamilyVo> queryPageList(EqFamilyBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的我的家庭列表
     *
     * @param bo 查询条件
     * @return 我的家庭列表
     */
    List<EqFamilyVo> queryList(EqFamilyBo bo);

    /**
     * 新增我的家庭
     *
     * @param bo 我的家庭
     * @return 是否新增成功
     */
    Boolean insertByBo(EqFamilyBo bo);

    /**
     * 修改我的家庭
     *
     * @param bo 我的家庭
     * @return 是否修改成功
     */
    Boolean updateByBo(EqFamilyBo bo);

    /**
     * 校验并批量删除我的家庭信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
