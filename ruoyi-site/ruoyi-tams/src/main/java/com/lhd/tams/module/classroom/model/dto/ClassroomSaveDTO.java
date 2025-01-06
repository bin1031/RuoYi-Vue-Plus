package com.lhd.tams.module.classroom.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "教室新增参数")
@Data
public class ClassroomSaveDTO {

    @Schema(description = "名称")
    private String name;
}
