package org.dromara.common.barcode.enums;

import com.google.zxing.BarcodeFormat;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 条形码的种类
 *
 * @author AprilWind
 */
@Getter
@AllArgsConstructor
public enum BarcodeType {

    /**
     * Aztec 2D 条形码格式
     * 适用于高信息密度的编码，类似 QR 码
     */
    AZTEC("Aztec", Integer.MAX_VALUE, BarcodeFormat.AZTEC),

    /**
     * CODABAR 1D 条形码格式
     * 主要用于物流标签和医疗行业
     * 最大长度：16字符
     */
    CODABAR("Codabar", 16, BarcodeFormat.CODABAR),

    /**
     * Code 39 1D 条形码格式
     * 广泛用于工业和物流领域
     * 最大长度：43字符
     */
    CODE_39("Code 39", 43, BarcodeFormat.CODE_39),

    /**
     * Code 93 1D 条形码格式
     * 改进的 Code 39，存储密度更高
     * 最大长度：48字符
     */
    CODE_93("Code 93", 48, BarcodeFormat.CODE_93),

    /**
     * Code 128 1D 条形码格式
     * 支持整个 ASCII 字符集，适用于物流、快递和仓库管理
     * 最大长度：48字符
     */
    CODE_128("Code 128", 48, BarcodeFormat.CODE_128),

    /**
     * Data Matrix 2D 条形码格式
     * 适用于小尺寸高信息密度的编码
     */
    DATA_MATRIX("Data Matrix", Integer.MAX_VALUE, BarcodeFormat.DATA_MATRIX),

    /**
     * EAN-8 1D 条形码格式
     * 适用于小型商品包装
     * 最大长度：8字符
     */
    EAN_8("EAN-8", 8, BarcodeFormat.EAN_8),

    /**
     * EAN-13 1D 条形码格式
     * 国际商品条形码标准
     * 最大长度：13字符
     */
    EAN_13("EAN-13", 13, BarcodeFormat.EAN_13),

    /**
     * ITF (Interleaved Two of Five) 1D 条形码格式
     * 适用于物流和仓库
     * 最大长度：14字符
     */
    ITF("ITF", 14, BarcodeFormat.ITF),

    /**
     * MaxiCode 2D 条形码格式
     * 美国 UPS 物流专用
     */
    MAXICODE("MaxiCode", Integer.MAX_VALUE, BarcodeFormat.MAXICODE),

    /**
     * PDF417 2D 条形码格式
     * 适用于身份信息存储，如身份证、机票等
     */
    PDF_417("PDF417", Integer.MAX_VALUE, BarcodeFormat.PDF_417),

    /**
     * QR Code 2D 条形码格式
     * 适用于网址、名片、支付等广泛场景
     */
    QR_CODE("QR Code", Integer.MAX_VALUE, BarcodeFormat.QR_CODE),

    /**
     * RSS-14 1D 条形码格式
     * 常用于食品和药品追溯
     * 最大长度：14字符
     */
    RSS_14("RSS-14", 14, BarcodeFormat.RSS_14),

    /**
     * RSS Expanded 1D 条形码格式
     * 支持更多信息存储
     */
    RSS_EXPANDED("RSS Expanded", Integer.MAX_VALUE, BarcodeFormat.RSS_EXPANDED),

    /**
     * UPC-A 1D 条形码格式
     * 美国零售商品标准条形码
     * 最大长度：12字符
     */
    UPC_A("UPC-A", 12, BarcodeFormat.UPC_A),

    /**
     * UPC-E 1D 条形码格式
     * UPC-A 的简化版本，适用于小商品
     * 最大长度：8字符
     */
    UPC_E("UPC-E", 8, BarcodeFormat.UPC_E),

    /**
     * UPC/EAN 扩展格式
     * 通常作为附加条码使用
     * 最大长度：2字符
     */
    UPC_EAN_EXTENSION("UPC/EAN Extension", 2, BarcodeFormat.UPC_EAN_EXTENSION);

    /**
     * 条形码类型的名称
     */
    private final String typeName;

    /**
     * 每种条形码类型的最大长度限制
     */
    private final int maxLength;

    /**
     * ZXing 对应的条形码格式
     */
    private final BarcodeFormat zxingFormat;

    /**
     * 校验条形码内容是否符合长度要求
     *
     * @param content 条形码内容
     * @return 是否符合长度限制
     */
    public boolean isLengthValid(String content) {
        return content.length() <= this.maxLength;
    }

}

