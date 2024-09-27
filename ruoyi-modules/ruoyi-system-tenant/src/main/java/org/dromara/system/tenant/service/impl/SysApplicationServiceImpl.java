package org.dromara.system.tenant.service.impl;

import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.system.tenant.domain.SysApplication;
import org.dromara.system.tenant.domain.bo.SysApplicationBo;
import org.dromara.system.tenant.domain.vo.SysApplicationVo;
import org.dromara.system.tenant.mapper.SysApplicationMapper;
import org.dromara.system.tenant.service.ISysApplicationService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 应用Service业务层处理
 *
 * @author Lion Li
 * @date 2024-09-22
 */
@RequiredArgsConstructor
@Service
public class SysApplicationServiceImpl implements ISysApplicationService {

    private final SysApplicationMapper baseMapper;

    /**
     * 查询应用
     *
     * @param applicationId 主键
     * @return 应用
     */
    @Override
    public SysApplicationVo queryById(Long applicationId){
        return baseMapper.selectVoById(applicationId);
    }

    /**
     * 分页查询应用列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 应用分页列表
     */
    @Override
    public TableDataInfo<SysApplicationVo> queryPageList(SysApplicationBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SysApplication> lqw = buildQueryWrapper(bo);
        Page<SysApplicationVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的应用列表
     *
     * @param bo 查询条件
     * @return 应用列表
     */
    @Override
    public List<SysApplicationVo> queryList(SysApplicationBo bo) {
        LambdaQueryWrapper<SysApplication> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<SysApplication> buildQueryWrapper(SysApplicationBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SysApplication> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getApplicationName()), SysApplication::getApplicationName, bo.getApplicationName());
        lqw.eq(StringUtils.isNotBlank(bo.getApplicationCode()), SysApplication::getApplicationCode, bo.getApplicationCode());
        return lqw;
    }

    /**
     * 新增应用
     *
     * @param bo 应用
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(SysApplicationBo bo) {
        SysApplication add = MapstructUtils.convert(bo, SysApplication.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setApplicationId(add.getApplicationId());
        }
        return flag;
    }

    /**
     * 修改应用
     *
     * @param bo 应用
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(SysApplicationBo bo) {
        SysApplication update = MapstructUtils.convert(bo, SysApplication.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(SysApplication entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除应用信息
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
