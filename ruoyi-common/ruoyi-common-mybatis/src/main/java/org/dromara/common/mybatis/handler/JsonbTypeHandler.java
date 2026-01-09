package org.dromara.common.mybatis.handler;

import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.type.JdbcType;
import org.apache.ibatis.type.MappedTypes;
import org.dromara.common.mybatis.helper.DataBaseHelper;

import java.lang.reflect.Method;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * 通用 JSON/JSONB 字段处理器
 */
@Slf4j
@MappedTypes({Object.class})
public class JsonbTypeHandler extends JacksonTypeHandler {
    // PGobject 的类全名
    private static final String PG_OBJECT_CLASS_NAME = "org.postgresql.util.PGobject";

    public JsonbTypeHandler() {
        super(Object.class);
    }

    public JsonbTypeHandler(Class<?> type) {
        super(type);
    }

    /**
     * 写库：Java 对象 → JSON 字符串 → 数据库（PostgreSQL 使用 PGobject）
     */
    @Override
    public void setNonNullParameter(PreparedStatement ps, int i, Object parameter, JdbcType jdbcType) throws SQLException {
        // 1. 利用父类转 JSON 字符串
        String json = super.toJson(parameter);

        // 2. 检查是否为 PostgreSQL
        if (DataBaseHelper.getDataBaseType().isPostgreSql()) {
            // 3. 尝试使用反射处理 PGobject
            boolean success = setPgObjectByReflection(ps, i, json);
            // 4. 如果反射失败（比如驱动版本不对），降级为 setString
            if (!success) {
                ps.setString(i, json);
            }
        } else {
            // MySQL 或其他数据库
            ps.setString(i, json);
        }
    }

    /**
     * 反射设置 PGobject
     * <p>
     * 使用 catch (Exception) 兜底，确保：
     * 1. 缺少 PostgreSQL 驱动时 -> 降级
     * 2. setObject 抛 SQLException 时 -> 降级
     * 3. 反射调用失败时 -> 降级
     */
    private boolean setPgObjectByReflection(PreparedStatement ps, int i, String json) {
        try {
            // 1. 加载类
            Class<?> pgObjectClass = Class.forName(PG_OBJECT_CLASS_NAME);

            // 2. 实例化
            Object pgObject = pgObjectClass.getDeclaredConstructor().newInstance();

            // 3. setType
            Method setTypeMethod = pgObjectClass.getMethod("setType", String.class);
            setTypeMethod.invoke(pgObject, "jsonb");

            // 4. setValue
            Method setValueMethod = pgObjectClass.getMethod("setValue", String.class);
            setValueMethod.invoke(pgObject, json);

            // 5. setObject (这里会抛 SQLException)
            ps.setObject(i, pgObject);

            return true; // 成功

        } catch (ClassNotFoundException e) {
            // 没有驱动，是正常现象（如 MySQL 环境），吞掉异常
            log.warn("PostgreSQL PGobject reflection failed, because PostgreSQL driver is missing. Error: {}", e.getMessage(), e);
            return false;
        } catch (Exception e) {
            // 重点：捕获所有异常，包括 SQLException, InvocationTargetException 等
            // 如果 PG 处理失败，我们允许降级为 String 处理，保证业务不中断
            // 生产环境建议加一行日志，方便排查为什么 PG 处理失败了
             log.warn("PostgreSQL PGobject reflection failed, fallback to String. Error: {}", e.getMessage(), e);
            return false;
        }
    }
}
