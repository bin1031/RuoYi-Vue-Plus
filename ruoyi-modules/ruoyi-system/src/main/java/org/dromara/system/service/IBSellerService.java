package org.dromara.system.service;

import org.dromara.system.domain.vo.BSellerVo;
import org.dromara.system.domain.bo.BSellerBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 卖家信息Service接口
 *
 * @author Lion Li
 * @date 2025-09-12
 */
public interface IBSellerService {

    /**
     * 查询卖家信息
     *
     * @param id 主键
     * @return 卖家信息
     */
    BSellerVo queryById(Long id);

    /**
     * 分页查询卖家信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 卖家信息分页列表
     */
    TableDataInfo<BSellerVo> queryPageList(BSellerBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的卖家信息列表
     *
     * @param bo 查询条件
     * @return 卖家信息列表
     */
    List<BSellerVo> queryList(BSellerBo bo);

    /**
     * 新增卖家信息
     *
     * @param bo 卖家信息
     * @return 是否新增成功
     */
    Boolean insertByBo(BSellerBo bo);

    /**
     * 修改卖家信息
     *
     * @param bo 卖家信息
     * @return 是否修改成功
     */
    Boolean updateByBo(BSellerBo bo);

    /**
     * 校验并批量删除卖家信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
