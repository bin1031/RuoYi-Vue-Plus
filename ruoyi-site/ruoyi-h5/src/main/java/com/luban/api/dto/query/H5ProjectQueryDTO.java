package com.luban.api.dto.query;

import com.luban.api.dto.PageDtoBase;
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

    /**
     * 分组ID列表
     */
    @Schema(description = "分组ID列表")
    private List<Long> groupIds;

    /**
     * 项目标题
     */
    @Schema(description = "项目标题")
    private String title;
}
