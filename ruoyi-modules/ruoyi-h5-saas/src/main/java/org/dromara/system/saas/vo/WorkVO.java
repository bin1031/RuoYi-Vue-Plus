package org.dromara.system.saas.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author WeiHongBin
 */
@Data
@EqualsAndHashCode
@Accessors(chain = true)
@Schema(title = "Work视图对象")
public class WorkVO {

    private Long id;

    private String title;

    private String description;

    private String coverImageUrl;

    private List<Object> pages;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    private boolean isPublish;

    private boolean isTemplate;
}
