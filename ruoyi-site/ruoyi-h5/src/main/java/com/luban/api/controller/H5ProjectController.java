package com.luban.api.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.dromara.md.form.api.constant.BaseConstant;
import com.dromara.md.form.utils.TenantHelper;
import com.luban.api.dto.H5ProjectContentDTO;
import com.luban.api.dto.query.H5ProjectQueryDTO;
import com.luban.api.entity.H5Project;
import com.luban.api.service.H5FormService;
import com.luban.api.service.H5ProjectService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.satoken.utils.LoginHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * H5项目 前端控制器
 * </p>
 *
 * @author your-name
 */
@RestController
@RequestMapping("/h5-projects")
@Tag(name = "H5项目管理", description = "H5项目管理")
@Slf4j
public class H5ProjectController {

    @Autowired
    private H5ProjectService h5ProjectService;
    @Autowired
    private H5FormService h5FormService;

    /**
     * 查询所有H5项目
     *
     * @return H5项目列表
     */
    @Operation(summary = "查询所有H5项目")
    @GetMapping
    public List<H5Project> listAllH5Projects() {
        return h5ProjectService.list();
    }

    /**
     * 分页查询H5项目
     *
     * @param queryDTO 查询参数
     * @return H5项目分页数据
     */
    @Operation(summary = "分页查询H5项目")
    @GetMapping("/page")
    public IPage<H5Project> listH5ProjectsByPage(H5ProjectQueryDTO queryDTO) {
        if (queryDTO.getIsTemplate()) {
            return TenantHelper.dynamic(BaseConstant.TplTenantId, () -> h5ProjectService.pageH5Projects(queryDTO));
        }
        return h5ProjectService.pageH5Projects(queryDTO);
    }

    /**
     * 根据ID查询H5项目
     *
     * @param id H5项目ID
     * @return H5项目信息
     */
    @Operation(summary = "根据ID查询H5项目")
    @GetMapping("/{id}")
    public H5Project getH5ProjectById(@PathVariable Long id) {
        return h5ProjectService.getH5ProjectWithContent(id);
    }

    /**
     * 创建H5项目
     *
     * @param request 包含H5项目信息和内容的请求
     * @return 项目ID
     */
    @Operation(summary = "创建H5项目")
    @PostMapping
    public Long createH5Project(@RequestBody CreateH5ProjectRequest request) {
        H5Project h5Project = new H5Project();
        h5Project.setType(request.getType());
        h5Project.setTitle(request.getTitle());
        h5Project.setContentUpdatedAt(request.getContentUpdatedAt());
        h5Project.setDescription(request.getDescription());
        h5Project.setPreviewUrl(request.getPreviewUrl());
        h5Project.setPreviewUrlWatermark(request.getPreviewUrlWatermark());
        h5Project.setPreviewWidth(request.getPreviewWidth());
        h5Project.setPreviewHeight(request.getPreviewHeight());
        h5Project.setStatus(request.getStatus());
        h5Project.setCreatedBy(LoginHelper.getUserId());
        boolean success = h5ProjectService.saveH5ProjectWithContent(h5Project, request.getContent(), request.getGroupIds());
        if (success) {
            return h5Project.getId();
        } else {
            throw new RuntimeException("创建项目失败");
        }
    }

    /**
     * 更新H5项目
     *
     * @param id      H5项目ID
     * @param request 包含H5项目信息和内容的请求
     * @return 是否更新成功
     */
    @Operation(summary = "更新 H5 项目")
    @PostMapping("/update/{id}")
    public Boolean updateH5Project(@PathVariable Long id, @RequestBody CreateH5ProjectRequest request) {
        H5Project h5Project = h5ProjectService.getById(id);
        if (h5Project == null) {
            throw new RuntimeException("项目不存在");
        }

        h5Project.setType(request.getType());
        h5Project.setTitle(request.getTitle());
        h5Project.setContentUpdatedAt(request.getContentUpdatedAt());
        h5Project.setDescription(request.getDescription());
        h5Project.setPreviewUrl(request.getPreviewUrl());
        h5Project.setPreviewUrlWatermark(request.getPreviewUrlWatermark());
        h5Project.setPreviewWidth(request.getPreviewWidth());
        h5Project.setPreviewHeight(request.getPreviewHeight());
        h5Project.setStatus(request.getStatus());

        return h5ProjectService.updateH5ProjectWithContent(h5Project, request.getContent(), request.getGroupIds());
    }


    /**
     * 更新H5项目
     *
     * @param id      H5项目ID
     * @param request 包含H5项目信息和内容的请求
     * @return 是否更新成功
     */
    @Operation(summary = "更新状态")
    @PostMapping("updateStatus")
    public Boolean updateStatus(@RequestParam Long id, @RequestBody CreateH5ProjectRequest request) {
        H5Project h5Project = h5ProjectService.getById(id);
        if (h5Project == null) {
            throw new RuntimeException("项目不存在");
        }

        h5Project.setType(request.getType());
        h5Project.setTitle(request.getTitle());
        h5Project.setContentUpdatedAt(request.getContentUpdatedAt());
        h5Project.setDescription(request.getDescription());
        h5Project.setPreviewUrl(request.getPreviewUrl());
        h5Project.setPreviewUrlWatermark(request.getPreviewUrlWatermark());
        h5Project.setPreviewWidth(request.getPreviewWidth());
        h5Project.setPreviewHeight(request.getPreviewHeight());
        h5Project.setStatus(request.getStatus());//TODO 改成发布状态

        //获取表单并保存
        h5FormService.saveForm(request.getContent());

        return h5ProjectService.updateH5ProjectWithContent(h5Project, request.getContent(), request.getGroupIds());
    }

    /**
     * 删除H5项目
     *
     * @param id H5项目ID
     * @return 是否删除成功
     */
    @Operation(summary = "删除 H5 项目")
    @PostMapping("/delete/{id}")
    public Boolean deleteH5Project(@PathVariable Long id) {
        return h5ProjectService.removeH5ProjectWithContent(id);
    }

    /**
     * 创建H5项目请求类
     */
    @Getter
    @Setter
    public static class CreateH5ProjectRequest {
        private String type;
        private String title;
        private H5ProjectContentDTO content;
        private Long contentUpdatedAt;
        private String description;
        private String previewUrl;
        private String previewUrlWatermark;
        private Integer previewWidth;
        private Integer previewHeight;
        private Integer status;
        private List<Long> groupIds;
    }
}
