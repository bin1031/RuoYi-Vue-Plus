package com.luban.api.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.luban.api.entity.Font;
import com.luban.api.mongo.entity.FontContent;
import com.luban.api.service.FontService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("font")
@Tag(name = "字体")
@Slf4j
public class FontController {

    @Autowired
    private FontService fontService;

    @Operation(summary = "批量上传字体")
    @PostMapping("create")
    public Boolean create(@RequestBody List<FontContent> fontContents) {
        return fontService.batchSaveFonts(fontContents);
    }

    @Operation(summary = "分页查询字体")
    @GetMapping("page")
    public IPage<Font> page(@RequestParam(required = false) String type,
                            @RequestParam(required = false) String name,
                            @RequestParam(defaultValue = "1") Integer pageNum,
                            @RequestParam(defaultValue = "10") Integer pageSize) {
        return fontService.pageFonts(type, name, pageNum, pageSize);
    }

    @Operation(summary = "根据字体族名称列表查询字体")
    @PostMapping("list")
    public List<FontContent> list(@RequestBody List<String> fontFamilyNames) {
        List<FontContent> fontContents = fontService.listFontsByFamilyNames(fontFamilyNames);
        if (fontContents == null) {
            return new ArrayList<>();
        }
        return fontContents;
    }

    @Operation(summary = "根据ID获取字体详情")
    @GetMapping("/{id}")
    public FontContent getFontById(@PathVariable Long id) {
        return fontService.getFontDetail(id);
    }
}