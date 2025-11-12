package com.luban.api.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;


@RestController
@RequestMapping("font")
@Tag(name = "字体")
@Slf4j
public class FontController {


    @Operation(summary = "批量上传字体")
    @PostMapping("create")
    public List<Object> create(@Validated List<Object> list) {
        return new ArrayList<>();
    }


    @Operation(summary = "分页查询字体")
    @GetMapping("page")
    public List<Object> page(String type//中文、英文
        , @Validated String name) {
        return new ArrayList<>();
    }

    @Operation(summary = "查询字体")
    @GetMapping("list")
    public List<Object> list(@Validated List<String> nameLike) {
        return new ArrayList<>();
    }

}
