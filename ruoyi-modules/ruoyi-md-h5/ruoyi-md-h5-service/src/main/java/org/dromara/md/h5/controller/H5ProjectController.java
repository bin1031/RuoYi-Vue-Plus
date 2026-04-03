package org.dromara.md.h5.controller;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.dromara.md.form.api.constant.BaseConstant;
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.md.h5.api.constant.ProjectStatus;
import org.dromara.md.h5.api.dto.H5ProjectContentDTO;
import org.dromara.md.h5.api.dto.query.H5ProjectQueryDTO;
import org.dromara.md.h5.mapper.entity.H5Project;
import org.dromara.md.h5.service.H5ProjectService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.exception.ServiceException;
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

//    /**
//     * 查询所有H5项目
//     *
//     * @return H5项目列表
//     */
//    @Operation(summary = "查询所有H5项目")
//    @GetMapping
//    public List<H5Project> listAllH5Projects() {
//        return h5ProjectService.list();
//    }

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
        return TenantHelper.ignore(() -> h5ProjectService.getById(id));
    }

    /**
     * 创建或更新H5项目
     *
     * @param id      H5项目ID，为空时创建，不为空时更新
     * @param request 包含H5项目信息和内容的请求
     * @return 项目ID
     */
    @Operation(summary = "创建或更新H5项目")
    @PostMapping("/saveOrUpdate")
    public Long saveOrUpdate(@RequestParam(required = false) Long id, @RequestBody @Valid CreateH5ProjectRequest request) {
        H5Project h5Project;
        boolean isUpdate = id != null;

        if (isUpdate) {
            h5Project = h5ProjectService.getById(id);
            if (h5Project == null) {
                throw new ServiceException("项目不存在");
            }
            if (h5Project.getStatus() != ProjectStatus.Draft.getValue()) {
                throw new ServiceException("只能更新草稿状态的项目");
            }
            BeanUtil.copyProperties(request, h5Project);
        } else {
            h5Project = BeanUtil.copyProperties(request, H5Project.class);
            h5Project.setStatus(ProjectStatus.Draft.getValue());
            h5Project.setCreatedBy(LoginHelper.getUserId());
        }

        boolean success;
        if (isUpdate) {
            success = h5ProjectService.updateH5ProjectWithContent(h5Project, request.getContent(), request.getGroupIds());
        } else {
            success = h5ProjectService.saveH5ProjectWithContent(h5Project, request.getContent(), request.getGroupIds());
        }

        if (!success) {
            throw new ServiceException(isUpdate ? "更新项目失败" : "创建项目失败");
        }
        return h5Project.getId();
    }

    /**
     * 更新H5项目状态
     *
     * @param id     H5项目ID
     * @param status 状态值
     * @return 是否更新成功
     */
    @Operation(summary = "更新H5项目状态")
    @PostMapping("/updateStatus")
    public Boolean updateStatus(@RequestParam Long id, @RequestParam Integer status) {
        H5Project h5Project = h5ProjectService.getById(id);
        if (h5Project == null) {
            throw new ServiceException("项目不存在");
        }

        Long currentUserId = LoginHelper.getUserId();
        if (!currentUserId.equals(h5Project.getCreatedBy())) {
            throw new ServiceException("无权限操作此项目");
        }

        h5Project.setStatus(status);
        return h5ProjectService.updateStatus(id, status);
    }

    /**
     * 更新H5项目状态
     *
     * @param id H5项目ID
     * @return 是否更新成功
     */
    @Operation(summary = "更新H5项目状态")
    @PostMapping("/updateContent")
    public Boolean updateContent(@RequestParam Long id, @RequestBody H5ProjectContentDTO contentDTO) {
        H5Project h5Project = h5ProjectService.getById(id);
        if (h5Project == null) {
            throw new ServiceException("项目不存在");
        }
        Long currentUserId = LoginHelper.getUserId();
        if (!currentUserId.equals(h5Project.getCreatedBy())) {
            throw new ServiceException("无权限操作此项目");
        }
        return h5ProjectService.updateContent(id, contentDTO);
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
        @NotNull(message = "项目类型不能为空")
        private String type;
        @NotNull(message = "项目标题不能为空")
        private String title;
        @NotNull(message = "项目内容不能为空")
        private H5ProjectContentDTO content;
        private Long contentUpdatedAt;
        private String description;
        @NotNull(message = "预览URL不能为空")
        private String previewUrl;
        @NotNull(message = "预览水印不能为空")
        private String previewUrlWatermark;
        @NotNull(message = "预览宽度不能为空")
        private Integer previewWidth;
        @NotNull(message = "预览高度不能为空")
        private Integer previewHeight;
        private List<Long> groupIds;
    }
}
