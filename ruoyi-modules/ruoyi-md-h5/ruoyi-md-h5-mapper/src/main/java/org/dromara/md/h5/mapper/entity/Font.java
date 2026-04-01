package org.dromara.md.h5.mapper.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * 字体实体类
 *
 * @author your-name
 */
@Getter
@Setter
@TableName("h5_font")
@Schema(title = "字体对象")
public class Font {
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
     * 预览（JSON格式）
     */
    private String preview;

    /**
     * 字体语言类型：zh-中文，en-英文
     */
    private String lang;

    /**
     * 字体别名
     */
    private String alias;

    /**
     * 字体内容（JSON格式）
     */
    private String content;

    /**
     * 创建时间戳
     */
    private LocalDateTime createTime;

    /**
     * 更新时间戳
     */
    private LocalDateTime updateTime;
}
