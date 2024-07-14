package org.dromara.system.service.impl;

import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.EqFamilyBo;
import org.dromara.system.domain.vo.EqFamilyVo;
import org.dromara.system.domain.EqFamily;
import org.dromara.system.mapper.EqFamilyMapper;
import org.dromara.system.service.IEqFamilyService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 【请填写功能名称】Service业务层处理
 *
 * @author Lion Li
 * @date 2024-07-14
 */
@RequiredArgsConstructor
@Service
public class EqFamilyServiceImpl implements IEqFamilyService {

    private final EqFamilyMapper baseMapper;

    /**
     * 查询【请填写功能名称】
     *
     * @param familyId 主键
     * @return 【请填写功能名称】
     */
    @Override
    public EqFamilyVo queryById(Long familyId){
        return baseMapper.selectVoById(familyId);
    }

    /**
     * 分页查询【请填写功能名称】列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 【请填写功能名称】分页列表
     */
    @Override
    public TableDataInfo<EqFamilyVo> queryPageList(EqFamilyBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EqFamily> lqw = buildQueryWrapper(bo);
        Page<EqFamilyVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的【请填写功能名称】列表
     *
     * @param bo 查询条件
     * @return 【请填写功能名称】列表
     */
    @Override
    public List<EqFamilyVo> queryList(EqFamilyBo bo) {
        LambdaQueryWrapper<EqFamily> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<EqFamily> buildQueryWrapper(EqFamilyBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EqFamily> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getUserId() != null, EqFamily::getUserId, bo.getUserId());
        lqw.like(StringUtils.isNotBlank(bo.getFamilyName()), EqFamily::getFamilyName, bo.getFamilyName());
        return lqw;
    }

    /**
     * 新增【请填写功能名称】
     *
     * @param bo 【请填写功能名称】
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EqFamilyBo bo) {
        EqFamily add = MapstructUtils.convert(bo, EqFamily.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setFamilyId(add.getFamilyId());
        }
        return flag;
    }

    /**
     * 修改【请填写功能名称】
     *
     * @param bo 【请填写功能名称】
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EqFamilyBo bo) {
        EqFamily update = MapstructUtils.convert(bo, EqFamily.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EqFamily entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除【请填写功能名称】信息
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
