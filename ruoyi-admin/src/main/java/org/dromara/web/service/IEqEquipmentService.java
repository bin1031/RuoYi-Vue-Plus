package org.dromara.web.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import org.dromara.web.domain.bo.*;
import org.dromara.web.domain.vo.*;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 设备信息Service接口
 *
 * @author zzc
 * @date 2024-07-19
 */
public interface IEqEquipmentService {

    /**
     * 查询设备信息
     *
     * @param equipmentId 主键
     * @return 设备信息
     */
    EqEquipmentVo queryById(Long equipmentId);

    /**
     * 分页查询设备信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 设备信息分页列表
     */
    TableDataInfo<EqEquipmentVo> queryPageList(EqEquipmentBo bo, PageQuery pageQuery,boolean shared,List<Long> equipmentIdIds);


    void initEqEquipmentVo(List<EqEquipmentVo> records);

    /**
     * 查询符合条件的设备信息列表
     *
     * @param bo 查询条件
     * @return 设备信息列表
     */
    List<EqEquipmentVo> queryList(EqEquipmentBo bo);

    /**
     * 新增设备信息
     *
     * @param bo 设备信息
     * @return 是否新增成功
     */
    Boolean insertByBo(EqEquipmentBo bo);

    /**
     * 修改设备信息
     *
     * @param bo 设备信息
     * @return 是否修改成功
     */
    Boolean updateByBo(EqEquipmentBo bo);

    /**
     * 校验并批量删除设备信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    String operate(EqDeviceCmdBo bo);

    String setting(EqDeviceSetBo bo);

    /**
     * 获取设备信息
     * @param bo
     * @return
     */
    EqEquipmentDetailVo getDeviceMsg(EqAppHomeBo bo);

    /**
     * 绑定设备
     *
     * @param bo
     * @return
     */
    Long bindDevice(EqAppHomeBo bo);

    /**
     * 批量更新
     * @param bos
     * @return
     */
    boolean updateByBos(List<EqAppHomeBo> bos);

    /**
     * 查询用户设备列表
     * @param bo
     * @param pageQuery
     * @return
     */
    IPage<EqUserEquipmentVo> queryEqUserEquipment(EqUserEquipmentBo bo, PageQuery pageQuery);

    /**
     * 设备统计
     * @param type
     * @return
     */
    EqEquipmentStatisticsVo selectEquipmentStatistic(Integer type, String startTime, String endTime);

    String ota(String equipmentCode);
    public EqVersionBo otaVersion(String equipmentCode);
}
