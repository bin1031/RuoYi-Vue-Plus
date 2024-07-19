package org.dromara.web.service.impl;

import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.web.domain.bo.EqAppHomeBo;
import org.springframework.stereotype.Service;
import org.dromara.web.domain.bo.EqEquipmentBo;
import org.dromara.web.domain.vo.EqEquipmentVo;
import org.dromara.web.domain.EqEquipment;
import org.dromara.web.mapper.EqEquipmentMapper;
import org.dromara.web.service.IEqEquipmentService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 设备信息Service业务层处理
 *
 * @author zzc
 * @date 2024-07-19
 */
@RequiredArgsConstructor
@Service
public class EqEquipmentServiceImpl implements IEqEquipmentService {

    private final EqEquipmentMapper baseMapper;

    /**
     * 查询设备信息
     *
     * @param equipmentId 主键
     * @return 设备信息
     */
    @Override
    public EqEquipmentVo queryById(Long equipmentId){
        return baseMapper.selectVoById(equipmentId);
    }

    /**
     * 分页查询设备信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 设备信息分页列表
     */
    @Override
    public TableDataInfo<EqEquipmentVo> queryPageList(EqEquipmentBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EqEquipment> lqw = buildQueryWrapper(bo);
        Page<EqEquipmentVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的设备信息列表
     *
     * @param bo 查询条件
     * @return 设备信息列表
     */
    @Override
    public List<EqEquipmentVo> queryList(EqEquipmentBo bo) {
        LambdaQueryWrapper<EqEquipment> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<EqEquipment> buildQueryWrapper(EqEquipmentBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EqEquipment> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getAreaId() != null, EqEquipment::getAreaId, bo.getAreaId());
        lqw.eq(bo.getType() != null, EqEquipment::getType, bo.getType());
        lqw.like(StringUtils.isNotBlank(bo.getUserName()), EqEquipment::getUserName, bo.getUserName());
        lqw.like(StringUtils.isNotBlank(bo.getNickName()), EqEquipment::getNickName, bo.getNickName());
        lqw.eq(StringUtils.isNotBlank(bo.getEquipmentCode()), EqEquipment::getEquipmentCode, bo.getEquipmentCode());
        lqw.like(StringUtils.isNotBlank(bo.getEquipmentName()), EqEquipment::getEquipmentName, bo.getEquipmentName());
        lqw.eq(bo.getStatus() != null, EqEquipment::getStatus, bo.getStatus());
        lqw.eq(bo.getFaultStatus() != null, EqEquipment::getFaultStatus, bo.getFaultStatus());
        lqw.eq(bo.getLineStatus() != null, EqEquipment::getLineStatus, bo.getLineStatus());
        return lqw;
    }

    /**
     * 新增设备信息
     *
     * @param bo 设备信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EqEquipmentBo bo) {
        EqEquipment add = MapstructUtils.convert(bo, EqEquipment.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setEquipmentId(add.getEquipmentId());
        }
        return flag;
    }

    /**
     * 修改设备信息
     *
     * @param bo 设备信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EqEquipmentBo bo) {
        EqEquipment update = MapstructUtils.convert(bo, EqEquipment.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EqEquipment entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除设备信息信息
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
    public String operate(EqAppHomeBo bo) {
        //todo 调用iot平台 进行指令发送
        int operateType = bo.getOperateType();
        switch (operateType){
            case 1:
                // todo 调用iot平台进行控制
                break;
            case 2:

                break;
            case 3:

                break;
            default:
                return "指令类型错误";
        }
        //增加操作次数 更新到设备表中
        return null;
    }

}
