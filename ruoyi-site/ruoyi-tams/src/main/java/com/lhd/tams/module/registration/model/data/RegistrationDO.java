package com.lhd.tams.module.registration.model.data;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("t_registration")
public class RegistrationDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 学员
     */
    private Long studentId;
    private String studentName;
    private String studentPhone;

    /**
     * 课程
     */
    private Long courseId;
    private String courseName;
    /**
     * 课程时长，单位分钟
     */
    private Integer duration;
    /**
     * 课时
     */
    private Double lesson;
    /**
     * 上课时间
     */
    private LocalDateTime classTime;
    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 停启用状态
     */
    private Integer enableState;

}
