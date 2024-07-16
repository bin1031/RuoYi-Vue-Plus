package org.dromara.system.service;

import org.dromara.system.domain.bo.EqAppHomeBo;
import org.dromara.system.domain.vo.EqAreaEquipmentVo;
import org.dromara.system.domain.bo.EqAreaEquipmentBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.system.domain.vo.EqEquipmentVo;

import java.util.Collection;
import java.util.List;

/**
 * 用户分布设备关联Service接口
 *
 * @author Lion Li
 * @date 2024-07-14
 */
public interface IEqAreaEquipmentService {

    /**
     * 查询用户分布设备关联
     *
     * @param id 主键
     * @return 用户分布设备关联
     */
    EqAreaEquipmentVo queryById(Long id);

    /**
     * 分页查询用户分布设备关联列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 用户分布设备关联分页列表
     */
    TableDataInfo<EqAreaEquipmentVo> queryPageList(EqAreaEquipmentBo bo, PageQuery pageQuery);

    /**
     * 查询用户分布设备关联列表详情
     * @param bo
     * @param pageQuery
     * @return
     */
    TableDataInfo<EqEquipmentVo> selectPageEquipmentList(EqAppHomeBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的用户分布设备关联列表
     *
     * @param bo 查询条件
     * @return 用户分布设备关联列表
     */
    List<EqAreaEquipmentVo> queryList(EqAreaEquipmentBo bo);

    /**
     * 新增用户分布设备关联
     *
     * @param bo 用户分布设备关联
     * @return 是否新增成功
     */
    Boolean insertByBo(EqAreaEquipmentBo bo);

    /**
     * 修改用户分布设备关联
     *
     * @param bo 用户分布设备关联
     * @return 是否修改成功
     */
    Boolean updateByBo(EqAreaEquipmentBo bo);

    /**
     * 校验并批量删除用户分布设备关联信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
