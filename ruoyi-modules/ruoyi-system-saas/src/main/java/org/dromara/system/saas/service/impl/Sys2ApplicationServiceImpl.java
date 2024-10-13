package org.dromara.system.saas.service.impl;

import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.system.saas.domain.Sys2Application;
import org.dromara.system.saas.domain.bo.Sys2ApplicationBo;
import org.dromara.system.saas.domain.vo.Sys2ApplicationVo;
import org.dromara.system.saas.mapper.Sys2ApplicationMapper;
import org.dromara.system.saas.service.ISys2ApplicationService;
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
public class Sys2ApplicationServiceImpl implements ISys2ApplicationService {

    private final Sys2ApplicationMapper baseMapper;

    /**
     * 查询应用
     *
     * @param applicationId 主键
     * @return 应用
     */
    @Override
    public Sys2ApplicationVo queryById(Long applicationId){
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
    public TableDataInfo<Sys2ApplicationVo> queryPageList(Sys2ApplicationBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<Sys2Application> lqw = buildQueryWrapper(bo);
        Page<Sys2ApplicationVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的应用列表
     *
     * @param bo 查询条件
     * @return 应用列表
     */
    @Override
    public List<Sys2ApplicationVo> queryList(Sys2ApplicationBo bo) {
        LambdaQueryWrapper<Sys2Application> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<Sys2Application> buildQueryWrapper(Sys2ApplicationBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<Sys2Application> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getApplicationName()), Sys2Application::getApplicationName, bo.getApplicationName());
        lqw.eq(StringUtils.isNotBlank(bo.getApplicationCode()), Sys2Application::getApplicationCode, bo.getApplicationCode());
        return lqw;
    }

    /**
     * 新增应用
     *
     * @param bo 应用
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(Sys2ApplicationBo bo) {
        Sys2Application add = MapstructUtils.convert(bo, Sys2Application.class);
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
    public Boolean updateByBo(Sys2ApplicationBo bo) {
        Sys2Application update = MapstructUtils.convert(bo, Sys2Application.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(Sys2Application entity){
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
