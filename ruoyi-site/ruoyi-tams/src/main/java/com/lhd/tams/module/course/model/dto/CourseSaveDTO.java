package com.lhd.tams.module.course.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "课程新增参数")
@Data
public class CourseSaveDTO {

    @Schema(description = "名称")
    private String name;

    @Schema(description = "课程时长，单位分钟")
    private Integer duration;

    @Schema(description = "课时")
    private Double lesson;

    @Schema(description = "背景颜色")
    private String backgroundColor;
}
