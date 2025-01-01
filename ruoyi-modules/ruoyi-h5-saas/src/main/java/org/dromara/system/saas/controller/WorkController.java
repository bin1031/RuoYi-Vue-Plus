package org.dromara.system.saas.controller;


import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.luban.api.convert.WorkConvert;
import com.luban.api.dto.WorkCreateDTO;
import com.luban.api.dto.WorkQueryDTO;
import com.luban.api.dto.WorkUpdateDTO;
import com.luban.api.entity.Work;
import com.luban.api.service.WorkService;
import com.luban.api.vo.WorkVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 前端控制器
 * </p>
 * <p>
 * 由于业务都非常简单，并没有把业务代码下沉到 service 层
 *
 * @author WeiHongBin
 */
@RestController
@RequestMapping("/works")
@Tag(name = "作品管理", description = "作品管理")
@Slf4j
public class WorkController {


    private final WorkService workService;

    public WorkController(WorkService workService) {
        this.workService = workService;
    }


    @Operation(summary = "根据workId查询")
    @GetMapping("/has-forms")
    public List<WorkVO> hasForms() {
        return WorkConvert.toVO(workService.list());
    }

    @Operation(summary = "根据workId查询")
    @GetMapping("/{id}")
    public WorkVO findWorkById(@PathVariable Long id) {
        return WorkConvert.toVO(workService.getById(id));
    }

    @Operation(summary = "查询所有work")
    @GetMapping
    public List<WorkVO> listAllWorks(@Valid WorkQueryDTO dto) {
        WorkVO vo = new WorkVO();
        vo.setTemplate(Boolean.parseBoolean(dto.getIs_template()));
        BeanUtils.copyProperties(dto, vo);
        return workService.list(new QueryWrapper<>(WorkConvert.toEntity(vo))).stream().map(WorkConvert::toVO).collect(Collectors.toList());
    }


    @Operation(summary = "分页查询works")
    @GetMapping("/pageable")
    public IPage<WorkVO> listWorks(@Valid WorkQueryDTO dto) {
        WorkVO vo = new WorkVO();
        vo.setTemplate(Boolean.parseBoolean(dto.getIs_template()));
        BeanUtils.copyProperties(dto, vo);
        IPage<Work> page = workService.page(new Page<>(dto.getCurrent(), dto.getSize()), new LambdaQueryWrapper<>(WorkConvert.toEntity(vo)).orderByDesc(Work::getCreateTime));
        List<WorkVO> voList = page.getRecords().stream().map(WorkConvert::toVO).collect(Collectors.toList());
        return new Page<WorkVO>(page.getCurrent(), page.getSize(), page.getTotal()).setPages(page.getPages()).setRecords(voList);
    }

    @Operation(summary = "创建work")
    @PostMapping
    public WorkVO createWork(@RequestBody @Valid WorkCreateDTO dto) {
        WorkVO vo = new WorkVO();
        BeanUtils.copyProperties(dto, vo);
        Work work = WorkConvert.toEntity(vo);
        workService.save(work);
        return WorkConvert.toVO(work);
    }

    @Operation(summary = "更新work")
    @PutMapping("/{id}")
    public WorkVO updateWork(@PathVariable Long id, @RequestBody @Valid WorkUpdateDTO dto) {
        Work work = workService.getById(id);
        if (!StringUtils.isEmpty(dto.getTitle())) {
            work.setTitle(dto.getTitle());
        }
        if (!StringUtils.isEmpty(dto.getDescription())) {
            work.setDescription(dto.getDescription());
        }
        if (!StringUtils.isEmpty(dto.getCoverImageUrl())) {
            work.setCoverImageUrl(dto.getCoverImageUrl());
        }
        if (!CollectionUtils.isEmpty(dto.getPages())) {
            work.setPages(JSONUtil.toJsonStr(dto.getPages()));
        }
        work.setIsTemplate(dto.isTemplate());
        work.setIsPublish(dto.isPublish());
        work.setWidth(dto.getWidth());
        work.setHeight(dto.getWidth());
        work.setPageMode(dto.getWidth());

        work.setUpdateTime(LocalDateTime.now());
        workService.saveOrUpdate(work);
        return WorkConvert.toVO(work);
    }


    @Operation(summary = "删除work")
    @DeleteMapping("/{id}")
    public void deleteWorkById(@PathVariable Long id) {
        workService.removeById(id);
    }

    @Operation(summary = "设为模板")
    @PostMapping("/set-as-template/{id}")
    public WorkVO markWorkAsTemplate(@PathVariable Long id) {
        Work work = workService.getById(id);
        work.setIsTemplate(true);
        work.setUpdateTime(LocalDateTime.now());
        workService.updateById(work);
        return WorkConvert.toVO(work);
    }

    @Operation(summary = "统计作品总数")
    @GetMapping("/count")
    public long countWork() {
        return workService.count();
    }

    @Operation(summary = "使用模板")
    @PostMapping("/use-template/{id}")
    public WorkVO useTemplate(@PathVariable Long id) {
        Work work = workService.getById(id);
        work.setId(null);
        work.setIsTemplate(false);
        work.setIsPublish(false);
        workService.save(work);
        return WorkConvert.toVO(work);
    }

    @Operation(summary = "使用模板")
    @GetMapping("/preview/{id}")
    public ModelAndView useTemplate(@PathVariable Long id, @RequestParam(value = "view_mode", required = false) String viewMode) {
        Work work = workService.getById(id);

        // 非预览模式, 查看不到内容
        boolean canRender = "preview".equals(viewMode) || work.getIsPublish();

        if (!canRender) {
            work.setPages("[]");
        }
        ModelAndView mv = new ModelAndView("engine");
        //TODO 后端处理前端，这种方式不是很好，最后改成纯前端处理
        mv.addObject("workString", JSONUtil.toJsonStr(WorkConvert.toVO(work)));
        mv.addObject("work", work);
        return mv;
    }
}

