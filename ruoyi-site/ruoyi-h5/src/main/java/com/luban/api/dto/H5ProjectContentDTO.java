package com.luban.api.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.luban.api.util.TimestampToLocalDateTimeDeserializer;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * H5项目内容实体类 (存储在MongoDB中)
 *
 * @author your-name
 */
@Data
public class H5ProjectContentDTO {

    /**
     * 主键ID，与MySQL中H5Project的ID对应
     */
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
    @JsonDeserialize(using = TimestampToLocalDateTimeDeserializer.class)
    private LocalDateTime createTime;

    /**
     * 更新时间戳
     */
    @JsonDeserialize(using = TimestampToLocalDateTimeDeserializer.class)
    private LocalDateTime updateTime;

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
     * 元素类型枚举
     */
    @Getter
    public enum ElementType {
        IMAGE("image"),
        TEXT("text"),
        SVG("svg"),
        GROUP("group"),
        FORM("form"),
        MAP("map");

        private final String value;

        ElementType(String value) {
            this.value = value;
        }

        public static ElementType fromValue(String value) {
            for (ElementType type : ElementType.values()) {
                if (type.getValue().equals(value)) {
                    return type;
                }
            }
            throw new IllegalArgumentException("Unknown element type: " + value);
        }
    }

    /**
     * 元素基类
     */
    @Data
    @JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type",
        defaultImpl = Element.class
    )
    @JsonSubTypes({
        @JsonSubTypes.Type(value = ImageElement.class, name = "image"),
        @JsonSubTypes.Type(value = TextElement.class, name = "text"),
        @JsonSubTypes.Type(value = SvgElement.class, name = "svg"),
        @JsonSubTypes.Type(value = GroupElement.class, name = "group"),
        @JsonSubTypes.Type(value = FormElement.class, name = "form"),
        @JsonSubTypes.Type(value = MapElement.class, name = "map")
    })
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Element {
        private String uuid;
        private ElementType type;
        private String title;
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
        private Object flex;
        private Object backgroundColor;
        private Object backgroundEffect;
        private Object border;
        private Object blendMode;
        private MaskInfo maskInfo;
        private Suspension suspension;
        private String version;
        private List<Animation> animations;
        private List<Object> events;
    }

    /**
     * 图片元素类
     */
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ImageElement extends Element {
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
        private String resourceType;
        private Integer naturalDuration;
        private Boolean enableDragToMask;
        private Boolean loop;
        private Boolean canDownload;
        private EffectedResult effectedResult;

        public ImageElement() {
            this.setType(ElementType.IMAGE);
        }
    }

    /**
     * 文本元素类
     */
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class TextElement extends Element {
        private String color;
        private String fontFamily;
        private String fontStyle;
        private Integer fontWeight;
        private Integer fontSize;
        private Double lineHeight;
        private Integer letterSpacing;
        private String textDecoration;
        private String writingMode;
        private String textAlign;
        private String verticalAlign;
        private String content;
        private List<ContentItem> contents;
        private Boolean autoScale;
        private List<Object> textEffects;
        private String listStyle;
        private Integer autoAdaptive;
        private Boolean adjustsFontSize;
        private Object textShadow;
        private String bindDataKey;
        private Double effectScale;
        private List<String> aggregatedColors;
        private Object mainColor;

        public TextElement() {
            this.setType(ElementType.TEXT);
        }
    }

    /**
     * SVG元素类
     */
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class SvgElement extends Element {
        private String url;
        private String content;
        private List<String> colors;
        private Object containerTransform;

        public SvgElement() {
            this.setType(ElementType.SVG);
        }
    }

    /**
     * 组元素类
     */
    @Data
    @EqualsAndHashCode(callSuper = true)
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class GroupElement extends Element {
        private List<Element> elements;
        private Boolean splitenable;
        private Boolean autoGrow;

        public GroupElement() {
            this.setType(ElementType.GROUP);
        }
    }

    /**
     * 表单元素类
     */
    @Data
    @EqualsAndHashCode(callSuper = true)
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class FormElement extends Element {
        private Map<String, Object> formData;
        private FormOptions formOptions;
        private FormSchema formSchema;
        private FormTheme formTheme;
        private List<FormItem> formItems;
        private String fontFamily;
        private String fontStyle;
        private Integer fontWeight;
        private Integer fontSize;
        private String textDecoration;
        private String content;
        private List<ContentItem> contents;
        private Integer minWidth;
        private Integer maxWidth;
        private Integer minHeight;
        private Integer maxHeight;
        private String color;

        public FormElement() {
            this.setType(ElementType.FORM);
        }
    }

    /**
     * 地图元素类
     */
    @Data
    @EqualsAndHashCode(callSuper = true)
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class MapElement extends Element {
        private Double longitude;
        private Double latitude;
        private String address;
        private Integer zoom;
        private List<Integer> borderWidth;
        private Integer fontSize;
        private Integer borderRadiusX;
        private Integer borderRadiusY;
        private String borderColor;
        private String color;
        private String imageDataUrl;

        public MapElement() {
            this.setType(ElementType.MAP);
        }
    }

    /**
     * 遮罩信息类
     */
    @Data
    public static class MaskInfo {
        private Boolean enable;
        private Boolean showSelf;
        private String imageUrl;
        private EffectedResult effectedResult;
    }

    /**
     * 生效结果类
     */
    @Data
    public static class EffectedResult {
        private Integer width;
        private Integer height;
        private Integer left;
        private Integer top;
        private Integer right;
    }

    /**
     * 悬浮设置类
     */
    @Data
    public static class Suspension {
        private Boolean enable;
        private Object top;
        private Object left;
        private Object right;
        private Object bottom;
    }

    /**
     * 表单选项类
     */
    @Data
    public static class FormOptions {
        private String id;
        private String started_at;
        private String finished_at;
        private Auth auth;
    }

    /**
     * 认证类
     */
    @Data
    public static class Auth {
        private Boolean wechat;
    }

    /**
     * 表单结构类
     */
    @Data
    public static class FormSchema {
        private String type;
        private List<String> required;
        private Map<String, Property> properties;
    }

    /**
     * 属性类
     */
    @Data
    public static class Property {
        private String type;
        private String title;
        private String format;
        private String pattern;
        private String description;
        private String defaultValue;
    }

    /**
     * 表单主题类
     */
    @Data
    public static class FormTheme {
        private List<String> colors;
        private Common common;
        private Question question;
        private Image image;
        private Border border;
        private List<String> hintColors;
        private Text text;
    }

    /**
     * 通用设置类
     */
    @Data
    public static class Common {
        private Integer verticalPadding;
    }

    /**
     * 问题设置类
     */
    @Data
    public static class Question {
        private Integer space;
    }

    /**
     * 图片设置类
     */
    @Data
    public static class Image {
        private Integer column;
        private Integer width;
        private Integer height;
    }

    /**
     * 边框设置类
     */
    @Data
    public static class Border {
        private Integer width;
        private Integer radius;
    }

    /**
     * 文本设置类
     */
    @Data
    public static class Text {
        private String submitText;
    }

    /**
     * 表单项类
     */
    @Data
    public static class FormItem {
        private String prop;
        private String widget;
        private Verify verify;
    }

    /**
     * 内容项类
     */
    @Data
    public static class ContentItem {
        private String color;
        private String fontFamily;
        private Integer fontSize;
        private String fontStyle;
        private Integer fontWeight;
        private String textDecoration;
        private String content;
    }

    /**
     * 验证类
     */
    @Data
    public static class Verify {
        private Boolean enable;
        private String hint;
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
        private Integer delay;
        private Integer duration;
        private String fill;
        private String name;
        private String easing;
        private Integer groupOrder;
    }
}
