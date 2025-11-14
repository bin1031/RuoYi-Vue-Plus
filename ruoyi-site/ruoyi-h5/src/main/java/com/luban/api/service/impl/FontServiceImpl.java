package com.luban.api.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.luban.api.dao.FontDao;
import com.luban.api.entity.Font;
import com.luban.api.mongo.dao.FontContentRepository;
import com.luban.api.mongo.entity.FontContent;
import com.luban.api.service.FontService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 字体 服务实现类
 * </p>
 *
 * @author your-name
 */
@Service
public class FontServiceImpl extends ServiceImpl<FontDao, Font> implements FontService {

    @Autowired
    private FontContentRepository fontContentRepository;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean batchSaveFonts(List<FontContent> fontContents) {
        if (CollectionUtils.isEmpty(fontContents)) {
            return false;
        }

        // 获取当前时间戳（秒）
        long currentTime = System.currentTimeMillis() / 1000;
        for (FontContent fontContent : fontContents) {
            // 保存到MongoDB
            fontContent.setCreateTime(currentTime);
            fontContent.setUpdateTime(currentTime);
            fontContentRepository.save(fontContent);

            // 保存基本信息到MySQL
            Font font = new Font();
            font.setId(fontContent.getId());
            font.setSource(fontContent.getSourceId());
            font.setName(fontContent.getName());
            font.setFontFamily(fontContent.getContent().getFamily());
            font.setLang(fontContent.getContent().getLang());
            font.setAlias(fontContent.getContent().getAlias());
            font.setAuthorizationId(fontContent.getAuthorizationId());
            font.setUserOverRole(fontContent.getUserOverRole());
            font.setSaleType(fontContent.getSaleType());
            font.setCreateTime(currentTime);
            font.setUpdateTime(currentTime);

            // 使用insertOrUpdate避免重复插入
            this.saveOrUpdate(font);
        }

        return true;
    }

    @Override
    public IPage<Font> pageFonts(String type, String name, Integer pageNum, Integer pageSize) {
        LambdaQueryWrapper<Font> queryWrapper = new LambdaQueryWrapper<>();
        
        // 根据语言类型查询
        if (StringUtils.hasText(type)) {
            queryWrapper.eq(Font::getLang, type);
        }
        
        // 根据名称模糊查询
        if (StringUtils.hasText(name)) {
            queryWrapper.like(Font::getName, name);
        }
        
        queryWrapper.orderByDesc(Font::getCreateTime);
        
        IPage<Font> page = new Page<>(pageNum, pageSize);
        return this.page(page, queryWrapper);
    }

    @Override
    public List<FontContent> listFontsByFamilyNames(List<String> fontFamilyList) {
        if (CollectionUtils.isEmpty(fontFamilyList)) {
            return null;
        }

        // 先从MySQL查询ID列表
        List<Font> fonts = this.list(new LambdaQueryWrapper<Font>()
                .in(Font::getFontFamily, fontFamilyList));
        
        if (CollectionUtils.isEmpty(fonts)) {
            return null;
        }
        
        // 根据ID列表从MongoDB查询详细信息
        List<FontContent> fontContents = new ArrayList<>();
        for (Font font : fonts) {
            FontContent fontContent = fontContentRepository.findById(font.getId()).orElse(null);
            if (fontContent != null) {
                fontContents.add(fontContent);
            }
        }
        
        return fontContents;
    }

    @Override
    public FontContent getFontDetail(Long id) {
        return fontContentRepository.findById(id).orElse(null);
    }
}