package org.dromara.web.service;

import org.dromara.web.domain.vo.EqEquipmentLogVo;
import org.dromara.web.domain.bo.EqEquipmentLogBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 设备状态日志Service接口
 *
 * @author zzc
 * @date 2024-07-19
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

    /**
     * 删除指定日期之前的数据
     * @param date
     * @return
     */
    int deleteLogBeforeDate(String date);
}
