package org.dromara.system.saas.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.constant.CacheNames;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.json.utils.JsonUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.oss.constant.OssConstant;
import org.dromara.common.redis.utils.CacheUtils;
import org.dromara.common.redis.utils.RedisUtils;
import org.dromara.system.saas.domain.Sys2OssConfig;
import org.dromara.system.saas.domain.bo.Sys2OssConfigBo;
import org.dromara.system.saas.domain.vo.Sys2OssConfigVo;
import org.dromara.system.saas.mapper.Sys2OssConfigMapper;
import org.dromara.system.saas.service.ISys2OssConfigService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.List;

/**
 * 对象存储配置Service业务层处理
 *
 * @author Lion Li
 * @author 孤舟烟雨
 * @date 2021-08-13
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class Sys2OssConfigServiceImpl implements ISys2OssConfigService {

    private final Sys2OssConfigMapper baseMapper;

    /**
     * 项目启动时，初始化参数到缓存，加载配置类
     */
    @Override
    public void init() {
        List<Sys2OssConfig> list = baseMapper.selectList();
        // 加载OSS初始化配置
        for (Sys2OssConfig config : list) {
            String configKey = config.getConfigKey();
            if ("0".equals(config.getStatus())) {
                RedisUtils.setCacheObject(OssConstant.DEFAULT_CONFIG_KEY, configKey);
            }
            CacheUtils.put(CacheNames.SYS_OSS_CONFIG, config.getConfigKey(), JsonUtils.toJsonString(config));
        }
    }

    @Override
    public Sys2OssConfigVo queryById(Long ossConfigId) {
        return baseMapper.selectVoById(ossConfigId);
    }

    @Override
    public TableDataInfo<Sys2OssConfigVo> queryPageList(Sys2OssConfigBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<Sys2OssConfig> lqw = buildQueryWrapper(bo);
        Page<Sys2OssConfigVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }


    private LambdaQueryWrapper<Sys2OssConfig> buildQueryWrapper(Sys2OssConfigBo bo) {
        LambdaQueryWrapper<Sys2OssConfig> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getConfigKey()), Sys2OssConfig::getConfigKey, bo.getConfigKey());
        lqw.like(StringUtils.isNotBlank(bo.getBucketName()), Sys2OssConfig::getBucketName, bo.getBucketName());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), Sys2OssConfig::getStatus, bo.getStatus());
        lqw.orderByAsc(Sys2OssConfig::getOssConfigId);
        return lqw;
    }

    @Override
    public Boolean insertByBo(Sys2OssConfigBo bo) {
        Sys2OssConfig config = MapstructUtils.convert(bo, Sys2OssConfig.class);
        validEntityBeforeSave(config);
        boolean flag = baseMapper.insert(config) > 0;
        if (flag) {
            // 从数据库查询完整的数据做缓存
            config = baseMapper.selectById(config.getOssConfigId());
            CacheUtils.put(CacheNames.SYS_OSS_CONFIG, config.getConfigKey(), JsonUtils.toJsonString(config));
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(Sys2OssConfigBo bo) {
        Sys2OssConfig config = MapstructUtils.convert(bo, Sys2OssConfig.class);
        validEntityBeforeSave(config);
        LambdaUpdateWrapper<Sys2OssConfig> luw = new LambdaUpdateWrapper<>();
        luw.set(ObjectUtil.isNull(config.getPrefix()), Sys2OssConfig::getPrefix, "");
        luw.set(ObjectUtil.isNull(config.getRegion()), Sys2OssConfig::getRegion, "");
        luw.set(ObjectUtil.isNull(config.getExt1()), Sys2OssConfig::getExt1, "");
        luw.set(ObjectUtil.isNull(config.getRemark()), Sys2OssConfig::getRemark, "");
        luw.eq(Sys2OssConfig::getOssConfigId, config.getOssConfigId());
        boolean flag = baseMapper.update(config, luw) > 0;
        if (flag) {
            // 从数据库查询完整的数据做缓存
            config = baseMapper.selectById(config.getOssConfigId());
            CacheUtils.put(CacheNames.SYS_OSS_CONFIG, config.getConfigKey(), JsonUtils.toJsonString(config));
        }
        return flag;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(Sys2OssConfig entity) {
        if (StringUtils.isNotEmpty(entity.getConfigKey())
            && !checkConfigKeyUnique(entity)) {
            throw new ServiceException("操作配置'" + entity.getConfigKey() + "'失败, 配置key已存在!");
        }
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            if (CollUtil.containsAny(ids, OssConstant.SYSTEM_DATA_IDS)) {
                throw new ServiceException("系统内置, 不可删除!");
            }
        }
        List<Sys2OssConfig> list = CollUtil.newArrayList();
        for (Long configId : ids) {
            Sys2OssConfig config = baseMapper.selectById(configId);
            list.add(config);
        }
        boolean flag = baseMapper.deleteByIds(ids) > 0;
        if (flag) {
            list.forEach(sys2OssConfig ->
                CacheUtils.evict(CacheNames.SYS_OSS_CONFIG, sys2OssConfig.getConfigKey()));
        }
        return flag;
    }

    /**
     * 判断configKey是否唯一
     */
    private boolean checkConfigKeyUnique(Sys2OssConfig sys2OssConfig) {
        long ossConfigId = ObjectUtil.isNull(sys2OssConfig.getOssConfigId()) ? -1L : sys2OssConfig.getOssConfigId();
        Sys2OssConfig info = baseMapper.selectOne(new LambdaQueryWrapper<Sys2OssConfig>()
            .select(Sys2OssConfig::getOssConfigId, Sys2OssConfig::getConfigKey)
            .eq(Sys2OssConfig::getConfigKey, sys2OssConfig.getConfigKey()));
        if (ObjectUtil.isNotNull(info) && info.getOssConfigId() != ossConfigId) {
            return false;
        }
        return true;
    }

    /**
     * 启用禁用状态
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateOssConfigStatus(Sys2OssConfigBo bo) {
        Sys2OssConfig sys2OssConfig = MapstructUtils.convert(bo, Sys2OssConfig.class);
        int row = baseMapper.update(null, new LambdaUpdateWrapper<Sys2OssConfig>()
            .set(Sys2OssConfig::getStatus, "1"));
        row += baseMapper.updateById(sys2OssConfig);
        if (row > 0) {
            RedisUtils.setCacheObject(OssConstant.DEFAULT_CONFIG_KEY, sys2OssConfig.getConfigKey());
        }
        return row;
    }

}
