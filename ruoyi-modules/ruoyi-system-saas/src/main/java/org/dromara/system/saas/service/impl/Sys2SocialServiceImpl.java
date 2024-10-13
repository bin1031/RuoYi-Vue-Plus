package org.dromara.system.saas.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.system.saas.domain.Sys2Social;
import org.dromara.system.saas.domain.bo.Sys2SocialBo;
import org.dromara.system.saas.domain.vo.Sys2SocialVo;
import org.dromara.system.saas.mapper.Sys2SocialMapper;
import org.dromara.system.saas.service.ISys2SocialService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 社会化关系Service业务层处理
 *
 * @author thiszhc
 * @date 2023-06-12
 */
@RequiredArgsConstructor
@Service
public class Sys2SocialServiceImpl implements ISys2SocialService {

    private final Sys2SocialMapper baseMapper;


    /**
     * 查询社会化关系
     */
    @Override
    public Sys2SocialVo queryById(String id) {
        return baseMapper.selectVoById(id);
    }

    /**
     * 授权列表
     */
    @Override
    public List<Sys2SocialVo> queryList(Sys2SocialBo bo) {
        LambdaQueryWrapper<Sys2Social> lqw = new LambdaQueryWrapper<Sys2Social>()
            .eq(ObjectUtil.isNotNull(bo.getUserId()), Sys2Social::getUserId, bo.getUserId())
            .eq(StringUtils.isNotBlank(bo.getAuthId()), Sys2Social::getAuthId, bo.getAuthId())
            .eq(StringUtils.isNotBlank(bo.getSource()), Sys2Social::getSource, bo.getSource());
        return baseMapper.selectVoList(lqw);
    }

    @Override
    public List<Sys2SocialVo> queryListByUserId(Long userId) {
        return baseMapper.selectVoList(new LambdaQueryWrapper<Sys2Social>().eq(Sys2Social::getUserId, userId));
    }


    /**
     * 新增社会化关系
     */
    @Override
    public Boolean insertByBo(Sys2SocialBo bo) {
        Sys2Social add = MapstructUtils.convert(bo, Sys2Social.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            if (add != null) {
                bo.setId(add.getId());
            } else {
                return false;
            }
        }
        return flag;
    }

    /**
     * 更新社会化关系
     */
    @Override
    public Boolean updateByBo(Sys2SocialBo bo) {
        Sys2Social update = MapstructUtils.convert(bo, Sys2Social.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(Sys2Social entity) {
        //TODO 做一些数据校验,如唯一约束
    }


    /**
     * 删除社会化关系
     */
    @Override
    public Boolean deleteWithValidById(Long id) {
        return baseMapper.deleteById(id) > 0;
    }


    /**
     * 根据 authId 查询用户信息
     *
     * @param authId 认证id
     * @return 授权信息
     */
    @Override
    public List<Sys2SocialVo> selectByAuthId(String authId) {
        return baseMapper.selectVoList(new LambdaQueryWrapper<Sys2Social>().eq(Sys2Social::getAuthId, authId));
    }

}
