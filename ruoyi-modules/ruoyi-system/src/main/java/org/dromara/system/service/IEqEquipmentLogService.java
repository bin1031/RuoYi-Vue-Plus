package org.dromara.system.service;

import org.dromara.system.domain.vo.EqEquipmentLogVo;
import org.dromara.system.domain.bo.EqEquipmentLogBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 设备状态日志Service接口
 *
 * @author Lion Li
 * @date 2024-07-14
 */
public interface IEqEquipmentLogService {

    /**
     * 查询设备状态日志
     *
     * @param logId 主键
     * @return 设备状态日志
     */
    EqEquipmentLogVo queryById(Long logId);

    /**
     * 分页查询设备状态日志列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 设备状态日志分页列表
     */
    TableDataInfo<EqEquipmentLogVo> queryPageList(EqEquipmentLogBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的设备状态日志列表
     *
     * @param bo 查询条件
     * @return 设备状态日志列表
     */
    List<EqEquipmentLogVo> queryList(EqEquipmentLogBo bo);

    /**
     * 新增设备状态日志
     *
     * @param bo 设备状态日志
     * @return 是否新增成功
     */
    Boolean insertByBo(EqEquipmentLogBo bo);

    /**
     * 修改设备状态日志
     *
     * @param bo 设备状态日志
     * @return 是否修改成功
     */
    Boolean updateByBo(EqEquipmentLogBo bo);

    /**
     * 校验并批量删除设备状态日志信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
