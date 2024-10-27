package org.dromara.web.service;

import org.dromara.web.domain.vo.EqClientIdVo;
import org.dromara.web.domain.bo.EqClientIdBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 客户端与用户关联Service接口
 *
 * @author zzc
 * @date 2024-10-27
 */
public interface IEqClientIdService {

    /**
     * 查询客户端与用户关联
     *
     * @param id 主键
     * @return 客户端与用户关联
     */
    EqClientIdVo queryById(Long id);

    /**
     * 分页查询客户端与用户关联列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 客户端与用户关联分页列表
     */
    TableDataInfo<EqClientIdVo> queryPageList(EqClientIdBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的客户端与用户关联列表
     *
     * @param bo 查询条件
     * @return 客户端与用户关联列表
     */
    List<EqClientIdVo> queryList(EqClientIdBo bo);

    /**
     * 新增客户端与用户关联
     *
     * @param bo 客户端与用户关联
     * @return 是否新增成功
     */
    Boolean insertByBo(EqClientIdBo bo);

    /**
     * 保存客户端与用户关联 新增或更新
     * @param bo
     * @return
     */
    Boolean saveBo(EqClientIdBo bo);

    /**
     * 修改客户端与用户关联
     *
     * @param bo 客户端与用户关联
     * @return 是否修改成功
     */
    Boolean updateByBo(EqClientIdBo bo);

    /**
     * 校验并批量删除客户端与用户关联信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
