package com.pcloud.booksflow.form.api.dto;


import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 字段配置DTO
 */
@Data
@ApiModel(description = "字段配置DTO", discriminator = "configType")
public class FormFieldDictDTO {

    @ApiModelProperty(value = "主键ID")
    private Long id;

    @NotBlank(message = "配置类型不能为空")
    @ApiModelProperty(value = "配置类型", required = true, example = "contactUnit")
    private String configType;

    @NotBlank(message = "配置名称不能为空")
    @ApiModelProperty(value = "配置名称", required = true)
    private String name;

    @NotBlank(message = "编码不能为空")
    @ApiModelProperty(value = "编码", required = true)
    private String code;

    @ApiModelProperty(value = "父级ID")
    private Long parentId;

    @ApiModelProperty(value = "其他字段(JSON格式)")
    @JsonTypeInfo(
            use = JsonTypeInfo.Id.NAME,
            include = JsonTypeInfo.As.EXTERNAL_PROPERTY,
            property = "configType",
            defaultImpl = FormFieldDictDTO.OtherFields.class
    )//类型：单位类型、往来单位、税率 、费用分类、费用科目、仓库管理
    @JsonSubTypes({
            @JsonSubTypes.Type(value = FormFieldDictDTO.OtherFields.class, name = "unitContact"),
            @JsonSubTypes.Type(value = FormFieldDictDTO.ContactUnitDTO.class, name = "contactUnit"),
            @JsonSubTypes.Type(value = FormFieldDictDTO.TaxRateDTO.class, name = "expense"),
            @JsonSubTypes.Type(value = FormFieldDictDTO.OtherFields.class, name = "expenseCategory"),
            @JsonSubTypes.Type(value = FormFieldDictDTO.ExpenseSubjectDTO.class, name = "expenseSubject"),
            @JsonSubTypes.Type(value = FormFieldDictDTO.WarehouseDTO.class, name = "warehouse"),
    })
    private OtherFields otherFields;

    @ApiModelProperty(value = "排序", required = true)
    private Integer sortOrder;

    @NotNull(message = "状态不能为空")
    @ApiModelProperty(value = "状态(1:启用,0:禁用)", required = true)
    private Integer status;

    @ApiModelProperty(value = "创建时间")
    private LocalDateTime createdTime;

    @ApiModelProperty(value = "更新时间")
    private LocalDateTime updatedTime;


    /**
     * 扩展其他属性
     */
    @Data
    public static class OtherFields {
    }

    /**
     * 往来单位设置DTO
     */
    @Data
    @ApiModel(description = "往来单位设置DTO")
    public static class ContactUnitDTO extends OtherFields {

        @ApiModelProperty(value = "单位/个人简称")
        @NotBlank(message = "单位/个人简称不能为空")
        private String shortName;

        @ApiModelProperty(value = "所在地区")
        private String region;
        @ApiModelProperty(value = "所在地区adcode")
        private String adcode;

        @ApiModelProperty(value = "证件类型:社会信用代码-socialCreditCode、身份证-idCard、营业执照-businessLicense、组织机构代码-organizationCode")
        private String idTypeId;
        @ApiModelProperty(value = "证件类型title")
        private String idTypeTitle;

        @ApiModelProperty(value = "证件号码")
        private String idNumber;

        @ApiModelProperty(value = "地址")
        private String address;

        @ApiModelProperty(value = "联系人")
        private String contact;

        @ApiModelProperty(value = "联系电话")
        private String phoneNumber;

        @ApiModelProperty(value = "开户行名称")
        private String bankName;

        @ApiModelProperty(value = "开户行账号")
        private String bankAccountNumber;

        @ApiModelProperty(value = "开户行名称")
        private String bankBranchName;

//        @ApiModelProperty(value = "社会信用代码")
//        private String socialCreditCode;

    }


    /**
     * 税率设置DTO
     */
    @Data
    @ApiModel(description = "税率设置DTO")
    public static class TaxRateDTO extends OtherFields {

        @ApiModelProperty(value = "税率")
        private Double rate;

    }

    /**
     * 费用科目设置DTO
     */
    @Data
    @ApiModel(description = "费用科目设置DTO")
    public static class ExpenseSubjectDTO extends OtherFields {

        @ApiModelProperty(value = "费用分类")
        private Long categoryId;
        @ApiModelProperty(value = "费用分类Code")
        private String categoryCode;
        @ApiModelProperty(value = "费用分类title")
        private String categoryTitle;

        @ApiModelProperty(value = "个人税率")
        private Long personalTaxRateId;
        @ApiModelProperty(value = "个人税率Code")
        private String personalTaxRateCode;
        @ApiModelProperty(value = "个人税率title")
        private String personalTaxRateTitle;

        @ApiModelProperty(value = "企业税率")
        private Long corporateTaxRateId;
        @ApiModelProperty(value = "企业税率Code")
        private String corporateTaxRateCode;
        @ApiModelProperty(value = "企业税率title")
        private String corporateTaxRateTitle;

    }

    /**
     * 仓库管理DTO
     */
    @Data
    @ApiModel(description = "仓库管理DTO")
    public static class WarehouseDTO extends OtherFields {
        @ApiModelProperty(value = "仓库地址")
        private String address;
    }

}
