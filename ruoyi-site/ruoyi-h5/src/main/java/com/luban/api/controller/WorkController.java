package com.luban.api.controller;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.dromara.md.form.api.constant.BaseConstant;
import com.dromara.md.form.utils.TenantHelper;
import com.luban.api.constant.ProjectStatus;
import com.luban.api.dto.H5ProjectContentDTO;
import com.luban.api.dto.query.H5ProjectQueryDTO;
import com.luban.api.entity.H5Project;
import com.luban.api.service.H5ProjectService;
import com.luban.api.service.WorkService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.satoken.utils.LoginHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;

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

    @Autowired
    private H5ProjectService h5ProjectService;

    @Autowired
    private WorkService workService;

    @Operation(summary = "分页查询works")
    @GetMapping("/page")
    public IPage<H5Project> listWorks(@Valid H5ProjectQueryDTO dto) {
        if (dto.getIsTemplate()) {
            return TenantHelper.dynamic(BaseConstant.TplTenantId, () -> h5ProjectService.pageH5Projects(dto));
        } else {
            return h5ProjectService.pageH5Projects(dto);
        }
    }

    /**
     * 创建H5项目
     *
     * @param request 包含H5项目信息和内容的请求
     * @return 项目ID
     */
    @Operation(summary = "创建作品：草稿状态")
    @PostMapping("create")
    public Long create(@RequestBody H5ProjectController.CreateH5ProjectRequest request) {
        H5Project h5Project = new H5Project();
        h5Project.setType(request.getType());
        h5Project.setTitle(request.getTitle());
        h5Project.setDescription(request.getDescription());
        h5Project.setPreviewWidth(request.getPreviewWidth());
        h5Project.setPreviewHeight(request.getPreviewHeight());
        h5Project.setContent("{}");
        h5Project.setStatus(ProjectStatus.Draft.getValue());
        h5Project.setCreatedBy(LoginHelper.getUserId());

        H5ProjectContentDTO contentDTO = new H5ProjectContentDTO();
        contentDTO.setVersion("1");
        boolean success = h5ProjectService.saveH5ProjectWithContent(h5Project, contentDTO, Collections.singletonList(5L));
        if (success) {
            return h5Project.getId();
        } else {
            throw new RuntimeException("创建项目失败");
        }
    }

}

