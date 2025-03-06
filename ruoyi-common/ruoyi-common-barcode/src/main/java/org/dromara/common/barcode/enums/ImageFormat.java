package org.dromara.common.barcode.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 图片枚举
 *
 * @author AprilWind
 */
@Getter
@AllArgsConstructor
public enum ImageFormat {

    /**
     * PNG格式：无损压缩，适用于需要高质量图像的场景，通常用于条形码和二维码等
     */
    PNG("PNG"),

    /**
     * JPEG格式：有损压缩，适用于存储较大的彩色图像，常用于照片和Web图像
     */
    JPEG("JPEG"),

    /**
     * GIF格式：支持动画和透明背景，但只支持256种颜色。适用于简单图像或小动画
     */
    GIF("GIF"),

    /**
     * BMP格式：未压缩格式，适用于高质量图像存储，但文件较大，通常不适合Web使用
     */
    BMP("BMP"),

    /**
     * TIFF格式：无损压缩，通常用于扫描和打印高质量图像，适合需要高精度的图像存储
     */
    TIFF("TIFF"),

    /**
     * WEBP格式：由Google开发，支持有损和无损压缩，文件较小，适用于Web，特别适合移动端使用
     */
    WEBP("WEBP"),

    /**
     * JPG格式：是JPEG格式的简称，常用于照片和图像压缩。与JPEG等效，可以接受`.jpg`和`.jpeg`两种扩展名
     */
    JPG("JPG");

    private final String format;

}
