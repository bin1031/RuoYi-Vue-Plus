package org.dromara.md.h5.mapper.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * H5 组件标签实体
 *
 * @author system
 * @since 2026-03-06
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("h5_tag")
@NoArgsConstructor
@AllArgsConstructor
public class H5Tag {

    /**
     * 主键 ID
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 标签名称
     */
    private String name;

    /**
     * 标签适用类型，NULL 表示通用
     */
    private String type;

    /**
     * 排序值
     */
    private Integer sort;

    /**
     * 是否热门 (1:是 0:否)
     */
    private Integer isHot;

    /**
     * 使用次数
     */
    private Long useCount;

    /**
     * 创建时间 (Unix 时间戳秒级)
     */
    private Long createTime;

    /**
     * 更新时间 (Unix 时间戳秒级)
     */
    private Long updateTime;
}
