package org.dromara.md.h5.service.impl;

import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.dromara.md.h5.mapper.mapper.H5ProjectDao;
import org.dromara.md.h5.mapper.mapper.H5ProjectGroupDao;
import org.dromara.md.h5.mapper.entity.H5Project;
import org.dromara.md.h5.mapper.entity.H5ProjectGroup;
import org.dromara.md.h5.api.dto.H5ProjectContentDTO;
import org.dromara.md.h5.api.dto.query.H5ProjectQueryDTO;
import org.dromara.md.h5.service.H5ProjectService;
import org.dromara.md.h5.util.JSON;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * H5项目 服务实现类
 * </p>
 *
 * @author your-name
 */
@Service
public class H5ProjectServiceImpl extends ServiceImpl<H5ProjectDao, H5Project> implements H5ProjectService {

    @Autowired
    private H5ProjectGroupDao h5ProjectGroupDao;

    @Autowired
    private JSON json;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean saveH5ProjectWithContent(H5Project h5Project, H5ProjectContentDTO content, List<Long> groupIds) {
        // 设置创建和更新时间戳
        h5Project.setContent(JSONUtil.toJsonStr(content));

        // 保存H5Project基本信息到MySQL
        boolean saved = this.save(h5Project);

        // 保存项目与分组的关联关系
        if (saved && groupIds != null && !groupIds.isEmpty()) {
            saveProjectGroups(h5Project.getId(), groupIds);
        }

        return saved;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean saveBatchH5ProjectsWithContent(List<H5Project> projects) {
        return this.saveBatch(projects);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateH5ProjectWithContent(H5Project h5Project, H5ProjectContentDTO content, List<Long> groupIds) {
        // 设置更新时间戳
        h5Project.setContent(JSONUtil.toJsonStr(content));

        // 更新H5Project基本信息到MySQL
        boolean updated = this.updateById(h5Project);

        // 更新项目与分组的关联关系
        if (updated && groupIds != null) {
            h5ProjectGroupDao.delete(new LambdaQueryWrapper<H5ProjectGroup>()
                .eq(H5ProjectGroup::getProjectId, h5Project.getId()));

            if (!groupIds.isEmpty()) {
                saveProjectGroups(h5Project.getId(), groupIds);
            }
        }

        return updated;
    }

    @Override
    public H5Project getH5ProjectWithContent(Long id) {
        return this.getById(id);
    }

    @Override
    public boolean updateContent(Long projectId, H5ProjectContentDTO content) {
        if (projectId == null || content == null) {
            return false;
        }
        return this.update(new LambdaUpdateWrapper<H5Project>()
                .eq(H5Project::getId, projectId)
                .set(H5Project::getContent, json.toJSON(content)));
    }

    @Override
    public boolean updateStatus(Long projectId, Integer status) {
        if (projectId == null || status == null) {
            return false;
        }
        return this.update(new LambdaUpdateWrapper<H5Project>()
                .eq(H5Project::getId, projectId)
                .set(H5Project::getStatus, status));
    }

    @Override
    public String getProjectContent(Long projectId) {
        if (projectId != null) {
            H5Project project = this.getById(projectId);
            return project != null ? project.getContent() : null;
        }
        return null;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean removeH5ProjectWithContent(Long id) {
        H5Project h5Project = this.getById(id);
        if (h5Project != null) {
            h5ProjectGroupDao.delete(new LambdaQueryWrapper<H5ProjectGroup>()
                .eq(H5ProjectGroup::getProjectId, id));

            return this.removeById(id);
        }
        return false;
    }

    /**
     * 保存项目与分组的关联关系
     *
     * @param projectId   项目ID
     * @param groupIds    分组ID列表
     */
    private void saveProjectGroups(Long projectId, List<Long> groupIds) {
        for (Long groupId : groupIds) {
            H5ProjectGroup projectGroup = new H5ProjectGroup();
            projectGroup.setProjectId(projectId);
            projectGroup.setGroupId(groupId);
            h5ProjectGroupDao.insert(projectGroup);
        }
    }

    @Override
    public List<Long> getProjectGroupIds(Long projectId) {
        return h5ProjectGroupDao.selectList(new LambdaQueryWrapper<H5ProjectGroup>()
                .eq(H5ProjectGroup::getProjectId, projectId))
            .stream()
            .map(H5ProjectGroup::getGroupId)
            .collect(Collectors.toList());
    }

    @Override
    public IPage<H5Project> pageH5Projects(H5ProjectQueryDTO queryDTO) {
        // 创建分页对象
        IPage<H5Project> page = new Page<>(queryDTO.getPage(), queryDTO.getSize());

        // 执行分页查询
        return baseMapper.selectH5ProjectPage(page, queryDTO);
    }
}
