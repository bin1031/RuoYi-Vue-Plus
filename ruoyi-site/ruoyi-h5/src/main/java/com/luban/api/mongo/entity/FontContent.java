package com.luban.api.mongo.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;
import java.util.Map;

/**
 * 字体内容实体类 (存储在MongoDB中)
 *
 * @author your-name
 */
@Data
@Document(collection = "h5_font_content")
public class FontContent {

    /**
     * 主键ID，与MySQL中Font的ID对应
     */
    @Id
    private Long id;

    /**
     * 字体来源ID
     */
    private String sourceId;

    /**
     * 字体名称
     */
    private String name;

    /**
     * 预览信息
     */
    private Preview preview;

    /**
     * 价格
     */
    private Object price;

    /**
     * 项目列表
     */
    private List<Object> items;

    /**
     * 字体内容详情
     */
    private Content content;

    /**
     * 内容ID
     */
    private Object contentId;

    /**
     * 内容URL
     */
    private String contentUrl;

    /**
     * 语言
     */
    private String lang;

    /**
     * 别名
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

    /**
     * 预览信息类
     */
    @Data
    public static class Preview {
        private String url;
        private Integer width;
        private Integer height;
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
        private OriginFile originFile;
        private Integer woffSize;
        private Integer ttfSize;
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