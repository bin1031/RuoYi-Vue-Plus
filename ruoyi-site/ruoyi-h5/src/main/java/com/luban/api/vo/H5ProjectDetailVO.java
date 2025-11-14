package com.luban.api.vo;

import com.luban.api.entity.H5Project;
import com.luban.api.mongo.entity.H5ProjectContent;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * H5项目详情VO
 */
@Data
@EqualsAndHashCode
@Accessors(chain = true)
@Schema(title = "H5项目详情")
public class H5ProjectDetailVO {

    /**
     * 项目基本信息
     */
    @Schema(title = "项目基本信息")
    private H5Project project;

    /**
     * 项目内容
     */
    @Schema(title = "项目内容")
    private H5ProjectContent content;

    /**
     * 项目关联的分组ID列表
     */
    @Schema(title = "项目关联的分组ID列表")
    private List<Long> groupIds;
}