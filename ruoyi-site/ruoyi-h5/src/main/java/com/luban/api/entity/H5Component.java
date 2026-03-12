package com.luban.api.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Map;

/**
 * H5 组件实体
 *
 * @author system
 * @since 2026-03-06
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("h5_component")
@NoArgsConstructor
@AllArgsConstructor
public class H5Component {

    /**
     * 主键 ID
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 组件名称
     */
    private String name;

    /**
     * 组件类型 (text/image/form/map/background/music)
     */
    private String type;

    /**
     * 缩略图 URL
     */
    private String thumbnailUrl;

    /**
     * 预览图 URL
     */
    private String previewUrl;

    /**
     * 组件完整配置数据 (JSON 格式)
     */
    private Map<String, Object> content;

    /**
     * 使用次数统计
     */
    private Long usageCount;

    /**
     * 点赞数量
     */
    private Long likeCount;

    /**
     * 是否付费组件 (1:是 0:否)
     */
    private Integer isPremium;

    /**
     * 是否系统预设 (1:是 0:否)
     */
    private Integer isSystem;

    /**
     * 状态 (1:启用 0:禁用)
     */
    private Integer status;

    /**
     * 备注说明
     */
    private String remark;

    /**
     * 创建时间 (Unix 时间戳秒级)
     */
    private Long createTime;

    /**
     * 更新时间 (Unix 时间戳秒级)
     */
    private Long updateTime;
}
