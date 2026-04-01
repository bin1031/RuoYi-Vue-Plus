package org.dromara.md.h5.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import org.dromara.md.h5.api.TimestampToLocalDateTimeDeserializer;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 字体内容实体类 (存储在MongoDB中)
 *
 * @author your-name
 */
@Data
public class FontDTO {
    /**
     * 主键ID
     */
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
    private Preview preview;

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
    private Content content;

    /**
     * 创建时间戳
     */
    @JsonDeserialize(using = TimestampToLocalDateTimeDeserializer.class)
    private LocalDateTime createTime;

    /**
     * 更新时间戳
     */
    @JsonDeserialize(using = TimestampToLocalDateTimeDeserializer.class)
    private LocalDateTime updateTime;

    /**
     * 预览信息类
     */
    @Data
    public static class Preview {
        private String url;
        private Integer width;
        private Integer height;
        @JsonProperty("partial_video")
        private String partialVideo;
        private String video;
        private String hex;
        private Integer duration;
    }

    /**
     * 内容详情类
     */
    @Data
    public static class Content {
        private String family;
        private String alias;
        private String style;
        private Integer weight;
        private String woff;
        private String ttf;
        private String lang;
        @JsonProperty("origin_file")
        private OriginFile originFile;
        @JsonProperty("woff_size")
        private Integer woffSize;
        @JsonProperty("ttf_size")
        private Integer ttfSize;
        @JsonProperty("meta_data")
        private MetaData metaData;
    }

    /**
     * 原始文件信息类
     */
    @Data
    public static class OriginFile {
        private Integer size;
        private String url;
    }

    /**
     * 元数据类
     */
    @Data
    public static class MetaData {
        private Integer ascent;
        private Integer descent;
        private Integer emSize;
        private Integer typoAscent;
        private Integer typoDescent;
        private Integer typoLineGap;
        private Integer winAscent;
        private Integer winDescent;
        private Integer capitalHeight;
        private Integer underlinePosition;
        private Integer underlineThickness;
        private Integer fsType;
        private Integer hheadAscent;
        private Integer hheadDescent;
        private Integer hheadLineGap;
        private Integer xheight;
    }
}
