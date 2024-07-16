package org.dromara.system.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.system.domain.EqEquipment;
import org.dromara.system.domain.bo.EqAppHomeBo;
import org.dromara.system.domain.vo.EqEquipmentVo;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.EqAreaEquipmentBo;
import org.dromara.system.domain.vo.EqAreaEquipmentVo;
import org.dromara.system.domain.EqAreaEquipment;
import org.dromara.system.mapper.EqAreaEquipmentMapper;
import org.dromara.system.service.IEqAreaEquipmentService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 用户分布设备关联Service业务层处理
 *
 * @author Lion Li
 * @date 2024-07-14
 */
@RequiredArgsConstructor
@Service
public class EqAreaEquipmentServiceImpl implements IEqAreaEquipmentService {

    private final EqAreaEquipmentMapper baseMapper;

    /**
     * 查询用户分布设备关联
     *
     * @param id 主键
     * @return 用户分布设备关联
     */
    @Override
    public EqAreaEquipmentVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询用户分布设备关联列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 用户分布设备关联分页列表
     */
    @Override
    public TableDataInfo<EqAreaEquipmentVo> queryPageList(EqAreaEquipmentBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EqAreaEquipment> lqw = buildQueryWrapper(bo);
        Page<EqAreaEquipmentVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public TableDataInfo<EqEquipmentVo> selectPageEquipmentList(EqAppHomeBo bo, PageQuery pageQuery) {
        QueryWrapper<EqEquipment> lqw = buildQueryEquipmentWrapper(bo);
        Page<EqEquipmentVo> result = baseMapper.selectPageEquipmentList(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的用户分布设备关联列表
     *
     * @param bo 查询条件
     * @return 用户分布设备关联列表
     */
    @Override
    public List<EqAreaEquipmentVo> queryList(EqAreaEquipmentBo bo) {
        LambdaQueryWrapper<EqAreaEquipment> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<EqAreaEquipment> buildQueryWrapper(EqAreaEquipmentBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EqAreaEquipment> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getAreaId() != null, EqAreaEquipment::getAreaId, bo.getAreaId());
        lqw.eq(bo.getEquipmentId() != null, EqAreaEquipment::getEquipmentId, bo.getEquipmentId());
        return lqw;
    }

    private QueryWrapper<EqEquipment> buildQueryEquipmentWrapper(EqAppHomeBo bo) {
        QueryWrapper<EqEquipment> queryWrapper = Wrappers.query();
        queryWrapper.eq(ObjectUtil.isNotNull(bo.getAreaId()), "ae.area_id", bo.getAreaId());
        return queryWrapper;
    }

    /**
     * 新增用户分布设备关联
     *
     * @param bo 用户分布设备关联
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EqAreaEquipmentBo bo) {
        EqAreaEquipment add = MapstructUtils.convert(bo, EqAreaEquipment.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改用户分布设备关联
     *
     * @param bo 用户分布设备关联
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EqAreaEquipmentBo bo) {
        EqAreaEquipment update = MapstructUtils.convert(bo, EqAreaEquipment.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EqAreaEquipment entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除用户分布设备关联信息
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
}
