package com.luban.api.mongo.dao;

import com.luban.api.mongo.entity.FormData;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

/**
 * 表单数据 Repository
 *
 * @author lizhw
 */
public interface FormDataRepository extends MongoRepository<FormData, Long> {

    /**
     * 根据模板表单ID查询表单数据列表
     *
     * @param templateFormId 模板表单ID
     * @return 表单数据列表
     */
    List<FormData> findByTemplateFormId(Long templateFormId);

    /**
     * 根据表单ID查询表单数据列表
     *
     * @param formId 表单ID
     * @return 表单数据列表
     */
    List<FormData> findByFormId(String formId);
}
