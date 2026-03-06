package com.luban.api.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.luban.api.dao.H5TagDao;
import com.luban.api.entity.H5Tag;
import com.luban.api.service.H5TagService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

/**
 * H5 组件标签服务实现类
 *
 * @author system
 * @since 2026-03-06
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class H5TagServiceImpl extends ServiceImpl<H5TagDao, H5Tag> implements H5TagService {

    private final H5TagDao h5TagDao;

    @Override
    public List<H5Tag> getAllTags() {
        LambdaQueryWrapper<H5Tag> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByAsc(H5Tag::getSort, H5Tag::getId);
        
        return baseMapper.selectList(wrapper);
    }

    @Override
    public List<H5Tag> getHotTags(Integer limit) {
        LambdaQueryWrapper<H5Tag> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(H5Tag::getIsHot, 1)
                .orderByDesc(H5Tag::getUseCount)
                .last("LIMIT " + limit);
        
        return baseMapper.selectList(wrapper);
    }

    @Override
    public List<H5Tag> getTagsByType(String type) {
        LambdaQueryWrapper<H5Tag> wrapper = new LambdaQueryWrapper<>();
        wrapper.and(StrUtil.isNotBlank(type), w -> w.eq(H5Tag::getType, type).isNull(H5Tag::getType));
        wrapper.orderByAsc(H5Tag::getSort, H5Tag::getId);
        
        return baseMapper.selectList(wrapper);
    }

    @Override
    public Long create(H5Tag tag) {
        long now = Instant.now().getEpochSecond();
        
        tag.setCreateTime(now);
        tag.setUpdateTime(now);
        tag.setUseCount(0L);
        
        baseMapper.insert(tag);
        
        return tag.getId();
    }

    @Override
    public void update(H5Tag tag) {
        tag.setUpdateTime(Instant.now().getEpochSecond());
        baseMapper.updateById(tag);
    }

    @Override
    public void deleteById(Long id) {
        baseMapper.deleteById(id);
    }

    @Override
    public void incrementUseCount(Long id) {
        H5Tag tag = baseMapper.selectById(id);
        if (tag != null) {
            tag.setUseCount(tag.getUseCount() + 1);
            tag.setUpdateTime(Instant.now().getEpochSecond());
            baseMapper.updateById(tag);
        }
    }
}
