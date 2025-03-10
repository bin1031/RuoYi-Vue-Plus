package org.dromara.common.barcode.utils;

import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.barcode.constant.BarcodeConstant;
import org.dromara.common.barcode.enums.BarcodeType;
import org.dromara.common.barcode.enums.ImageFormat;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.OutputStream;
import java.util.Arrays;

/**
 * 条形码工具类
 *
 * @author AprilWind
 */
@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class BarcodeUtil {

    /**
     * 生成条形码并保存为指定文件
     *
     * @param content     条形码内容
     * @param barcodeType 条形码种类
     * @param format      图像格式
     * @param file        保存条形码图像的文件
     * @throws Exception 可能的异常
     */
    public static void generateBarcodeToFile(String content, BarcodeType barcodeType, ImageFormat format, File file) throws Exception {
        generateBarcodeToFile(content, barcodeType, BarcodeConstant.CODE_WIDTH, BarcodeConstant.CODE_HEIGHT, format, file);
    }

    /**
     * 生成条形码并保存为指定文件
     *
     * @param content     条形码内容
     * @param barcodeType 条形码种类
     * @param width       图像宽度
     * @param height      图像高度
     * @param format      图像格式
     * @param file        保存条形码图像的文件
     * @throws Exception 可能的异常
     */
    public static void generateBarcodeToFile(String content, BarcodeType barcodeType, int width, int height, ImageFormat format, File file) throws Exception {
        // 生成条形码的 BufferedImage 图像
        BufferedImage image = generateBarcodeImage(content, width, height, barcodeType);
        // 将图像保存为指定格式的文件
        ImageIO.write(image, format.getFormat(), file);
    }

    /**
     * 生成条形码并将图像写入指定的输出流
     *
     * @param content      条形码内容
     * @param barcodeType  条形码种类
     * @param format       图像格式
     * @param outputStream 输出流，用于写入条形码图像
     * @throws Exception 可能的异常
     */
    public static void generateBarcodeToOutputStream(String content, BarcodeType barcodeType, ImageFormat format, OutputStream outputStream) throws Exception {
        generateBarcodeToOutputStream(content, barcodeType, BarcodeConstant.CODE_WIDTH, BarcodeConstant.CODE_HEIGHT, format, outputStream);
    }

    /**
     * 生成条形码并将图像写入指定的输出流
     *
     * @param content      条形码内容
     * @param barcodeType  条形码种类
     * @param width        图像宽度
     * @param height       图像高度
     * @param format       图像格式
     * @param outputStream 输出流，用于写入条形码图像
     * @throws Exception 可能的异常
     */
    public static void generateBarcodeToOutputStream(String content, BarcodeType barcodeType, int width, int height, ImageFormat format, OutputStream outputStream) throws Exception {
        // 生成条形码的 BufferedImage 图像
        BufferedImage image = generateBarcodeImage(content, width, height, barcodeType);

        // 将图像写入输出流，使用指定的图像格式
        ImageIO.write(image, format.getFormat(), outputStream);
    }

    /**
     * 生成条形码并返回指定格式的字节数组
     *
     * @param content     条形码内容
     * @param barcodeType 条形码种类
     * @param format      图像格式
     * @return 生成的条形码图像字节数组
     * @throws Exception 可能的异常
     */
    public static byte[] generateBarcodeByte(String content, BarcodeType barcodeType, ImageFormat format) throws Exception {
        return generateBarcodeByte(content, barcodeType, BarcodeConstant.CODE_WIDTH, BarcodeConstant.CODE_HEIGHT, format);
    }

    /**
     * 生成条形码并返回指定格式的字节数组
     *
     * @param content     条形码内容
     * @param barcodeType 条形码种类
     * @param width       图像宽度
     * @param height      图像高度
     * @param format      图像格式
     * @return 生成的条形码图像字节数组
     * @throws Exception 可能的异常
     */
    public static byte[] generateBarcodeByte(String content, BarcodeType barcodeType, int width, int height, ImageFormat format) throws Exception {
        BufferedImage image = generateBarcodeImage(content, width, height, barcodeType);
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(image, format.getFormat(), baos);
        return baos.toByteArray();
    }

    /**
     * 生成条形码并返回 BufferedImage
     *
     * @param content     条形码内容
     * @param barcodeType 条形码的种类
     * @return 生成的 BufferedImage
     * @throws WriterException 生成失败异常
     */
    public static BufferedImage generateBarcodeImage(String content, BarcodeType barcodeType) throws WriterException {
        return generateBarcodeImage(content, BarcodeConstant.CODE_WIDTH, BarcodeConstant.CODE_HEIGHT, barcodeType);
    }

    /**
     * 生成条形码并返回 BufferedImage
     *
     * @param content     条形码内容
     * @param width       宽度
     * @param height      高度
     * @param barcodeType 条形码的种类
     * @return 生成的 BufferedImage
     * @throws WriterException 生成失败异常
     */
    public static BufferedImage generateBarcodeImage(String content, int width, int height, BarcodeType barcodeType) throws WriterException {
        //校验条形码内容是否符合长度要求
        if (!barcodeType.isLengthValid(content)) {
            log.error("条形码内容长度超出限制: 最大长度为 {}，实际长度为 {}", barcodeType.getMaxLength(), content.length());
            throw new IllegalArgumentException("条形码内容长度超出限制");
        }

        log.debug("开始生成条形码，内容：{}", content);
        log.debug("条形码尺寸：{}x{}", width, height);

        // 生成 BitMatrix（二维码的黑白数据矩阵）
        MultiFormatWriter writer = new MultiFormatWriter();
        BitMatrix bitMatrix = writer.encode(content, barcodeType.getZxingFormat(), width, height);

        // 获取矩阵大小
        int matrixWidth = bitMatrix.getWidth();
        int matrixHeight = bitMatrix.getHeight();

        // 创建 BufferedImage，使用 RGB 颜色模式
        BufferedImage image = new BufferedImage(matrixWidth, matrixHeight, BufferedImage.TYPE_INT_RGB);

        // 根据图片大小选择合适的填充方式
        if (matrixWidth * matrixHeight < 1000 * 1000) {
            // 适用于小图的填充方式（批量 setRGB）
            fillImageWithSetRGB(image, bitMatrix);
        } else {
            // 适用于大图的填充方式（直接操作 WritableRaster）
            fillImageWithWritableRaster(image, bitMatrix);
        }

        log.debug("条形码图像生成完毕");
        return image;
    }

    /**
     * 方案 1：小尺寸（小于 1000x1000 像素）条形码填充，使用 setRGB 批量写入
     *
     * @param image     目标 BufferedImage
     * @param bitMatrix 二维码矩阵
     */
    private static void fillImageWithSetRGB(BufferedImage image, BitMatrix bitMatrix) {
        int width = bitMatrix.getWidth();
        int height = bitMatrix.getHeight();

        // 创建图形上下文
        Graphics2D graphics = image.createGraphics();
        try {
            // 先填充白色背景
            graphics.setColor(Color.WHITE);
            graphics.fillRect(0, 0, width, height);
        } finally {
            graphics.dispose();
        }

        // 创建像素数组
        int[] pixels = new int[width * height];
        int white = Color.WHITE.getRGB();
        int black = Color.BLACK.getRGB();

        // **先填充白色背景**
        Arrays.fill(pixels, white);

        // **再填充黑色条形码**
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (bitMatrix.get(x, y)) {
                    pixels[y * width + x] = black;
                }
            }
        }

        // **将数据写入 BufferedImage**
        image.setRGB(0, 0, width, height, pixels, 0, width);
    }

    /**
     * 方案 2：大尺寸（大于等于 1000x1000 像素）条形码填充，使用 WritableRaster 直接写入
     *
     * @param image     目标 BufferedImage
     * @param bitMatrix 二维码矩阵
     */
    private static void fillImageWithWritableRaster(BufferedImage image, BitMatrix bitMatrix) {
        int width = bitMatrix.getWidth();
        int height = bitMatrix.getHeight();

        // 创建图形上下文
        Graphics2D graphics = image.createGraphics();
        try {
            // 先填充白色背景
            graphics.setColor(Color.WHITE);
            graphics.fillRect(0, 0, width, height);
        } finally {
            graphics.dispose();
        }
        // 获取 WritableRaster（直接操作像素数据）
        WritableRaster raster = image.getRaster();
        // **遍历 bitMatrix，将黑色部分填充**
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (bitMatrix.get(x, y)) {
                    // 设置 RGB 三个通道都为 0（黑色）
                    raster.setSample(x, y, 0, 0);// 红色通道
                    raster.setSample(x, y, 1, 0);// 绿色通道
                    raster.setSample(x, y, 2, 0);// 蓝色通道
                }
            }
        }
    }

}
