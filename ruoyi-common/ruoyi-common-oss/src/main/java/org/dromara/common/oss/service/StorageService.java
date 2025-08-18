package org.dromara.common.oss.service;

import org.dromara.common.oss.entity.SysOssExt;
import org.dromara.common.oss.entity.UploadResult;
import org.dromara.common.oss.enums.AccessPolicyType;
import org.dromara.common.oss.exception.OssException;
import org.dromara.common.oss.properties.OssProperties;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Path;
import java.time.Duration;
import java.util.function.Consumer;

/**
 * 通用存储服务接口
 * <p>
 * 定义了对象存储系统常见的功能，包括：
 * <ul>
 *   <li>文件上传（支持 MultipartFile、File、InputStream、byte[] 等多种形式）</li>
 *   <li>文件下载（支持输出流、本地临时路径、输入流等）</li>
 *   <li>文件删除</li>
 *   <li>获取私有访问 URL、临时上传 URL</li>
 * </ul>
 * </p>
 *
 * @author AprilWind
 */
public interface StorageService {

    // ========== 基础信息 ==========

    /**
     * 获取存储服务的唯一配置键
     * <p>
     * 用于标识不同的存储服务实例，例如：
     * - "local" 表示本地存储
     * - "s3"    表示 Amazon S3
     * - "qiniu" 表示七牛云
     * </p>
     *
     * @return 存储服务配置键
     */
    String getConfigKey();

    /**
     * 获取当前桶权限类型
     *
     * @return 当前桶权限类型code
     */
    AccessPolicyType getAccessPolicy();

    /**
     * 检查当前存储客户端配置是否与传入配置相同
     * <p>
     * 用于判断是否需要重新创建存储客户端实例。
     * </p>
     *
     * @param properties 待比较的 OSS 配置属性
     * @return 如果配置相同返回 true，否则返回 false
     */
    boolean checkPropertiesSame(OssProperties properties);

    // ========== 上传相关 ==========

    /**
     * 上传 {@link MultipartFile} 到对象存储
     *
     * @param ossId 对象存储主键
     * @param file  要上传的 MultipartFile 对象
     * @param ext1  扩展信息（可选），用于存储额外的业务字段
     * @return 上传结果，包含文件 URL、ossId、文件名等信息
     * @throws IOException  文件读取失败
     * @throws OssException 上传失败时抛出
     */
    UploadResult upload(Long ossId, MultipartFile file, SysOssExt ext1) throws IOException;

    /**
     * 上传本地 {@link File} 到对象存储
     *
     * @param ossId 对象存储主键
     * @param file  要上传的文件对象
     * @param ext1  扩展信息
     * @return 上传结果
     * @throws OssException 上传失败时抛出
     */
    UploadResult upload(Long ossId, File file, SysOssExt ext1);

    /**
     * 上传 {@link File}，指定文件后缀
     *
     * @param ossId      对象存储主键
     * @param file       本地文件
     * @param fileSuffix 文件后缀（如 ".jpg"）
     * @param ext1       扩展信息
     * @return 上传结果
     */
    UploadResult uploadSuffix(Long ossId, File file, String fileSuffix, SysOssExt ext1);

    /**
     * 上传字节数组
     *
     * @param ossId        对象存储主键
     * @param originalName 原始文件名
     * @param data         文件字节数组
     * @param fileSuffix   文件后缀
     * @param contentType  内容类型（MIME）
     * @param ext1         扩展信息
     * @return 上传结果
     */
    UploadResult uploadSuffix(Long ossId, String originalName, byte[] data,
                              String fileSuffix, String contentType, SysOssExt ext1);

    /**
     * 上传输入流
     *
     * @param ossId        对象存储主键
     * @param originalName 原始文件名
     * @param inputStream  输入流
     * @param fileSuffix   文件后缀
     * @param length       文件长度
     * @param contentType  内容类型
     * @param ext1         扩展信息
     * @return 上传结果
     */
    UploadResult uploadSuffix(Long ossId, String originalName, InputStream inputStream,
                              String fileSuffix, Long length, String contentType, SysOssExt ext1);

    /**
     * 上传输入流（指定对象键）
     *
     * @param ossId        对象存储主键
     * @param originalName 原始文件名
     * @param fileSuffix   文件后缀
     * @param inputStream  输入流
     * @param key          存储对象键
     * @param length       文件长度
     * @param contentType  内容类型
     * @param ext1         扩展信息
     * @return 上传结果
     */
    UploadResult upload(Long ossId, String originalName, String fileSuffix,
                        InputStream inputStream, String key, Long length, String contentType, SysOssExt ext1);

    /**
     * 上传文件路径（指定对象键）
     *
     * @param ossId        对象存储主键
     * @param originalName 原始文件名
     * @param fileSuffix   文件后缀
     * @param filePath     本地文件路径
     * @param key          存储对象键
     * @param md5Digest    文件 MD5 校验值（可选）
     * @param contentType  内容类型
     * @param ext1         扩展信息
     * @return 上传结果
     */
    UploadResult upload(Long ossId, String originalName, String fileSuffix,
                        Path filePath, String key, String md5Digest, String contentType, SysOssExt ext1);

    // ========== 下载相关 ==========

    /**
     * 下载文件到输出流
     *
     * @param key      存储对象键
     * @param out      输出流
     * @param consumer 可选的回调，处理文件大小/进度
     * @throws OssException 下载失败抛出
     */
    void download(String key, OutputStream out, Consumer<Long> consumer);

    /**
     * 下载文件到本地临时路径
     *
     * @param key 存储对象键
     * @return 本地文件路径
     */
    Path downloadToPath(String key);

    /**
     * 下载文件并返回输入流
     *
     * @param key 存储对象键
     * @return 输入流
     * @throws IOException 下载失败抛出
     */
    InputStream downloadToStream(String key) throws IOException;

    // ========== 删除相关 ==========

    /**
     * 删除对象存储中的文件
     *
     * @param key 存储对象键
     */
    void delete(String key);

    // ========== URL 相关 ==========

    /**
     * 获取文件的私有访问 URL
     *
     * @param key         存储对象键
     * @param expiredTime 链接有效期
     * @return 私有 URL
     */
    String getPrivateUrl(String key, Duration expiredTime);

    /**
     * 获取临时上传 URL（预签名 PUT）
     *
     * @param key         存储对象键
     * @param expiredTime 链接有效期
     * @param contentType 内容类型
     * @return 临时上传 URL
     */
    String getTemporaryUploadUrl(String key, Duration expiredTime, String contentType);

}
