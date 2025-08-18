package org.dromara.common.oss.utils;

import org.dromara.common.core.constant.Constants;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.oss.constant.OssConstant;
import org.dromara.common.oss.properties.OssProperties;
import software.amazon.awssdk.regions.Region;

/**
 * Storage 工具类
 * <p>
 * 提供一些和路径、URL、协议、桶权限相关的通用方法
 *
 * @author AprilWind
 */
public class StorageUtils {

    /**
     * 获取是否使用 HTTPS 的协议头
     *
     * @param properties Oss 配置
     * @return "https://" 或 "http://"
     */
    public static String getIsHttps(OssProperties properties) {
        return OssConstant.IS_HTTPS.equals(properties.getIsHttps()) ? Constants.HTTPS : Constants.HTTP;
    }

    /**
     * 获取完整终端点 URL
     *
     * @param properties Oss 配置
     * @return 终端点 URL
     */
    public static String getEndpoint(OssProperties properties) {
        String header = getIsHttps(properties);
        return header + properties.getEndpoint();
    }

    /**
     * 获取完整域名 URL（优先域名，其次 endpoint）
     *
     * @param properties Oss 配置
     * @return URL 字符串
     */
    public static String getDomain(OssProperties properties) {
        // 从配置中获取域名、终端点、是否使用 HTTPS 等信息
        String domain = properties.getDomain();
        String endpoint = properties.getEndpoint();
        String header = getIsHttps(properties);

        // 如果是云服务商，直接返回域名或终端点
        if (StringUtils.containsAny(endpoint, OssConstant.CLOUD_SERVICE)) {
            return StringUtils.isNotEmpty(domain) ? header + domain : header + endpoint;
        }

        // 如果是 MinIO，处理域名并返回
        if (StringUtils.isNotEmpty(domain)) {
            return domain.startsWith(Constants.HTTPS) || domain.startsWith(Constants.HTTP) ? domain : header + domain;
        }

        // 返回终端点
        return header + endpoint;
    }

    /**
     * 获取访问 URL
     *
     * @param properties Oss 配置
     * @return URL
     */
    public static String getUrl(OssProperties properties) {
        String domain = properties.getDomain();
        String endpoint = properties.getEndpoint();
        String header = getIsHttps(properties);

        if (StringUtils.containsAny(endpoint, OssConstant.CLOUD_SERVICE)) {
            return header + (StringUtils.isNotEmpty(domain) ? domain : properties.getBucketName() + "." + endpoint);
        }

        if (StringUtils.isNotEmpty(domain)) {
            return (domain.startsWith(Constants.HTTPS) || domain.startsWith(Constants.HTTP)) ?
                domain + "/" + properties.getBucketName() :
                header + domain + "/" + properties.getBucketName();
        }

        return header + endpoint + "/" + properties.getBucketName();
    }

    /**
     * 根据 prefix + suffix 构造唯一文件路径
     *
     * @param prefix 前缀
     * @param suffix 后缀
     * @return 文件路径
     */
    public static String getPath(String prefix, String suffix) {
        String uuid = java.util.UUID.randomUUID().toString().replace("-", "");
        String datePath = org.dromara.common.core.utils.DateUtils.datePath();
        String path = (prefix != null && !prefix.isEmpty()) ? prefix + "/" + datePath + "/" + uuid : datePath + "/" + uuid;
        return path + suffix;
    }

    /**
     * 移除 URL 的基础路径，得到相对路径
     *
     * @param url        完整 URL
     * @param properties Oss 配置
     * @return 相对路径
     */
    public static String removeBaseUrl(String url, OssProperties properties) {
        return url.replace(getUrl(properties) + "/", "");
    }

    /**
     * 根据传入的 region 参数返回相应的 AWS 区域
     * 如果 region 参数非空，使用 Region.of 方法创建并返回对应的 AWS 区域对象
     * 如果 region 参数为空，返回一个默认的 AWS 区域（例如，us-east-1），作为广泛支持的区域
     *
     * @return 对应的 AWS 区域对象，或者默认的广泛支持的区域（us-east-1）
     */
    public static Region of(OssProperties properties) {
        //AWS 区域字符串
        String region = properties.getRegion();
        // 如果 region 参数非空，使用 Region.of 方法创建对应的 AWS 区域对象，否则返回默认区域
        return StringUtils.isNotEmpty(region) ? Region.of(region) : Region.US_EAST_1;
    }

}
