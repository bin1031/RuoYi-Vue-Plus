package com.luban.api.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.luban.api.dao.H5ProjectDao;
import com.luban.api.dao.H5ProjectGroupDao;
import com.luban.api.dao.mongo.H5ProjectContentRepository;
import com.luban.api.entity.H5Project;
import com.luban.api.entity.H5ProjectGroup;
import com.luban.api.entity.mongo.H5ProjectContent;
import com.luban.api.service.H5ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.UUID;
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
    private H5ProjectContentRepository h5ProjectContentRepository;
    
    @Autowired
    private H5ProjectGroupDao h5ProjectGroupDao;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean saveH5ProjectWithContent(H5Project h5Project, String content, List<Long> groupIds) {
        // 设置创建和更新时间戳
        long currentTime = System.currentTimeMillis() / 1000;
        h5Project.setCreateTime(currentTime);
        h5Project.setUpdateTime(currentTime);
        
        // 先保存H5Project基本信息到MySQL
        boolean saved = this.save(h5Project);

        if (saved && StringUtils.hasText(content)) {
            // 生成contentId
            String contentId = UUID.randomUUID().toString();
            h5Project.setContentId(contentId);
            h5Project.setUpdateTime(System.currentTimeMillis() / 1000);
            this.updateById(h5Project);

            // 创建H5ProjectContent并保存到MongoDB
            H5ProjectContent h5ProjectContent = new H5ProjectContent();
            h5ProjectContent.setId(contentId);
            h5ProjectContent.setContent(content);
            h5ProjectContent.setCreateTime(currentTime);
            h5ProjectContent.setUpdateTime(currentTime);

            h5ProjectContentRepository.save(h5ProjectContent);
        }
        
        // 保存项目与分组的关联关系
        if (saved && groupIds != null && !groupIds.isEmpty()) {
            saveProjectGroups(h5Project.getId(), groupIds, currentTime);
        }

        return saved;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateH5ProjectWithContent(H5Project h5Project, String content, List<Long> groupIds) {
        // 设置更新时间戳
        long currentTime = System.currentTimeMillis() / 1000;
        h5Project.setUpdateTime(currentTime);
        
        // 更新H5Project基本信息到MySQL
        boolean updated = this.updateById(h5Project);

        if (updated && StringUtils.hasText(content)) {
            // 更新或创建H5ProjectContent到MongoDB
            String contentId = h5Project.getContentId();
            if (contentId == null) {
                contentId = UUID.randomUUID().toString();
                h5Project.setContentId(contentId);
                h5Project.setUpdateTime(System.currentTimeMillis() / 1000);
                this.updateById(h5Project);
            }

            H5ProjectContent h5ProjectContent = h5ProjectContentRepository.findById(contentId).orElse(new H5ProjectContent());
            h5ProjectContent.setId(contentId);
            h5ProjectContent.setContent(content);
            h5ProjectContent.setUpdateTime(currentTime);

            h5ProjectContentRepository.save(h5ProjectContent);
        }
        
        // 更新项目与分组的关联关系
        if (updated && groupIds != null) {
            h5ProjectGroupDao.delete(new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<H5ProjectGroup>()
                .eq(H5ProjectGroup::getProjectId, h5Project.getId()));
            
            if (!groupIds.isEmpty()) {
                saveProjectGroups(h5Project.getId(), groupIds, currentTime);
            }
        }

        return updated;
    }

    @Override
    public H5Project getH5ProjectWithContent(Long id) {
        // 获取MySQL中的H5Project基本信息
        H5Project h5Project = this.getById(id);

        if (h5Project != null && h5Project.getContentId() != null) {
            // 获取MongoDB中的内容
            H5ProjectContent h5ProjectContent = h5ProjectContentRepository.findById(h5Project.getContentId()).orElse(null);
            // 可以在这里将content设置到h5Project的某个属性中，如果需要的话
        }

        return h5Project;
    }

    @Override
    public String getProjectContent(String contentId) {
        if (contentId != null) {
            H5ProjectContent content = h5ProjectContentRepository.findById(contentId).orElse(null);
            return content != null ? content.getContent() : null;
        }
        return null;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean removeH5ProjectWithContent(Long id) {
        H5Project h5Project = this.getById(id);
        if (h5Project != null) {
            // 先删除MongoDB中的内容
            if (h5Project.getContentId() != null) {
                h5ProjectContentRepository.deleteById(h5Project.getContentId());
            }
            
            // 删除项目与分组的关联关系
            h5ProjectGroupDao.delete(new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<H5ProjectGroup>()
                .eq(H5ProjectGroup::getProjectId, id));

            // 再删除MySQL中的记录
            return this.removeById(id);
        }
        return false;
    }
    
    /**
     * 保存项目与分组的关联关系
     * @param projectId 项目ID
     * @param groupIds 分组ID列表
     * @param currentTime 当前时间戳
     */
    private void saveProjectGroups(Long projectId, List<Long> groupIds, long currentTime) {
        for (Long groupId : groupIds) {
            H5ProjectGroup projectGroup = new H5ProjectGroup();
            projectGroup.setProjectId(projectId);
            projectGroup.setGroupId(groupId);
            projectGroup.setCreateTime(currentTime);
            h5ProjectGroupDao.insert(projectGroup);
        }
    }
    
    @Override
    public List<Long> getProjectGroupIds(Long projectId) {
        return h5ProjectGroupDao.selectList(new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<H5ProjectGroup>()
            .eq(H5ProjectGroup::getProjectId, projectId))
            .stream()
            .map(H5ProjectGroup::getGroupId)
            .collect(Collectors.toList());
    }
}