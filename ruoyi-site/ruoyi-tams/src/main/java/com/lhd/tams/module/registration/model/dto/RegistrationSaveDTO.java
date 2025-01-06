package com.lhd.tams.module.registration.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "上课统计分页查询参数")
@Data
public class RegistrationSaveDTO {

    @Schema(description = "学员id")
    private List<Long> studentIds;

    @Schema(description = "课程id")
    private Long courseId;

    @Schema(description = "真实课程时长，单位分钟")
    private Integer duration;

    @Schema(description = "真实课时")
    private Double lesson;

    @Schema(description = "上课时间")
    private LocalDateTime classTime;
}
