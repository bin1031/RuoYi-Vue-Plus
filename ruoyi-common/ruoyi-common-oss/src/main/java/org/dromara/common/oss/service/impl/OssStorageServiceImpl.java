package org.dromara.common.oss.service.impl;

import cn.hutool.core.io.IoUtil;
import cn.hutool.core.io.file.FileNameUtil;
import cn.hutool.core.util.ObjectUtil;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.utils.SpringUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.core.utils.file.FileUtils;
import org.dromara.common.oss.constant.OssConstant;
import org.dromara.common.oss.core.WriteOutSubscriber;
import org.dromara.common.oss.entity.SysOssExt;
import org.dromara.common.oss.entity.UploadResult;
import org.dromara.common.oss.enums.AccessPolicyType;
import org.dromara.common.oss.exception.OssException;
import org.dromara.common.oss.handler.OssUploadEventHandler;
import org.dromara.common.oss.properties.OssProperties;
import org.dromara.common.oss.service.StorageService;
import org.dromara.common.oss.utils.StorageUtils;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.core.async.AsyncResponseTransformer;
import software.amazon.awssdk.core.async.BlockingInputStreamAsyncRequestBody;
import software.amazon.awssdk.core.async.ResponsePublisher;
import software.amazon.awssdk.http.nio.netty.NettyNioAsyncHttpClient;
import software.amazon.awssdk.services.s3.S3AsyncClient;
import software.amazon.awssdk.services.s3.S3Configuration;
import software.amazon.awssdk.services.s3.model.GetObjectResponse;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;
import software.amazon.awssdk.transfer.s3.S3TransferManager;
import software.amazon.awssdk.transfer.s3.model.*;
import software.amazon.awssdk.transfer.s3.progress.LoggingTransferListener;

import java.io.*;
import java.net.URI;
import java.net.URL;
import java.nio.channels.Channels;
import java.nio.channels.WritableByteChannel;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Optional;
import java.util.function.Consumer;

/**
 * S3 存储协议 所有兼容S3协议的云厂商均支持
 * 阿里云 腾讯云 七牛云 minio
 *
 * @author AprilWind
 */
@Slf4j
public class OssStorageServiceImpl implements StorageService {

    /**
     * 服务商
     */
    private final String configKey;

    /**
     * 配置属性
     */
    private final OssProperties properties;

    /**
     * Amazon S3 异步客户端
     */
    private final S3AsyncClient client;

    /**
     * 用于管理 S3 数据传输的高级工具
     */
    private final S3TransferManager transferManager;

    /**
     * AWS S3 预签名 URL 的生成器
     */
    private final S3Presigner presigner;

    /**
     * 构造方法
     *
     * @param configKey     配置键
     * @param ossProperties Oss配置属性
     */
    public OssStorageServiceImpl(String configKey, OssProperties ossProperties) {
        this.configKey = configKey;
        this.properties = ossProperties;
        try {
            // 创建 AWS 认证信息
            StaticCredentialsProvider credentialsProvider = StaticCredentialsProvider.create(
                AwsBasicCredentials.create(properties.getAccessKey(), properties.getSecretKey()));

            // MinIO 使用 HTTPS 限制使用域名访问，站点填域名。需要启用路径样式访问
            boolean isStyle = !StringUtils.containsAny(properties.getEndpoint(), OssConstant.CLOUD_SERVICE);

            // 创建AWS基于 Netty 的 S3 客户端
            this.client = S3AsyncClient.builder()
                .credentialsProvider(credentialsProvider)
                .endpointOverride(URI.create(StorageUtils.getEndpoint(properties)))
                .region(StorageUtils.of(properties))
                .forcePathStyle(isStyle)
                .httpClient(NettyNioAsyncHttpClient.builder()
                    .connectionTimeout(Duration.ofSeconds(60)).build())
                .build();

            //AWS基于 CRT 的 S3 AsyncClient 实例用作 S3 传输管理器的底层客户端
            this.transferManager = S3TransferManager.builder().s3Client(this.client).build();

            // 创建 S3 配置对象
            S3Configuration config = S3Configuration.builder().chunkedEncodingEnabled(false)
                .pathStyleAccessEnabled(isStyle).build();

            // 创建 预签名 URL 的生成器 实例，用于生成 S3 预签名 URL
            this.presigner = S3Presigner.builder()
                .region(StorageUtils.of(properties))
                .credentialsProvider(credentialsProvider)
                .endpointOverride(URI.create(StorageUtils.getDomain(properties)))
                .serviceConfiguration(config)
                .build();

        } catch (Exception e) {
            if (e instanceof OssException) {
                throw e;
            }
            throw new OssException("配置错误! 请检查系统配置:[" + e.getMessage() + "]");
        }
    }

    /**
     * 服务商
     */
    @Override
    public String getConfigKey() {
        return configKey;
    }

    /**
     * 获取当前桶权限类型
     *
     * @return 当前桶权限类型code
     */
    @Override
    public AccessPolicyType getAccessPolicy() {
        return AccessPolicyType.getByType(properties.getAccessPolicy());
    }

    /**
     * 检查配置是否相同
     */
    @Override
    public boolean checkPropertiesSame(OssProperties properties) {
        return ObjectUtil.equal(this.properties, properties);
    }

    /**
     * 上传 {@link MultipartFile} 到对象存储服务
     *
     * @param ossId 对象存储主键
     * @param file  要上传的 MultipartFile 对象
     * @param ext1  扩展信息
     * @return 上传结果，包含 URL、ossId、文件名、ETag 等
     * @throws IOException 读取文件失败
     */
    @Override
    public UploadResult upload(Long ossId, MultipartFile file, SysOssExt ext1) throws IOException {
        String originalName = file.getOriginalFilename();
        String fileSuffix = "." + FileNameUtil.extName(originalName);
        return uploadSuffix(ossId, originalName, file.getBytes(), fileSuffix, file.getContentType(), ext1);
    }

    /**
     * 上传 {@link File} 到对象存储服务
     *
     * @param ossId 对象存储主键
     * @param file  要上传的本地文件
     * @param ext1  扩展信息
     * @return 上传结果
     */
    @Override
    public UploadResult upload(Long ossId, File file, SysOssExt ext1) {
        return uploadSuffix(ossId, file, "." + FileNameUtil.getSuffix(file), ext1);
    }

    /**
     * 上传 {@link File}，指定文件后缀
     *
     * @param ossId      对象存储主键
     * @param file       本地文件
     * @param fileSuffix 文件后缀
     * @param ext1       扩展信息
     * @return 上传结果
     */
    @Override
    public UploadResult uploadSuffix(Long ossId, File file, String fileSuffix, SysOssExt ext1) {
        return upload(ossId, file.getName(), fileSuffix,
            file.toPath(), StorageUtils.getPath(properties.getPrefix(), fileSuffix),
            null, FileUtils.getMimeType(fileSuffix), ext1);
    }

    /**
     * 上传字节数组
     *
     * @param ossId        对象存储主键
     * @param originalName 原始文件名
     * @param data         文件字节数组
     * @param fileSuffix   文件后缀
     * @param contentType  内容类型
     * @param ext1         扩展信息
     * @return 上传结果
     */
    @Override
    public UploadResult uploadSuffix(Long ossId, String originalName, byte[] data,
                                     String fileSuffix, String contentType, SysOssExt ext1) {
        return upload(ossId, originalName, fileSuffix,
            new ByteArrayInputStream(data), StorageUtils.getPath(properties.getPrefix(), fileSuffix),
            (long) data.length, contentType, ext1);
    }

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
    @Override
    public UploadResult uploadSuffix(Long ossId, String originalName, InputStream inputStream,
                                     String fileSuffix, Long length, String contentType, SysOssExt ext1) {
        return upload(ossId, originalName, fileSuffix,
            inputStream, StorageUtils.getPath(properties.getPrefix(), fileSuffix),
            length, contentType, ext1);
    }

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
    @Override
    public UploadResult upload(Long ossId, String originalName, String fileSuffix,
                               InputStream inputStream, String key, Long length, String contentType, SysOssExt ext1) {
        try {
            if (!(inputStream instanceof ByteArrayInputStream)) {
                inputStream = new ByteArrayInputStream(IoUtil.readBytes(inputStream));
            }

            // 构建异步请求体
            BlockingInputStreamAsyncRequestBody body = BlockingInputStreamAsyncRequestBody.builder()
                .contentLength(length)
                .subscribeTimeout(Duration.ofSeconds(120))
                .build();

            // 发起上传
            Upload upload = transferManager.upload(
                x -> x.requestBody(body).addTransferListener(LoggingTransferListener.create())
                    .putObjectRequest(y -> y.bucket(properties.getBucketName())
                        .key(key)
                        .contentType(contentType)
                        //.acl(getAccessPolicy().getObjectCannedACL()) // 按需开启 ACL
                        .build())
                    .build());

            // 写入数据流
            body.writeInputStream(inputStream);

            // 等待上传完成
            CompletedUpload uploadResult = upload.completionFuture().join();

            // 构建上传结果
            UploadResult result = UploadResult.builder()
                .ossId(ossId)
                .url(StorageUtils.getUrl(properties) + StringUtils.SLASH + key)
                .filename(key)
                .originalName(originalName)
                .fileSuffix(fileSuffix)
                .eTag(uploadResult.response().eTag())
                .build();

            // 如果扩展信息为空，自动创建一个
            if (ObjectUtil.isNull(ext1)) {
                ext1 = new SysOssExt();
            }

            // 文件大小为空时自动填充
            if (ObjectUtil.isNull(ext1.getFileSize())) {
                ext1.setFileSize(length);
            }

            // 文件类型为空时自动填充
            if (StringUtils.isEmpty(ext1.getContentType())) {
                ext1.setContentType(contentType);
            }

            SpringUtils.getBean(OssUploadEventHandler.class).uploadHandler(getConfigKey(), result, ext1);

            return result;
        } catch (Exception e) {
            throw new OssException("ossId=" + ossId + " 上传失败: " + e.getMessage());
        }
    }

    /**
     * 上传文件路径（指定对象键）
     *
     * @param ossId        对象存储主键
     * @param originalName 原始文件名
     * @param fileSuffix   文件后缀
     * @param filePath     本地文件路径
     * @param key          对象键
     * @param md5Digest    文件 MD5 值（可选）
     * @param contentType  内容类型
     * @param ext1         扩展信息
     * @return 上传结果
     */
    @Override
    public UploadResult upload(Long ossId, String originalName, String fileSuffix,
                               Path filePath, String key, String md5Digest, String contentType, SysOssExt ext1) {
        try {
            // 构建上传请求
            FileUpload fileUpload = transferManager.uploadFile(
                x -> x.putObjectRequest(y -> y.bucket(properties.getBucketName())
                        .key(key)
                        .contentMD5(StringUtils.isNotEmpty(md5Digest) ? md5Digest : null)
                        .contentType(contentType)
                        //.acl(getAccessPolicy().getObjectCannedACL())
                        .build())
                    .addTransferListener(LoggingTransferListener.create())
                    .source(filePath).build());

            CompletedFileUpload uploadResult = fileUpload.completionFuture().join();

            // 构建上传结果
            UploadResult result = UploadResult.builder()
                .ossId(ossId)
                .url(StorageUtils.getUrl(properties) + StringUtils.SLASH + key)
                .filename(key)
                .originalName(originalName)
                .fileSuffix(fileSuffix)
                .eTag(uploadResult.response().eTag())
                .build();

            // 如果扩展信息为空，自动创建一个
            if (ObjectUtil.isNull(ext1)) {
                ext1 = new SysOssExt();
            }

            // 文件大小为空时自动填充
            if (ObjectUtil.isNull(ext1.getFileSize())) {
                ext1.setFileSize(Files.size(filePath));
            }

            // 文件类型为空时自动填充
            if (StringUtils.isEmpty(ext1.getContentType())) {
                ext1.setContentType(contentType);
            }

            // MD5 为空时自动填充
            if (StringUtils.isEmpty(ext1.getMd5())) {
                ext1.setMd5(md5Digest);
            }

            SpringUtils.getBean(OssUploadEventHandler.class)
                .uploadHandler(getConfigKey(), result, ext1);

            return result;
        } catch (Exception e) {
            throw new OssException("ossId=" + ossId + " 文件路径上传失败: " + e.getMessage());
        } finally {
            // 清理临时文件
            FileUtils.del(filePath);
        }
    }

    /**
     * 下载对象存储中的文件到指定输出流
     *
     * @param key      文件对象键
     * @param out      输出流
     * @param consumer 自定义逻辑处理文件大小或进度（可选）
     * @throws OssException 下载失败时抛出自定义异常
     */
    @Override
    public void download(String key, OutputStream out, Consumer<Long> consumer) {
        try {
            this.download(key, consumer).writeTo(out);
        } catch (Exception e) {
            throw new OssException("文件下载失败，错误信息:[" + e.getMessage() + "]");
        }
    }

    /**
     * 下载对象存储中的文件到本地临时路径
     *
     * @param key 文件对象键
     * @return 返回下载后的本地文件路径
     * @throws OssException 下载失败时抛出自定义异常
     */
    @Override
    public Path downloadToPath(String key) {
        try {
            Path tempFilePath = FileUtils.createTempFile().toPath();
            log.info("开始下载对象存储文件 key={}", key);

            FileDownload downloadFile = transferManager.downloadFile(
                x -> x.getObjectRequest(
                        y -> y.bucket(properties.getBucketName())
                            .key(StorageUtils.removeBaseUrl(key, properties))
                            .build())
                    .addTransferListener(LoggingTransferListener.create())
                    .destination(tempFilePath)
                    .build());

            downloadFile.completionFuture().join();
            log.info("下载完成，临时文件路径={}", tempFilePath);
            return tempFilePath;
        } catch (Exception e) {
            throw new OssException("下载文件失败，请检查配置信息: [" + e.getMessage() + "]");
        }
    }

    /**
     * 下载对象存储中的文件并返回输入流
     *
     * @param key 文件对象键
     * @return 返回文件内容的输入流
     * @throws OssException 下载失败时抛出自定义异常
     */
    @Override
    public InputStream downloadToStream(String key) {
        Path tempFilePath = downloadToPath(key);
        try {
            // 返回的输入流关闭时可删除临时文件
            return new FilterInputStream(Files.newInputStream(tempFilePath)) {
                @Override
                public void close() throws IOException {
                    super.close();
                    FileUtils.del(tempFilePath);
                }
            };
        } catch (IOException e) {
            throw new OssException("获取文件输入流失败: [" + e.getMessage() + "]");
        }
    }

    /**
     * 删除对象存储中指定路径的文件
     *
     * @param path 文件路径或对象键
     * @throws OssException 删除失败时抛出自定义异常
     */
    @Override
    public void delete(String path) {
        try {
            client.deleteObject(
                x -> x.bucket(properties.getBucketName())
                    .key(StorageUtils.removeBaseUrl(path, properties))
                    .build());
        } catch (Exception e) {
            throw new OssException("删除文件失败，请检查配置信息:[" + e.getMessage() + "]");
        }
    }

    /**
     * 获取私有URL链接
     *
     * @param key         文件对象键
     * @param expiredTime 链接授权到期时间
     */
    @Override
    public String getPrivateUrl(String key, Duration expiredTime) {
        // 使用 AWS S3 预签名 URL 的生成器 获取对象的预签名 URL
        URL url = presigner.presignGetObject(
                x -> x.signatureDuration(expiredTime)
                    .getObjectRequest(
                        y -> y.bucket(properties.getBucketName())
                            .key(key)
                            .build())
                    .build())
            .url();
        return url.toString();
    }

    /**
     * 获取对象的临时上传 URL（预签名 PUT URL）
     * <p>
     * 前端可以使用该 URL 直接上传文件到 OSS，无需经过后端中转。
     *
     * @param key         文件对象键
     * @param expiredTime 链接有效期
     * @param contentType 上传文件的 MIME 类型，例如 "image/png"
     * @return 预签名上传 URL
     */
    @Override
    public String getTemporaryUploadUrl(String key, Duration expiredTime, String contentType) {
        URL url = presigner.presignPutObject(
                x -> x.signatureDuration(expiredTime)
                    .putObjectRequest(y -> y.bucket(properties.getBucketName())
                        .key(key)
                        .contentType(contentType)
                        .build())
                    .build())
            .url();
        return url.toString();
    }

    /**
     * 下载文件从 Amazon S3 到 输出流
     *
     * @param key                   文件在 Amazon S3 中的对象键
     * @param contentLengthConsumer 文件大小消费者函数
     * @return 写出订阅器
     * @throws OssException 如果下载失败，抛出自定义异常
     */
    private WriteOutSubscriber<OutputStream> download(String key, Consumer<Long> contentLengthConsumer) {
        try {
            // 构建下载请求
            DownloadRequest<ResponsePublisher<GetObjectResponse>> publisherDownloadRequest = DownloadRequest.builder()
                // 文件对象
                .getObjectRequest(y -> y.bucket(properties.getBucketName())
                    .key(key)
                    .build())
                .addTransferListener(LoggingTransferListener.create())
                // 使用发布订阅转换器
                .responseTransformer(AsyncResponseTransformer.toPublisher())
                .build();

            // 使用 S3TransferManager 下载文件
            Download<ResponsePublisher<GetObjectResponse>> publisherDownload = transferManager.download(publisherDownloadRequest);
            // 获取下载发布订阅转换器
            ResponsePublisher<GetObjectResponse> publisher = publisherDownload.completionFuture().join().result();
            // 执行文件大小消费者函数
            Optional.ofNullable(contentLengthConsumer)
                .ifPresent(lengthConsumer -> lengthConsumer.accept(publisher.response().contentLength()));

            // 构建写出订阅器对象
            return out -> {
                // 创建可写入的字节通道
                try (WritableByteChannel channel = Channels.newChannel(out)) {
                    // 订阅数据
                    publisher.subscribe(byteBuffer -> {
                        while (byteBuffer.hasRemaining()) {
                            try {
                                channel.write(byteBuffer);
                            } catch (IOException e) {
                                throw new RuntimeException(e);
                            }
                        }
                    }).join();
                }
            };
        } catch (Exception e) {
            throw new OssException("文件下载失败，错误信息:[" + e.getMessage() + "]");
        }
    }

}
