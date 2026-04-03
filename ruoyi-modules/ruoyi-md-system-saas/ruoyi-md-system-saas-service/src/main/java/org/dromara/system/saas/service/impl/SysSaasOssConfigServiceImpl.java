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
import org.dromara.system.saas.domain.SysSaasOssConfig;
import org.dromara.system.saas.domain.bo.SysSaasOssConfigBo;
import org.dromara.system.saas.domain.vo.SysSaasOssConfigVo;
import org.dromara.system.saas.mapper.SysSaasOssConfigMapper;
import org.dromara.system.saas.service.ISysSaasOssConfigService;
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
public class SysSaasOssConfigServiceImpl implements ISysSaasOssConfigService {

    private final SysSaasOssConfigMapper baseMapper;

    /**
     * 项目启动时，初始化参数到缓存，加载配置类
     */
    @Override
    public void init() {
        List<SysSaasOssConfig> list = baseMapper.selectList();
        // 加载OSS初始化配置
        for (SysSaasOssConfig config : list) {
            String configKey = config.getConfigKey();
            if ("0".equals(config.getStatus())) {
                RedisUtils.setCacheObject(OssConstant.DEFAULT_CONFIG_KEY, configKey);
            }
            CacheUtils.put(CacheNames.SYS_OSS_CONFIG, config.getConfigKey(), JsonUtils.toJsonString(config));
        }
    }

    @Override
    public SysSaasOssConfigVo queryById(Long ossConfigId) {
        return baseMapper.selectVoById(ossConfigId);
    }

    @Override
    public TableDataInfo<SysSaasOssConfigVo> queryPageList(SysSaasOssConfigBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SysSaasOssConfig> lqw = buildQueryWrapper(bo);
        Page<SysSaasOssConfigVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }


    private LambdaQueryWrapper<SysSaasOssConfig> buildQueryWrapper(SysSaasOssConfigBo bo) {
        LambdaQueryWrapper<SysSaasOssConfig> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getConfigKey()), SysSaasOssConfig::getConfigKey, bo.getConfigKey());
        lqw.like(StringUtils.isNotBlank(bo.getBucketName()), SysSaasOssConfig::getBucketName, bo.getBucketName());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), SysSaasOssConfig::getStatus, bo.getStatus());
        lqw.orderByAsc(SysSaasOssConfig::getOssConfigId);
        return lqw;
    }

    @Override
    public Boolean insertByBo(SysSaasOssConfigBo bo) {
        SysSaasOssConfig config = MapstructUtils.convert(bo, SysSaasOssConfig.class);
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
    public Boolean updateByBo(SysSaasOssConfigBo bo) {
        SysSaasOssConfig config = MapstructUtils.convert(bo, SysSaasOssConfig.class);
        validEntityBeforeSave(config);
        LambdaUpdateWrapper<SysSaasOssConfig> luw = new LambdaUpdateWrapper<>();
        luw.set(ObjectUtil.isNull(config.getPrefix()), SysSaasOssConfig::getPrefix, "");
        luw.set(ObjectUtil.isNull(config.getRegion()), SysSaasOssConfig::getRegion, "");
        luw.set(ObjectUtil.isNull(config.getExt1()), SysSaasOssConfig::getExt1, "");
        luw.set(ObjectUtil.isNull(config.getRemark()), SysSaasOssConfig::getRemark, "");
        luw.eq(SysSaasOssConfig::getOssConfigId, config.getOssConfigId());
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
    private void validEntityBeforeSave(SysSaasOssConfig entity) {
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
        List<SysSaasOssConfig> list = CollUtil.newArrayList();
        for (Long configId : ids) {
            SysSaasOssConfig config = baseMapper.selectById(configId);
            list.add(config);
        }
        boolean flag = baseMapper.deleteByIds(ids) > 0;
        if (flag) {
            list.forEach(sysSaasOssConfig ->
                CacheUtils.evict(CacheNames.SYS_OSS_CONFIG, sysSaasOssConfig.getConfigKey()));
        }
        return flag;
    }

    /**
     * 判断configKey是否唯一
     */
    private boolean checkConfigKeyUnique(SysSaasOssConfig sysSaasOssConfig) {
        long ossConfigId = ObjectUtil.isNull(sysSaasOssConfig.getOssConfigId()) ? -1L : sysSaasOssConfig.getOssConfigId();
        SysSaasOssConfig info = baseMapper.selectOne(new LambdaQueryWrapper<SysSaasOssConfig>()
            .select(SysSaasOssConfig::getOssConfigId, SysSaasOssConfig::getConfigKey)
            .eq(SysSaasOssConfig::getConfigKey, sysSaasOssConfig.getConfigKey()));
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
    public int updateOssConfigStatus(SysSaasOssConfigBo bo) {
        SysSaasOssConfig sysSaasOssConfig = MapstructUtils.convert(bo, SysSaasOssConfig.class);
        int row = baseMapper.update(null, new LambdaUpdateWrapper<SysSaasOssConfig>()
            .set(SysSaasOssConfig::getStatus, "1"));
        row += baseMapper.updateById(sysSaasOssConfig);
        if (row > 0) {
            RedisUtils.setCacheObject(OssConstant.DEFAULT_CONFIG_KEY, sysSaasOssConfig.getConfigKey());
        }
        return row;
    }

}
