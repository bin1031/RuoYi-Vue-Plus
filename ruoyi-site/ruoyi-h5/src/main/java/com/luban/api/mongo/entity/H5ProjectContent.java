package com.luban.api.mongo.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;
import java.util.Map;

/**
 * H5项目内容实体类 (存储在MongoDB中)
 *
 * @author your-name
 */
@Data
@Document(collection = "h5_project_content")
public class H5ProjectContent {

    /**
     * 主键ID，与MySQL中H5Project的ID对应
     */
    @Id
    private Long id;

    /**
     * 版本号
     */
    private String version;

    /**
     * 类型
     */
    private String type;

    /**
     * 全局配置
     */
    private Global global;

    /**
     * 布局列表
     */
    private List<Layout> layouts;

    /**
     * 创建时间戳
     */
    private Long createTime;

    /**
     * 更新时间戳
     */
    private Long updateTime;

    /**
     * 全局配置类
     */
    @Data
    public static class Global {
        private Double zoom;
        private Integer dpi;
        private String unit;
        private Boolean showWatermark;
        private BackgroundMusic backgroundMusic;
        private String mode;
        private Layout layout;
        private PageTransition pageTransition;
        private Webpage webpage;
    }

    /**
     * 背景音乐类
     */
    @Data
    public static class BackgroundMusic {
        private String src;
        private Map<String, Object> options;
    }

    /**
     * 页面转换类
     */
    @Data
    public static class PageTransition {
        private String name;
        private String value;
    }

    /**
     * 网页信息类
     */
    @Data
    public static class Webpage {
        private String thumbnail;
    }

    /**
     * 布局类
     */
    @Data
    public static class Layout {
        private String title;
        private String backgroundImage;
        private String backgroundEffectImage;
        private String backgroundColor;
        private BackgroundImageInfo backgroundImageInfo;
        private Boolean backgroundWatermarkEnable;
        private String backgroundRepeat;
        private Object backgroundGradient;
        private BackgroundMask backgroundMask;
        private Integer height;
        private Integer width;
        private Object mosaic;
        private Object border;
        private Object className;
        private Object repeatId;
        private Object repeatGroup;
        private Map<String, Object> metaInfo;
        private Boolean watermarkEnable;
        private Object filter;
        private Object filterInfo;
        private Boolean borderEnable;
        private Integer borderRadius;
        private String borderImageRepeat;
        private List<Element> elements;
    }

    /**
     * 背景图片信息类
     */
    @Data
    public static class BackgroundImageInfo {
        private Integer width;
        private Integer height;
        private Double opacity;
        private Transform transform;
    }

    /**
     * 背景遮罩类
     */
    @Data
    public static class BackgroundMask {
        private String color;
        private Double opacity;
    }

    /**
     * 变换类
     */
    @Data
    public static class Transform {
        private Double a;
        private Double b;
        private Double c;
        private Double d;
        private Double tx;
        private Double ty;
    }

    /**
     * 元素类
     */
    @Data
    public static class Element {
        private String type;
        private String category;
        private Double opacity;
        private List<Integer> padding;
        private Double width;
        private Double height;
        private Double left;
        private Double top;
        private Transform transform;
        private Object boxShadow;
        private Integer resize;
        private Boolean dragable;
        private Boolean rotatable;
        private Boolean editable;
        private Boolean frozen;
        private Boolean hidden;
        private Boolean lock;
        private Integer borderRadius;
        private Map<String, Object> filter;
        private Boolean watermarkEnable;
        private Map<String, Object> metaInfo;
        private String linkId;
        private Boolean groupable;
        private String url;
        private String imageUrl;
        private Integer effectedImageWidth;
        private Integer effectedImageHeight;
        private Integer effectedImageOffsetLeft;
        private Integer effectedImageOffsetTop;
        private List<Object> imageEffects;
        private List<String> aggregatedColors;
        private Object mainColor;
        private Double effectScale;
        private Transform imageTransform;
        private FilterInfo filterInfo;
        private Integer naturalWidth;
        private Integer naturalHeight;
        private String version;
        private List<Animation> animations;
        private String content;
        private List<Object> contents;
        private Boolean autoScale;
        private List<Object> textEffects;
        private String listStyle;
        private Integer autoAdaptive;
        private Object textDecoration;
        private String writingMode;
        private String textAlign;
        private String verticalAlign;
        private List<Object> parents;
    }

    /**
     * 过滤信息类
     */
    @Data
    public static class FilterInfo {
        private Integer id;
        private String zipUrl;
        private String prunedZipUrl;
        private Double strong;
    }

    /**
     * 动画类
     */
    @Data
    public static class Animation {
        private String type;
        private Integer order;
        private Map<String, Object> keyframes;
        private List<String> easing;
        private List<Double> offset;
        private Integer delay;
        private Integer duration;
        private String fill;
        private String name;
        private Object customValues;
        private Integer groupOrder;
        private List<Object> excludeScale;
        private String method;
    }
}