package com.luban.api.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * 字体实体类
 *
 * @author your-name
 */
@Data
@EqualsAndHashCode
@Accessors(chain = true)
@TableName("h5_font")
@Schema(title = "字体对象")
public class Font implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 字体来源
     */
    private String source;

    /**
     * 字体名称
     */
    private String name;

    /**
     * 字体族名称（唯一标识）
     */
    private String fontFamily;

    /**
     * 字体语言类型：zh-中文，en-英文
     */
    private String lang;

    /**
     * 字体别名
     */
    private String alias;

    /**
     * 授权ID
     */
    private Long authorizationId;

    /**
     * 用户角色
     */
    private Integer userOverRole;

    /**
     * 销售类型
     */
    private Integer saleType;

    /**
     * 创建时间戳
     */
    private Long createTime;

    /**
     * 更新时间戳
     */
    private Long updateTime;
}