package org.dromara.md.h5.mapper.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * H5分组实体类
 *
 * @author your-name
 */
@Data
@EqualsAndHashCode
@Accessors(chain = true)
@TableName("h5_group")
@Schema(title = "H5分组对象")
public class H5Group implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 分组名称
     */
    private String name;

    /**
     * 父级分组ID，0表示一级分组
     */
    private Long parentId;

    /**
     * 分组类型：1-物料 2-用途 3-行业
     */
    private Integer type;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 状态：0-禁用 1-启用
     */
    private Integer status;

    /**
     * 创建时间戳
     */
    private LocalDateTime createTime;

    /**
     * 更新时间戳
     */
    private LocalDateTime updateTime;

}
