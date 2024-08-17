package org.dromara.web.domain.bo;

import com.alibaba.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import org.dromara.web.domain.EqUserConfig;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 用户配置业务对象 eq_user_config
 *
 * @author zzc
 * @date 2024-07-19
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = EqUserConfig.class, reverseConvertGenerate = false)
public class EqUserConfigBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long configId;

    /**
     * 用户ID
     */
    @NotNull(message = "用户ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long userId;

    /**
     * 时区类型
     */
    @NotNull(message = "时区类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String timezoneType;

    /**
     * 时区id(UTC+8:00)
     */
    @NotNull(message = "时区id(UTC+8:00)不能为空", groups = { AddGroup.class, EditGroup.class })
    private String zoneId;

    /**
     * 时间格式
     */
//    @NotNull(message = "时间格式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String timeFormat;

    /**
     * 语言种类
     */
    @NotNull(message = "语言种类不能为空", groups = { AddGroup.class, EditGroup.class })
    private String languageType;


}
