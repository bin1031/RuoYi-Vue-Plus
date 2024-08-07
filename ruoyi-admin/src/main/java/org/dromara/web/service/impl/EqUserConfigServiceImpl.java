package org.dromara.web.service.impl;

import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.common.satoken.utils.LoginHelper;
import org.springframework.stereotype.Service;
import org.dromara.web.domain.bo.EqUserConfigBo;
import org.dromara.web.domain.vo.EqUserConfigVo;
import org.dromara.web.domain.EqUserConfig;
import org.dromara.web.mapper.EqUserConfigMapper;
import org.dromara.web.service.IEqUserConfigService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 用户配置Service业务层处理
 *
 * @author zzc
 * @date 2024-07-19
 */
@RequiredArgsConstructor
@Service
public class EqUserConfigServiceImpl implements IEqUserConfigService {

    private final EqUserConfigMapper baseMapper;

    /**
     * 查询用户配置
     *
     * @param configId 主键
     * @return 用户配置
     */
    @Override
    public EqUserConfigVo queryById(Long configId){
        return baseMapper.selectVoById(configId);
    }

    /**
     * 分页查询用户配置列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 用户配置分页列表
     */
    @Override
    public TableDataInfo<EqUserConfigVo> queryPageList(EqUserConfigBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EqUserConfig> lqw = buildQueryWrapper(bo);
        Page<EqUserConfigVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的用户配置列表
     *
     * @param bo 查询条件
     * @return 用户配置列表
     */
    @Override
    public List<EqUserConfigVo> queryList(EqUserConfigBo bo) {
        LambdaQueryWrapper<EqUserConfig> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<EqUserConfig> buildQueryWrapper(EqUserConfigBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EqUserConfig> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getUserId() != null, EqUserConfig::getUserId, bo.getUserId());
        lqw.eq(bo.getTimezoneType() != null, EqUserConfig::getTimezoneType, bo.getTimezoneType());
        lqw.eq(bo.getTimeFormat() != null, EqUserConfig::getTimeFormat, bo.getTimeFormat());
        lqw.eq(bo.getLanguageType() != null, EqUserConfig::getLanguageType, bo.getLanguageType());
        return lqw;
    }

    /**
     * 新增用户配置
     *
     * @param bo 用户配置
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EqUserConfigBo bo) {
        EqUserConfig add = MapstructUtils.convert(bo, EqUserConfig.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setConfigId(add.getConfigId());
        }
        return flag;
    }

    /**
     * 修改用户配置
     *
     * @param bo 用户配置
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EqUserConfigBo bo) {
        EqUserConfig update = MapstructUtils.convert(bo, EqUserConfig.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EqUserConfig entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除用户配置信息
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
    public EqUserConfigVo userConfig() {
        Long userId = LoginHelper.getUserId();
        LambdaQueryWrapper<EqUserConfig> wrapper = Wrappers.lambdaQuery();
        return baseMapper.selectVoOne(wrapper.eq(EqUserConfig::getUserId, userId));
    }
}
