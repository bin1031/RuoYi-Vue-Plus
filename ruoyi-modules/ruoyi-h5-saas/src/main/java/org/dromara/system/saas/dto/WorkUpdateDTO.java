package org.dromara.system.saas.dto;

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
@Schema(title =  "WorkQueryDTO")
public class WorkUpdateDTO {

    private String title;

    private String description;

    private String coverImageUrl;

    private String width;

    private String height;

    /**
     * 页面模式：h5_swipper、h5_long_page、h5_form
     */
    private String pageMode;

    private List<Object> pages;

    private LocalDateTime updateTime = LocalDateTime.now();

    private boolean isPublish;

    private boolean isTemplate;
}
