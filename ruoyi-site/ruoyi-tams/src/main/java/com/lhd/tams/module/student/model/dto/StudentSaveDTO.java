package com.lhd.tams.module.student.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "学员分页查询参数")
@Data
public class StudentSaveDTO {

    @Schema(description = "姓名")
    private String name;

    @Schema(description = "电话")
    private String phone;
}
