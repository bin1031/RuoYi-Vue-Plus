package org.dromara.system.service;

import org.dromara.system.domain.vo.BSellerSortVo;
import org.dromara.system.domain.bo.BSellerSortBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.system.domain.vo.BSellerVo;

import java.util.Collection;
import java.util.List;

/**
 * 上麦顺序Service接口
 *
 * @author Lion Li
 * @date 2025-09-12
 */
public interface IBSellerSortService {

    /**
     * 查询上麦顺序
     *
     * @param id 主键
     * @return 上麦顺序
     */
    BSellerSortVo queryById(Long id);
    /**
     * 查询上麦顺序
     *
     * @param payDate 售卖日期
     * @return 上麦顺序
     */
    BSellerSortVo queryByPayDate(String payDate);

    /**
     * 分页查询上麦顺序列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 上麦顺序分页列表
     */
    TableDataInfo<BSellerSortVo> queryPageList(BSellerSortBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的上麦顺序列表
     *
     * @param bo 查询条件
     * @return 上麦顺序列表
     */
    List<BSellerSortVo> queryList(BSellerSortBo bo);
    /**
     * 查询所有卖家信息
     *
     * @return 卖家信息列表
     */
    List<BSellerVo> querySellerList();
    /**
     * 新增上麦顺序
     *
     * @param bo 上麦顺序
     * @return 是否新增成功
     */
    Boolean insertByBo(BSellerSortBo bo);

    /**
     * 修改上麦顺序
     *
     * @param bo 上麦顺序
     * @return 是否修改成功
     */
    Boolean updateByBo(BSellerSortBo bo);

    /**
     * 校验并批量删除上麦顺序信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
