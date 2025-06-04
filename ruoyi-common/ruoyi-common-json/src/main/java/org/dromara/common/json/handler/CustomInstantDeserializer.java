package org.dromara.common.json.handler;

import cn.hutool.core.util.StrUtil;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;

import java.io.IOException;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * 自定义 Instant 类型反序列化处理器（支持多种格式）
 *
 * @author AprilWind
 */
public class CustomInstantDeserializer extends JsonDeserializer<Instant> {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * 反序列化逻辑：将字符串转换为 Date 对象
     *
     * @param p    JSON 解析器，用于获取字符串值
     * @param ctxt 上下文环境（可用于获取更多配置）
     * @return 转换后的 Instant 对象，若为空字符串返回 null
     * @throws IOException,DateTimeParseException 当字符串格式非法或转换失败时抛出
     */
    @Override
    public Instant deserialize(JsonParser p, DeserializationContext ctxt) throws IOException,DateTimeParseException {
        String text = p.getText();
        if(StrUtil.isBlank(text)){
            return null;
        }
        LocalDateTime ldt = LocalDateTime.parse(text, FORMATTER);
        return ldt.atZone(ZoneId.systemDefault()).toInstant();
    }
}
