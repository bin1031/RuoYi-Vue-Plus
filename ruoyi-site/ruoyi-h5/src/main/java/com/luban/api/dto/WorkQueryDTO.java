package com.luban.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @author WeiHongBin
 */
@Data
@EqualsAndHashCode
@Accessors(chain = true)
@Schema(title = "WorkQueryDTO")
public class WorkQueryDTO extends PageDtoBase {

    private String title;

    private Boolean isPublish;

    private Boolean isTemplate;
}
