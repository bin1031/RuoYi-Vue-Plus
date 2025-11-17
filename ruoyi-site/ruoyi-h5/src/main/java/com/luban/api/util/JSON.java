package com.luban.api.util;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;
import java.util.Map;

/**
 * JSON 转换工具
 *
 * @author WeiHongBin
 */
@Slf4j
@Component
public class JSON {

    @Autowired
    private ObjectMapper objectMapper;

    public String toJSON(Object jsonObj) {
        try {
            return objectMapper.writeValueAsString(jsonObj);
        } catch (JsonProcessingException e) {
            log.error("JSON 转换异常 转换异常的数据类型: " + jsonObj.getClass().getName(), e);
        }
        return jsonObj.toString();
    }


    public Map toMap(String json) {
        try {
            return objectMapper.readValue(json, Map.class);
        } catch (IOException e) {
            log.error("JSON 转换异常", e);
        }
        return null;
    }

    public List<Map<String, String>> toListMapStr(String json) {
        try {
            return objectMapper.readValue(json, new TypeReference<List<Map<String, String>>>() {
            });
        } catch (IOException e) {
            log.error("JSON 转换异常", e);
        }
        return null;
    }


    public List<String> toListString(String json) {
        try {
            return objectMapper.readValue(json, new TypeReference<List<String>>() {
            });
        } catch (IOException e) {
            log.error("JSON 转换异常", e);
        }
        return null;
    }
    
    /**
     * 将IP地址字符串转换为数字形式
     * 
     * @param ipAddress IP地址字符串，如 "192.168.1.1"
     * @return IP地址的数字表示形式
     */
    public static Long ipToLong(String ipAddress) {
        if (ipAddress == null || ipAddress.isEmpty()) {
            return null;
        }
        
        try {
            InetAddress inetAddress = InetAddress.getByName(ipAddress);
            byte[] bytes = inetAddress.getAddress();
            
            if (bytes.length == 4) {
                // IPv4
                long result = 0;
                for (byte b : bytes) {
                    result = result << 8 | (b & 0xFF);
                }
                return result;
            } else {
                // IPv6 (简化处理)
                return new BigInteger(bytes).longValue();
            }
        } catch (UnknownHostException e) {
            log.error("IP地址转换异常: " + ipAddress, e);
            return null;
        }
    }
    
    /**
     * 将数字形式的IP地址转换为字符串
     * 
     * @param ipLong 数字形式的IP地址
     * @return IP地址字符串
     */
    public static String longToIp(Long ipLong) {
        if (ipLong == null) {
            return null;
        }
        
        try {
            byte[] bytes = new byte[4];
            bytes[0] = (byte) ((ipLong >> 24) & 0xFF);
            bytes[1] = (byte) ((ipLong >> 16) & 0xFF);
            bytes[2] = (byte) ((ipLong >> 8) & 0xFF);
            bytes[3] = (byte) (ipLong & 0xFF);
            
            InetAddress inetAddress = InetAddress.getByAddress(bytes);
            return inetAddress.getHostAddress();
        } catch (UnknownHostException e) {
            log.error("IP地址转换异常: " + ipLong, e);
            return null;
        }
    }
}