package org.dromara.md.h5.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import org.dromara.md.h5.mapper.entity.H5Project;
import org.dromara.md.h5.api.dto.H5ProjectContentDTO;
import org.dromara.md.h5.api.dto.query.H5ProjectQueryDTO;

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
    boolean saveH5ProjectWithContent(H5Project h5Project, H5ProjectContentDTO content, List<Long> groupIds);

    /**
     * 批量保存H5项目及其内容
     *
     * @param projects 项目信息列表
     * @return 是否保存成功
     */
    boolean saveBatchH5ProjectsWithContent(List<H5Project> projects);

    /**
     * 更新H5项目及其内容
     *
     * @param h5Project H5项目信息
     * @param content   项目内容
     * @param groupIds  分组ID列表
     * @return 是否更新成功
     */
    boolean updateH5ProjectWithContent(H5Project h5Project, H5ProjectContentDTO content, List<Long> groupIds);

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

    boolean updateContent(Long projectId, H5ProjectContentDTO content);

    boolean updateStatus(Long projectId, Integer status);

    /**
     * 获取项目内容
     *
     * @param projectId 项目ID
     * @return 项目内容
     */
    String getProjectContent(Long projectId);

    /**
     * 根据条件分页查询H5项目
     *
     * @param queryDTO 查询条件
     * @return 分页结果
     */
    IPage<H5Project> pageH5Projects(H5ProjectQueryDTO queryDTO);
}
