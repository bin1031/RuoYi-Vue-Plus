package com.luban.api.mongo.entity;

import com.luban.api.vo.H5ProjectContentVO;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * H5项目内容实体类 (存储在MongoDB中)
 *
 * @author your-name
 */
@Data
@Document(collection = "h5_project_content")
public class H5ProjectContent {

    /**
     * 主键ID，与MySQL中H5Project的ID对应
     */
    @Id
    private Long id;

    /**
     * 内容
     */
    private H5ProjectContentVO content;

    /**
     * 创建时间戳
     */
    private Long createTime;

    /**
     * 更新时间戳
     */
    private Long updateTime;

}