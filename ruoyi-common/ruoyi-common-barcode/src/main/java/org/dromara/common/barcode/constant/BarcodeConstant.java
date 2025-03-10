package org.dromara.common.barcode.constant;

/**
 * 条形码常量
 *
 * @author AprilWind
 */
public interface BarcodeConstant {

    /**
     * 宽度，单位像素
     */
    Integer CODE_WIDTH = 300;

    /**
     * 高度，单位像素
     */
    Integer CODE_HEIGHT = 150;

    /**
     * 前景色，0x000000 表示黑色
     */
    Integer FRONT_COLOR = 0x000000;

    /**
     * 背景色，0xFFFFFF 表示白色
     */
    Integer BACKGROUND_COLOR = 0xFFFFFF;
}
