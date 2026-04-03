package org.dromara.system.saas.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.saas.domain.SysSaasApplication;
import org.dromara.system.saas.domain.bo.SysSaasApplicationBo;
import org.dromara.system.saas.domain.vo.SysSaasApplicationVo;
import org.dromara.system.saas.mapper.SysSaasApplicationMapper;
import org.dromara.system.saas.service.ISysSaasApplicationService;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 应用Service业务层处理
 *
 * @author Lion Li
 * @date 2024-10-14
 */
@RequiredArgsConstructor
@Service
public class SysSaasApplicationServiceImpl implements ISysSaasApplicationService {

    private final SysSaasApplicationMapper baseMapper;

    /**
     * 查询应用
     *
     * @param applicationId 主键
     * @return 应用
     */
    @Override
    public SysSaasApplicationVo queryById(Long applicationId) {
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
    public TableDataInfo<SysSaasApplicationVo> queryPageList(SysSaasApplicationBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SysSaasApplication> lqw = buildQueryWrapper(bo);
        Page<SysSaasApplicationVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的应用列表
     *
     * @param bo 查询条件
     * @return 应用列表
     */
    @Override
    public List<SysSaasApplicationVo> queryList(SysSaasApplicationBo bo) {
        LambdaQueryWrapper<SysSaasApplication> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<SysSaasApplication> buildQueryWrapper(SysSaasApplicationBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SysSaasApplication> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getApplicationName()), SysSaasApplication::getApplicationName, bo.getApplicationName());
        lqw.eq(StringUtils.isNotBlank(bo.getApplicationCode()), SysSaasApplication::getApplicationCode, bo.getApplicationCode());
        return lqw;
    }

    /**
     * 新增应用
     *
     * @param bo 应用
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(SysSaasApplicationBo bo) {
        SysSaasApplication add = MapstructUtils.convert(bo, SysSaasApplication.class);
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
    public Boolean updateByBo(SysSaasApplicationBo bo) {
        SysSaasApplication update = MapstructUtils.convert(bo, SysSaasApplication.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(SysSaasApplication entity) {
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
        if (isValid) {
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteByIds(ids) > 0;
    }
}
