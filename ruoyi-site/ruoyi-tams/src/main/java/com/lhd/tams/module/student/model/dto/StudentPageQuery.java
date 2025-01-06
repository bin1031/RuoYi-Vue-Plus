package com.lhd.tams.module.student.model.dto;

import com.lhd.tams.common.model.BasePageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "学员分页查询参数")
@Data
public class StudentPageQuery extends BasePageQuery {

    @Schema(description = "停启用状态")
    private Integer enableState;
}
