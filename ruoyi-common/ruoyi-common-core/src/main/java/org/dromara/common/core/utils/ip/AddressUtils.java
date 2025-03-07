package org.dromara.common.core.utils.ip;

import cn.hutool.http.HtmlUtil;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.utils.StringUtils;

import java.net.InetAddress;
import java.net.UnknownHostException;

/**
 * 获取地址类
 *
 * @author Lion Li
 */
@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class AddressUtils {

    // 未知地址
    public static final String UNKNOWN = "未知";

    public static String getRealAddressByIP(String ip) {
        if (StringUtils.isBlank(ip)) {
            return UNKNOWN;
        }
        ip = HtmlUtil.cleanHtmlTag(ip).trim();
        try {
            InetAddress ipAddress = InetAddress.getByName(ip);
            return RegionUtils.getCityInfo(ipAddress);
        } catch (UnknownHostException e) {
            log.error("IP地址离线获取城市异常 {}", ip);
            return UNKNOWN;
        }
    }
}
