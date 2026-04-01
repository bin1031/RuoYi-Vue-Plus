package org.dromara.md.h5.mapper.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.dromara.md.h5.mapper.entity.FormSubmission;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Map;

/**
 * 表单提交记录 Mapper接口
 *
 * @author your-name
 */
@Mapper
public interface FormSubmissionDao extends BaseMapper<FormSubmission> {
    /**
     * 根据项目ID和字段过滤条件分页查询表单提交记录
     *
     * @param page           分页对象
     * @param projectId 项目ID
     * @param fieldFilters   字段过滤条件
     * @return 表单提交记录分页数据
     */
    IPage<FormSubmission> selectByProjectIdWithFieldFilters(
            IPage<FormSubmission> page,
            @Param("projectId") Long projectId,
            @Param("fieldFilters") Map<String, Object> fieldFilters);
}
