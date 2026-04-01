//package com.luban.api.controller;
//
//
//import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
//import org.dromara.md.h5.mapper.entity.Scripts;
//import com.luban.api.convert.ScriptsConvert;
//import com.luban.api.service.ScriptsService;
//import com.luban.api.vo.ScriptsVO;
//import io.swagger.v3.oas.annotations.Operation;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//import java.util.stream.Collectors;
//
///**
// * <p>
// * 作品 前端控制器
// * </p>
// *
// * @author lizhengwei
// * @since 2024-06-21
// */
//@RestController
//@RequestMapping("/scripts")
//public class ScriptsController {
//
//
//    private final ScriptsService scriptsService;
//
//    public ScriptsController(ScriptsService scriptsService) {
//        this.scriptsService = scriptsService;
//    }
//
//
//    @Operation(summary = "根据scriptsId查询")
//    @GetMapping("/{id}")
//    public ScriptsVO findScriptsById(@PathVariable Long id) {
//        return ScriptsConvert.toVO(scriptsService.getById(id));
//    }
//
//    @Operation(summary = "查询所有scripts")
//    @GetMapping
//    public List<ScriptsVO> listAllScriptss(@RequestParam Integer _limit) {
//        QueryWrapper<Scripts> wrapper = new QueryWrapper<>();
//        wrapper.last("limit " + _limit);
//        return scriptsService.list(wrapper).stream().map(ScriptsConvert::toVO).collect(Collectors.toList());
//    }
//
//}
//
