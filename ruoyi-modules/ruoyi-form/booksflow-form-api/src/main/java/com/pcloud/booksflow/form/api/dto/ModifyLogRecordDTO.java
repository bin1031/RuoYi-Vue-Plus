package com.pcloud.booksflow.form.api.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import java.io.Serializable;
import java.util.Date;

/**
 * 修改日志记录DTO
 *
 * @author 李郑伟
 */
@Data
@ApiModel(description = "修改日志记录DTO")
public class ModifyLogRecordDTO implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 数据库列说明:
     *   实体类型，如：FormFieldDict, FormTemplate, FormTemplateField等
     */
    @ApiModelProperty(value = "实体类型")
    private String entityType;

    /**
     * 数据库列说明:
     *   实体ID
     */
    @ApiModelProperty(value = "实体ID")
    @NotBlank(message = "实体ID不能为空")
    private String entityId;

    /**
     * formCode
     */
    @ApiModelProperty(value = "formCode")
    private String formCode;

    /**
     * 数据库列说明:
     *   描述
     */
    @ApiModelProperty(value = "描述")
    private String description;

    /**
     * 数据库列说明:
     *   字段中文名
     */
    @ApiModelProperty(value = "字段中文名")
    private String fieldChineseName;

    /**
     * 数据库列说明:
     *   字段英文名
     */
    @ApiModelProperty(value = "字段英文名")
    private String fieldEnglishName;

    /**
     * 数据库列说明:
     *   修改前值
     */
    @ApiModelProperty(value = "修改前值")
    private String oldValue;

    /**
     * 数据库列说明:
     *   修改后值
     */
    @ApiModelProperty(value = "修改后值")
    private String newValue;

    /**
     * 数据库列说明:
     *   操作人ID
     */
    @ApiModelProperty(value = "操作人ID")
    private Long operator;

    /**
     * 数据库列说明:
     *   操作人ID
     */
    @ApiModelProperty(value = "操作人姓名")
    private String operatorName;

    /**
     * 数据库列说明:
     *   操作时间
     */
    @ApiModelProperty(value = "操作时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date operationTime;

    /**
     * 数据库列说明:
     *   服务名称
     */
    @ApiModelProperty(value = "服务名称")
    private String serviceName;

}
