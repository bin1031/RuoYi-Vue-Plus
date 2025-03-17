package org.dromara.business.service;

import org.dromara.business.domain.bo.BcCargoLocationBo;
import org.dromara.business.domain.vo.BcCargoLocationVo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * @Author zengdy
 * @Description 货位信息Service接口
 * @Date 2025/3/17 15:27
 * @Version 1.0
 */
public interface IBcCargoLocationService {
    /**
     * 查询货位信息
     *
     * @param locationId 主键
     * @return 货位信息
     */
    BcCargoLocationVo queryById(Long locationId);

    /**
     * 分页查询货位信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 货位信息分页列表
     */
    TableDataInfo<BcCargoLocationVo> queryPageList(BcCargoLocationBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的货位信息列表
     *
     * @param bo 查询条件
     * @return 货位信息列表
     */
    List<BcCargoLocationVo> queryList(BcCargoLocationBo bo);

    /**
     * 新增货位信息
     *
     * @param bo 货位信息
     * @return 是否新增成功
     */
    Boolean insertByBo(BcCargoLocationBo bo);

    /**
     * 修改货位信息
     *
     * @param bo 货位信息
     * @return 是否修改成功
     */
    Boolean updateByBo(BcCargoLocationBo bo);

    /**
     * 校验并批量删除货位信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
