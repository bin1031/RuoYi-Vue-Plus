package org.dromara.common.core.utils.ip;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.resource.ClassPathResource;
import cn.hutool.core.util.ObjectUtil;
import com.maxmind.geoip2.DatabaseReader;
import com.maxmind.geoip2.exception.GeoIp2Exception;
import com.maxmind.geoip2.model.CityResponse;
import com.maxmind.geoip2.record.City;
import com.maxmind.geoip2.record.Country;
import com.maxmind.geoip2.record.Subdivision;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.file.FileUtils;
import org.lionsoul.ip2region.xdb.Searcher;

import java.io.File;
import java.io.IOException;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.Locale;

/**
 * 根据ip地址定位工具类，离线方式
 *
 * @author lishuyan
 */
@Slf4j
public class RegionUtils {

    private static final Searcher SEARCHER;
    private static final DatabaseReader reader;
    private static final String locale;

    static {
        //ipv4初始化
        String fileName4 = "/ip2region.xdb";
        File existFile4 = FileUtils.file(FileUtil.getTmpDir() + FileUtil.FILE_SEPARATOR + fileName4);
        if (!FileUtils.exist(existFile4)) {
            ClassPathResource fileStream = new ClassPathResource(fileName4);
            if (ObjectUtil.isEmpty(fileStream.getStream())) {
                throw new ServiceException("RegionUtils初始化失败，原因：IPv4地址库数据不存在！");
            }
            FileUtils.writeFromStream(fileStream.getStream(), existFile4);
        }

        String dbPath = existFile4.getPath();

        // 1、从 dbPath 加载整个 xdb 到内存。
        byte[] cBuff;
        try {
            cBuff = Searcher.loadContentFromFile(dbPath);
        } catch (Exception e) {
            throw new ServiceException("RegionUtils初始化失败，原因：从ip2region.xdb文件加载内容失败！" + e.getMessage());
        }
        // 2、使用上述的 cBuff 创建一个完全基于内存的查询对象。
        try {
            SEARCHER = Searcher.newWithBuffer(cBuff);
        } catch (Exception e) {
            throw new ServiceException("RegionUtils初始化失败，原因：" + e.getMessage());
        }

        //ipv6初始化
        //文件来源 https://download.db-ip.com/free/dbip-city-lite-2025-03.mmdb.gz (db-ip官方免费版本，中文支持不好)
        //文件来源 https://gitee.com/allen0769/GeoLite.mmdb.git
        String fileName6 = "/GeoLite2-City.mmdb";
        File existFile6 = FileUtils.file(FileUtil.getTmpDir() + FileUtil.FILE_SEPARATOR + fileName6);
        if (!FileUtils.exist(existFile6)) {
            ClassPathResource fileStream = new ClassPathResource(fileName6);
            if (ObjectUtil.isEmpty(fileStream.getStream())) {
                throw new ServiceException("RegionUtils初始化失败，原因：IP6地址库数据不存在！");
            }
            FileUtils.writeFromStream(fileStream.getStream(), existFile6);
        }
        try {
            reader = new DatabaseReader.Builder(existFile6).build();
        } catch (IOException e) {
            throw new ServiceException("RegionUtils初始化失败，原因：从GeoLite2-City.mmdb文件加载内容失败！" + e.getMessage());
        }
        locale = Locale.getDefault().toString().replace("_", "-");
    }

    /**
     * 根据IP地址离线获取城市
     */
    public static String getCityInfo(InetAddress ipAddress) {
        try {
            if (ipAddress.isSiteLocalAddress() || ipAddress.isLinkLocalAddress() || ipAddress.isLoopbackAddress()) {
                return "内网IP";
            }
            if (ipAddress instanceof Inet4Address) {
                return getCityInfoIpv4(ipAddress);
            } else if (ipAddress instanceof Inet6Address) {
                return getCityInfoIpv6(ipAddress);
            } else {
                return "未知";
            }
        } catch (Exception e) {
            log.error("IP地址 {} 离线获取城市异常 {}", ipAddress.getAddress(), e.getMessage());
            return "未知";
        }
    }

    /**
     * 根据IPV4地址离线获取城市
     */
    private static String getCityInfoIpv4(InetAddress ipAddress) throws Exception {
        String region = SEARCHER.search(ipAddress.getHostAddress());
        //中国|江苏省|南京市|电信
        return region.replace("0|", "").replace("|0", "");
    }

    /**
     * 根据IPV6地址离线获取城市
     */
    private static String getCityInfoIpv6(InetAddress ipAddress) throws IOException, GeoIp2Exception {
        CityResponse cityResponse = reader.city(ipAddress);
        Country country = cityResponse.getCountry();
        Subdivision subdivision = cityResponse.getMostSpecificSubdivision();
        City city = cityResponse.getCity();
        String countryStr = country.getNames().get(locale) != null ? country.getNames().get(locale) : country.getName();
        String subdivisionStr = subdivision.getNames().get(locale) != null ? subdivision.getNames().get(locale) : subdivision.getName();
        String cityStr = city.getNames().get(locale) != null ? city.getNames().get(locale) : city.getName();
        return countryStr + "|" + subdivisionStr + "|" + cityStr;
    }

}
