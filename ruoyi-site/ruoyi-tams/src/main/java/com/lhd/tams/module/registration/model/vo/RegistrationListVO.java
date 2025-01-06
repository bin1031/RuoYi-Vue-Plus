package com.lhd.tams.module.registration.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "上课统计列表返回结果")
@Data
public class RegistrationListVO {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "学员姓名")
    private String studentName;

    @Schema(description = "电话")
    private String studentPhone;

    @Schema(description = "课程名称")
    private String courseName;

    @Schema(description = "真实课程时长，单位分钟")
    private Integer duration;

    @Schema(description = "真实课时")
    private Double lesson;

    @Schema(description = "上课时间")
    private LocalDateTime classTime;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "停启用状态")
    private Integer enableState;
}
