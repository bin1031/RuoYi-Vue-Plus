package org.dromara.md.h5.mapper.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 作品
 * </p>
 *
 * @author lizhengwei
 * @since 2024-06-21
 */
@Data

@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Schema(name = "Scripts对象", description = "作品")
public class Scripts implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @Schema(title = "标题")
    private String title;

    @Schema(title = "内容")
    private String content;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;


}
