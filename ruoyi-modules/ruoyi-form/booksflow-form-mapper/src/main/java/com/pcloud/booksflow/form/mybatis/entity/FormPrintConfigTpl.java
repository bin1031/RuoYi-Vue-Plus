package com.pcloud.booksflow.form.mybatis.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;


@Data
@TableName("form_print_config_tpl")
public class FormPrintConfigTpl implements Serializable {

    private Long id;
    /**
     * 表单打印配置 ID
     */
    private Long formPrintConfigId;

    /**
     * 模板文件url
     */
    private String fileUrl;

    /**
     * 文件类型：doc、excel
     */
    private String fileType;

    /**
     * file_wps_id
     */
    private String fileWpsId;

    /**
     * 创建人
     */
    private Long createdBy;

    /**
     * 更新人
     */
    private Long updatedBy;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;

    /**
     * 打印字段
     */
    private String printFields;

    /**
     * 扩展属性(JSON格式)
     */
    private String ext;

    /**
     * 是否删除(0:否,1:是)
     */
    private Integer deleted;

    private static final long serialVersionUID = 1L;
}
