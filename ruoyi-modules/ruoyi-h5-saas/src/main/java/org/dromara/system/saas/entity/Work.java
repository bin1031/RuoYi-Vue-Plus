package org.dromara.system.saas.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 *
 * </p>
 *
 * @author WeiHongBin
 * @since 2019-11-26
 */
@Data
@EqualsAndHashCode
@Accessors(chain = true)
@Schema(title = "Work对象")
public class Work implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(title = "标题")
    private String title;

    @Schema(title = "描述")
    private String description;

    private String coverImageUrl;

    private String pages;

    private String width;

    private String height;

    /**
     * 页面模式：h5_swipper、h5_long_page、h5_form
     */
    private String pageMode;

    private Boolean isPublish;

    private Boolean isTemplate;

    @Schema(title = "创建时间")
    private LocalDateTime createTime;

    @Schema(title = "更新时间")
    private LocalDateTime updateTime;


}
