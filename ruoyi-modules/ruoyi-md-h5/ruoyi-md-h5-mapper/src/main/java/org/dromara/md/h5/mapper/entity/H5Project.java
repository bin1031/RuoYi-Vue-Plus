package org.dromara.md.h5.mapper.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * H5项目实体类
 *
 * @author your-name
 */
@Data
@EqualsAndHashCode
@Accessors(chain = true)
@TableName("h5_project")
@Schema(title = "H5项目对象")
public class H5Project implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 类型
     */
    private String type;

    /**
     * 标题
     */
    private String title;

    /**
     * 项目内容（JSON格式）
     */
    private String content;

    /**
     * 内容更新时间戳
     */
    private Long contentUpdatedAt;

    /**
     * 描述
     */
    private String description;

    /**
     * 预览图URL  TODO 后续合并成一个属性
     */
    private String previewUrl;

    /**
     * 水印预览图URL
     */
    private String previewUrlWatermark;

    /**
     * 预览图宽度
     */
    private Integer previewWidth;

    /**
     * 预览图高度
     */
    private Integer previewHeight;

    /**
     * 状态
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

    private Long createdBy;

}
