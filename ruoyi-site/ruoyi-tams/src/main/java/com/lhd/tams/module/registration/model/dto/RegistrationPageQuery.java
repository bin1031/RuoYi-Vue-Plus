package com.lhd.tams.module.registration.model.dto;

import com.lhd.tams.common.model.BasePageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Schema(description = "上课统计分页查询参数")
@Data
public class RegistrationPageQuery extends BasePageQuery {

    @Schema(description = "停启用状态")
    private Integer enableState;

    @Schema(description = "课程id列表")
    private List<Long> courseIdList;

    @Schema(description = "学员id列表")
    private List<Long> studentIdList;

    @Schema(description = "开始上课日期")
    private String startClassTime;

    @Schema(description = "结束上课日期")
    private String endClassTime;

}
