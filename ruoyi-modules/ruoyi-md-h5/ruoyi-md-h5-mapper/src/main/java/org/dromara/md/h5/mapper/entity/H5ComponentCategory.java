package org.dromara.md.h5.mapper.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * H5 组件分类实体
 *
 * @author system
 * @since 2026-03-06
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("h5_component_category")
@NoArgsConstructor
@AllArgsConstructor
public class H5ComponentCategory {

    /**
     * 主键 ID
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 父分类 ID(0 为一级分类)
     */
    private Long parentId;

    /**
     * 分类名称
     */
    private String name;

    /**
     * 分类类型 (text/image/extension/background/music)
     */
    private String type;

    /**
     * 排序值
     */
    private Integer sort;

    /**
     * 分类图标 URL
     */
    private String icon;

    /**
     * 分类描述
     */
    private String description;

    /**
     * 是否系统预设 (1:是 0:否)
     */
    private Integer isSystem;

    /**
     * 创建时间 (Unix 时间戳秒级)
     */
    private Long createTime;

    /**
     * 更新时间 (Unix 时间戳秒级)
     */
    private Long updateTime;
}
