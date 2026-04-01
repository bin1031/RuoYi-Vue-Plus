package org.dromara.md.h5.mapper.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * H5 组件与分类关联实体
 *
 * @author system
 * @since 2026-03-06
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("h5_component_category_rel")
@NoArgsConstructor
@AllArgsConstructor
public class H5ComponentCategoryRel {

    /**
     * 主键 ID
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 组件 ID
     */
    private Long componentId;

    /**
     * 分类 ID
     */
    private Long categoryId;

    /**
     * 创建时间 (Unix 时间戳秒级)
     */
    private Long createTime;
}
