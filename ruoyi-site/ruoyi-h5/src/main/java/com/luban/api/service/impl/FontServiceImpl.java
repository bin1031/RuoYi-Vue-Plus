package com.luban.api.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.luban.api.dao.FontDao;
import com.luban.api.entity.Font;
// Removed MongoDB imports
import com.luban.api.dto.FontDTO;
import com.luban.api.service.FontService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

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

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean batchSaveFonts(List<FontDTO> fontDTOS) {
        if (CollectionUtils.isEmpty(fontDTOS)) {
            return false;
        }
        List<Font> fonts = fontDTOS.stream().map(dto -> {
            Font font = new Font();
            BeanUtil.copyProperties(dto, font);

            if (dto.getPreview() != null) {
                font.setPreview(JSONUtil.toJsonStr(dto.getPreview()));
            }
            if (dto.getContent() != null ) {
                font.setContent(JSONUtil.toJsonStr(dto.getContent()));
            }
            return font;
        }).collect(Collectors.toList());
        return this.saveOrUpdateBatch(fonts);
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
    public List<String> listFontsByNames(List<String> fontNameList) {
        if (CollectionUtils.isEmpty(fontNameList)) {
            return null;
        }

        // 从MySQL查询字体内容
        List<Font> fonts = this.list(new LambdaQueryWrapper<Font>()
                .in(Font::getName, fontNameList)
                .isNotNull(Font::getContent));

        if (CollectionUtils.isEmpty(fonts)) {
            return null;
        }

        // 提取JSON内容
        return fonts.stream()
                .map(Font::getContent)
                .collect(Collectors.toList());
    }

    @Override
    public String getFontDetail(Long id) {
        Font font = this.getById(id);
        return font != null ? font.getContent() : null;
    }
}
