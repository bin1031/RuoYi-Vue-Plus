package org.dromara.web.service.impl;

import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.system.domain.SysOperLog;
import org.springframework.stereotype.Service;
import org.dromara.web.domain.bo.EqEquipmentLogBo;
import org.dromara.web.domain.vo.EqEquipmentLogVo;
import org.dromara.web.domain.EqEquipmentLog;
import org.dromara.web.mapper.EqEquipmentLogMapper;
import org.dromara.web.service.IEqEquipmentLogService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 设备状态日志Service业务层处理
 *
 * @author zzc
 * @date 2024-07-19
 */
@RequiredArgsConstructor
@Service
public class EqEquipmentLogServiceImpl implements IEqEquipmentLogService {

    private final EqEquipmentLogMapper baseMapper;

    /**
     * 查询设备状态日志
     *
     * @param logId 主键
     * @return 设备状态日志
     */
    @Override
    public EqEquipmentLogVo queryById(Long logId){
        return baseMapper.selectVoById(logId);
    }

    /**
     * 分页查询设备状态日志列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 设备状态日志分页列表
     */
    @Override
    public TableDataInfo<EqEquipmentLogVo> queryPageList(EqEquipmentLogBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EqEquipmentLog> lqw = buildQueryWrapper(bo);
        Page<EqEquipmentLogVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的设备状态日志列表
     *
     * @param bo 查询条件
     * @return 设备状态日志列表
     */
    @Override
    public List<EqEquipmentLogVo> queryList(EqEquipmentLogBo bo) {
        LambdaQueryWrapper<EqEquipmentLog> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<EqEquipmentLog> buildQueryWrapper(EqEquipmentLogBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EqEquipmentLog> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getUserId() != null, EqEquipmentLog::getUserId, bo.getUserId());
        lqw.eq(bo.getEquipmentId() != null, EqEquipmentLog::getEquipmentId, bo.getEquipmentId());
        lqw.eq(StringUtils.isNotBlank(bo.getEquipmentCode()), EqEquipmentLog::getEquipmentCode, bo.getEquipmentCode());
        lqw.eq(bo.getStatus() != null, EqEquipmentLog::getStatus, bo.getStatus());
        lqw.eq(bo.getFaultStatus() != null, EqEquipmentLog::getFaultStatus, bo.getFaultStatus());
        lqw.eq(bo.getLineStatus() != null, EqEquipmentLog::getLineStatus, bo.getLineStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getCreatedYearDay()), EqEquipmentLog::getCreatedYearDay, bo.getCreatedYearDay());
        lqw.eq(bo.getCreatedHourSecond() != null, EqEquipmentLog::getCreatedHourSecond, bo.getCreatedHourSecond());
        lqw.eq(bo.getDayOfWeek() != null, EqEquipmentLog::getDayOfWeek, bo.getDayOfWeek());
//        lqw.between(params.get("beginTime") != null && params.get("endTime") != null,
//            EqEquipmentLog::getCreateTime, params.get("beginTime"), params.get("endTime"));
        lqw.between(params.get("beginCreateTime") != null && params.get("endCreateTime") != null,
            EqEquipmentLog::getCreateTime ,params.get("beginCreateTime"), params.get("endCreateTime"));
        lqw.orderByDesc(EqEquipmentLog::getCreateTime);
        return lqw;
    }

    /**
     * 新增设备状态日志
     *
     * @param bo 设备状态日志
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EqEquipmentLogBo bo) {
        EqEquipmentLog add = MapstructUtils.convert(bo, EqEquipmentLog.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setLogId(add.getLogId());
        }
        return flag;
    }

    /**
     * 修改设备状态日志
     *
     * @param bo 设备状态日志
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EqEquipmentLogBo bo) {
        EqEquipmentLog update = MapstructUtils.convert(bo, EqEquipmentLog.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EqEquipmentLog entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除设备状态日志信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteByIds(ids) > 0;
    }

    @Override
    public int deleteLogBeforeDate(String date) {
        LambdaQueryWrapper<EqEquipmentLog> lqw = Wrappers.lambdaQuery();
        lqw.le(EqEquipmentLog::getCreatedYearDay,date);
        return baseMapper.delete(lqw);
    }
}
