package org.dromara.md.h5.mapper.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * H5项目与分组关联实体类
 *
 * @author your-name
 */
@Data
@EqualsAndHashCode
@Accessors(chain = true)
@TableName("h5_project_group")
@Schema(title = "H5项目与分组关联对象")
public class H5ProjectGroup implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 项目ID
     */
    private Long projectId;

    /**
     * 分组ID
     */
    private Long groupId;

    /**
     * 创建时间戳
     */
    private LocalDateTime createTime;

}
