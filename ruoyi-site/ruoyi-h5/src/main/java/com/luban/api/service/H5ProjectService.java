package com.luban.api.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.luban.api.dto.H5ProjectContentDTO;
import com.luban.api.entity.H5Project;
import com.luban.api.vo.H5ProjectContentVO;

import java.util.List;

/**
 * <p>
 * H5项目 服务类
 * </p>
 *
 * @author your-name
 */
public interface H5ProjectService extends IService<H5Project> {

    /**
     * 保存H5项目及其内容
     *
     * @param h5Project H5项目信息
     * @param content   项目内容
     * @param groupIds  分组ID列表
     * @return 是否保存成功
     */
    boolean saveH5ProjectWithContent(H5Project h5Project, H5ProjectContentVO content, List<Long> groupIds);

    /**
     * 更新H5项目及其内容
     *
     * @param h5Project H5项目信息
     * @param content   项目内容
     * @param groupIds  分组ID列表
     * @return 是否更新成功
     */
    boolean updateH5ProjectWithContent(H5Project h5Project, H5ProjectContentVO content, List<Long> groupIds);

    /**
     * 根据ID获取H5项目及其内容
     *
     * @param id H5项目ID
     * @return H5项目信息及内容
     */
    H5Project getH5ProjectWithContent(Long id);

    /**
     * 删除H5项目及其内容
     *
     * @param id H5项目ID
     * @return 是否删除成功
     */
    boolean removeH5ProjectWithContent(Long id);

    /**
     * 获取项目关联的分组ID列表
     *
     * @param projectId 项目ID
     * @return 分组ID列表
     */
    List<Long> getProjectGroupIds(Long projectId);

    /**
     * 获取项目内容
     *
     * @param contentId 内容ID
     * @return 项目内容
     */
    H5ProjectContentVO getProjectContent(Long contentId);
}