package org.dromara.md.h5.api.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
 * H5项目视图对象
 *
 * @author your-name
 */
@Data
@EqualsAndHashCode
@Accessors(chain = true)
@Schema(title = "H5项目视图对象")
public class H5ProjectVO {

    /**
     * 主键ID
     */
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
     * 类型
     */
    private String type;

    /**
     * 标题
     */
    private String title;

    /**
     * 内容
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
     * 预览图URL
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

}
