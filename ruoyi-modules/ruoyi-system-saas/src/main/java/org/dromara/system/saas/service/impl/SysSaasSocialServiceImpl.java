package org.dromara.system.saas.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.system.saas.domain.SysSaasSocial;
import org.dromara.system.saas.domain.bo.SysSaasSocialBo;
import org.dromara.system.saas.domain.vo.SysSaasSocialVo;
import org.dromara.system.saas.mapper.SysSaasSocialMapper;
import org.dromara.system.saas.service.ISysSaasSocialService;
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
public class SysSaasSocialServiceImpl implements ISysSaasSocialService {

    private final SysSaasSocialMapper baseMapper;


    /**
     * 查询社会化关系
     */
    @Override
    public SysSaasSocialVo queryById(String id) {
        return baseMapper.selectVoById(id);
    }

    /**
     * 授权列表
     */
    @Override
    public List<SysSaasSocialVo> queryList(SysSaasSocialBo bo) {
        LambdaQueryWrapper<SysSaasSocial> lqw = new LambdaQueryWrapper<SysSaasSocial>()
            .eq(ObjectUtil.isNotNull(bo.getUserId()), SysSaasSocial::getUserId, bo.getUserId())
            .eq(StringUtils.isNotBlank(bo.getAuthId()), SysSaasSocial::getAuthId, bo.getAuthId())
            .eq(StringUtils.isNotBlank(bo.getSource()), SysSaasSocial::getSource, bo.getSource());
        return baseMapper.selectVoList(lqw);
    }

    @Override
    public List<SysSaasSocialVo> queryListByUserId(Long userId) {
        return baseMapper.selectVoList(new LambdaQueryWrapper<SysSaasSocial>().eq(SysSaasSocial::getUserId, userId));
    }


    /**
     * 新增社会化关系
     */
    @Override
    public Boolean insertByBo(SysSaasSocialBo bo) {
        SysSaasSocial add = MapstructUtils.convert(bo, SysSaasSocial.class);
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
    public Boolean updateByBo(SysSaasSocialBo bo) {
        SysSaasSocial update = MapstructUtils.convert(bo, SysSaasSocial.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(SysSaasSocial entity) {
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
    public List<SysSaasSocialVo> selectByAuthId(String authId) {
        return baseMapper.selectVoList(new LambdaQueryWrapper<SysSaasSocial>().eq(SysSaasSocial::getAuthId, authId));
    }

}
