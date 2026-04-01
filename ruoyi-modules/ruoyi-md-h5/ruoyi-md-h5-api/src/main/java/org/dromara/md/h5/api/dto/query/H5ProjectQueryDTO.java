package org.dromara.md.h5.api.dto.query;

import org.dromara.md.h5.api.dto.PageDtoBase;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * H5项目查询DTO
 *
 * @author your-name
 */
@Getter
@Setter
@Schema(title = "H5项目查询对象")
public class H5ProjectQueryDTO extends PageDtoBase {

    @Schema(description = "分组ID列表")
    private List<Long> groupIds;

    @Schema(description = "项目标题")
    private String title;

    @Schema(description = "type")
    private String type;

    @Schema(description = "是否发布")
    private Integer status;

    @Schema(description = "是否模板")
    private Boolean isTemplate = false;

}
