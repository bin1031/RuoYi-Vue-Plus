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
import org.dromara.system.domain.bo.EqAreaBo;
import org.dromara.system.domain.vo.EqAreaVo;
import org.dromara.system.domain.EqArea;
import org.dromara.system.mapper.EqAreaMapper;
import org.dromara.system.service.IEqAreaService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 分布管理Service业务层处理
 *
 * @author Lion Li
 * @date 2024-07-14
 */
@RequiredArgsConstructor
@Service
public class EqAreaServiceImpl implements IEqAreaService {

    private final EqAreaMapper baseMapper;

    /**
     * 查询分布管理
     *
     * @param areaId 主键
     * @return 分布管理
     */
    @Override
    public EqAreaVo queryById(Long areaId){
        return baseMapper.selectVoById(areaId);
    }

    /**
     * 分页查询分布管理列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 分布管理分页列表
     */
    @Override
    public TableDataInfo<EqAreaVo> queryPageList(EqAreaBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EqArea> lqw = buildQueryWrapper(bo);
        Page<EqAreaVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的分布管理列表
     *
     * @param bo 查询条件
     * @return 分布管理列表
     */
    @Override
    public List<EqAreaVo> queryList(EqAreaBo bo) {
        LambdaQueryWrapper<EqArea> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<EqArea> buildQueryWrapper(EqAreaBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EqArea> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getUserId() != null, EqArea::getUserId, bo.getUserId());
        lqw.like(StringUtils.isNotBlank(bo.getAreaName()), EqArea::getAreaName, bo.getAreaName());
        lqw.eq(StringUtils.isNotBlank(bo.getDescription()), EqArea::getDescription, bo.getDescription());
        return lqw;
    }

    /**
     * 新增分布管理
     *
     * @param bo 分布管理
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EqAreaBo bo) {
        EqArea add = MapstructUtils.convert(bo, EqArea.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setAreaId(add.getAreaId());
        }
        return flag;
    }

    /**
     * 修改分布管理
     *
     * @param bo 分布管理
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EqAreaBo bo) {
        EqArea update = MapstructUtils.convert(bo, EqArea.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EqArea entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除分布管理信息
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
