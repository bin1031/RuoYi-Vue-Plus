package org.dromara.common.redis.utils;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.utils.DateUtils;
import org.dromara.common.core.utils.SpringUtils;
import org.dromara.common.core.utils.StringUtils;
import org.redisson.api.RIdGenerator;
import org.redisson.api.RedissonClient;

import java.time.Duration;

/**
 * 发号器工具类
 *
 * @author 秋辞未寒
 * @date 2024-12-10
 */
@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class SequenceUtils {

    /**
     * 默认初始值
     */
    public static final Long DEFAULT_INIT_VALUE = 1L;

    /**
     * 默认步长
     */
    public static final Long DEFAULT_STEP_VALUE = 1L;

    /**
     * 默认过期时间-天
     */
    public static final Duration DEFAULT_EXPIRE_DAY = Duration.ofDays(1);

    /**
     * 默认过期时间-分钟
     */
    public static final Duration DEFAULT_EXPIRE_MINUTE = Duration.ofMinutes(1);

    /**
     * 默认前缀
     */
    public static final String DEFAULT_PREFIX = "SEQ:";

    /**
     * 获取Redisson客户端实例
     */
    private static final RedissonClient REDISSON_CLIENT = SpringUtils.getBean(RedissonClient.class);

    /**
     * 获取 Redisson ID生成器（仅初始化一次）
     *
     * @param key        业务key
     * @param expireTime 过期时间
     * @param initValue  ID初始值
     * @param stepValue  ID步长
     * @return ID生成器
     */
    private static RIdGenerator getIdGenerator(String key, Duration expireTime, Long initValue, Long stepValue) {
        if (StringUtils.isBlank(key)) {
            throw new IllegalArgumentException("key 不能为空");
        }
        initValue = (initValue == null || initValue <= 0) ? DEFAULT_INIT_VALUE : initValue;
        stepValue = (stepValue == null || stepValue <= 0) ? DEFAULT_STEP_VALUE : stepValue;

        RIdGenerator idGenerator = REDISSON_CLIENT.getIdGenerator(key);
        try {
            // 初始化成功后设置过期时间，避免多线程反复设置
            if (idGenerator.tryInit(initValue, stepValue)) {
                idGenerator.expire(expireTime);
            }
        } catch (Exception e) {
            log.error("ID生成器初始化失败: key={}, initValue={}, stepValue={}", key, initValue, stepValue, e);
            throw e;
        }
        return idGenerator;
    }

    /**
     * 构建标准的业务 key：加上默认前缀
     */
    private static String generateKey(String prefix, String suffix) {
        return StringUtils.format("{}{}{}", DEFAULT_PREFIX, StringUtils.blankToDefault(prefix, ""), suffix);
    }

    /**
     * 获取指定业务key的唯一id
     *
     * @param key        业务key
     * @param expireTime 过期时间
     * @param initValue  ID初始值
     * @param stepValue  ID步长
     * @return 唯一id
     */
    public static long nextId(String key, Duration expireTime, Long initValue, Long stepValue) {
        return getIdGenerator(key, expireTime, initValue, stepValue).nextId();
    }

    /**
     * 获取指定业务key的唯一id字符串
     *
     * @param key        业务key
     * @param expireTime 过期时间
     * @param initValue  ID初始值
     * @param stepValue  ID步长
     * @return 唯一id
     */
    public static String nextIdStr(String key, Duration expireTime, Long initValue, Long stepValue) {
        return String.valueOf(nextId(key, expireTime, initValue, stepValue));
    }

    /**
     * 获取指定业务key的唯一id (ID初始值=1,ID步长=1)
     *
     * @param key        业务key
     * @param expireTime 过期时间
     * @return 唯一id
     */
    public static long nextId(String key, Duration expireTime) {
        return getIdGenerator(key, expireTime, DEFAULT_INIT_VALUE, DEFAULT_STEP_VALUE).nextId();
    }

    /**
     * 获取指定业务key的唯一id字符串 (ID初始值=1,ID步长=1)
     *
     * @param key        业务key
     * @param expireTime 过期时间
     * @return 唯一id
     */
    public static String nextIdStr(String key, Duration expireTime) {
        return String.valueOf(nextId(key, expireTime));
    }

    /**
     * 获取指定业务key的唯一id字符串 (ID初始值=1,ID步长=1)，不足位数自动补零
     *
     * @param key        业务key
     * @param expireTime 过期时间
     * @param width      位数，不足左补0
     * @return 补零后的唯一id字符串
     */
    public static String nextPaddedIdStr(String key, Duration expireTime, Integer width) {
        return StringUtils.leftPad(nextIdStr(key, expireTime), width, '0');
    }

    /**
     * 获取 yyyyMMdd 开头的唯一id
     *
     * @return 唯一id
     */
    public static String nextIdDate() {
        return nextIdDate("");
    }

    /**
     * 获取 prefix + yyyyMMdd 开头的唯一id
     *
     * @param prefix 业务前缀
     * @return 唯一id
     */
    public static String nextIdDate(String prefix) {
        String key = generateKey(prefix, DateUtils.getCurrentDate());
        return key + nextId(key, DEFAULT_EXPIRE_DAY);
    }

    /**
     * 获取 yyyyMMddHHmmss 开头的唯一id
     *
     * @return 唯一id
     */
    public static String nextIdDateTime() {
        return nextIdDateTime("");
    }

    /**
     * 获取 prefix + yyyyMMddHHmmss 开头的唯一id
     *
     * @param prefix 业务前缀
     * @return 唯一id
     */
    public static String nextIdDateTime(String prefix) {
        String key = generateKey(prefix, DateUtils.dateTimeNow());
        return key + nextId(key, DEFAULT_EXPIRE_MINUTE);
    }

}
