package com.luban.api.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.luban.api.entity.Font;
import com.luban.api.dto.FontDTO;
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
    public Boolean create(@RequestBody List<FontDTO> fontDTOS) {
        return fontService.batchSaveFonts(fontDTOS);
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
    public List<String> list(@RequestBody List<String> names) {
        List<String> fontContents = fontService.listFontsByNames(names);
        if (fontContents == null) {
            return new ArrayList<>();
        }
        return fontContents;
    }

    @Operation(summary = "根据ID获取字体详情")
    @GetMapping("/{id}")
    public String getFontById(@PathVariable Long id) {
        return fontService.getFontDetail(id);
    }
}
