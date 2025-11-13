package com.luban.api.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;


@RestController
@RequestMapping("font")
@Tag(name = "字体")
@Slf4j
public class FontController {


    @Operation(summary = "批量上传字体")
    @PostMapping("create")
    public List<Object> create(@RequestBody List<Object> list) {
        return new ArrayList<>();
    }


    @Operation(summary = "分页查询字体")
    @GetMapping("page")
    public List<Object> page(@RequestParam String type//中文、英文
        , @RequestParam String name) {
        return new ArrayList<>();
    }

    @Operation(summary = "查询字体")
    @GetMapping("list")
    public List<Object> list(@RequestParam List<String> nameLike) {
        return new ArrayList<>();
    }

}
