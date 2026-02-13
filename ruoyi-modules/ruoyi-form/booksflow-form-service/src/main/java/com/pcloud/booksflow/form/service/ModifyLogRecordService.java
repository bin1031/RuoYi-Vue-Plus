package com.pcloud.booksflow.form.service;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.pcloud.booksflow.form.api.dto.ModifyLogRecordDTO;
import com.pcloud.booksflow.form.mybatis.entity.ModifyLogRecord;
import com.pcloud.booksflow.form.mybatis.entity.ModifyLogRecordExample;
import com.pcloud.booksflow.form.mybatis.mapper.ModifyLogRecordMapperExt;
import com.pcloud.common.exceptions.BizException;
import com.pcloud.common.page.PageBeanNew;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * ModifyLogRecord Service 实现增删改查业务逻辑
 */
@Service
public class ModifyLogRecordService {

    @Autowired
    private ModifyLogRecordMapperExt modifyLogRecordMapperExt;

    /**
     * 批量创建修改日志记录
     *
     * @param dtos 修改日志记录DTO对象列表
     * @return 创建条数
     */
    public int batchCreate(List<ModifyLogRecordDTO> dtos) {
        if (CollUtil.isEmpty(dtos)) {
            return 0;
        }
        // 限制一次最多1000条记录
        if (dtos.size() > 1000) {
            throw new ServiceException("批量保存记录数不能超过1000条");
        }

        Date date = new Date();
        List<ModifyLogRecord> modifyLogRecords = dtos.stream()
                .map(dto -> {
                    if (StrUtil.isBlank(dto.getEntityId())) {
                        throw new ServiceException("实体ID不能为空");
                    }
                    ModifyLogRecord record = new ModifyLogRecord();
                    BeanUtils.copyProperties(dto, record);
                    //默认是 project 表中的数据
                    if (StrUtil.isBlank(record.getEntityType())) {
                        record.setEntityType("project");
                    }
                    record.setCreateTime(date);
                    record.setDeleted(0);
                    return record;
                })
                .collect(Collectors.toList());

        return modifyLogRecordMapperExt.batchInsert(modifyLogRecords);
    }

    /**
     * 获取修改日志记录列表
     *
     * @param entityType 实体类型
     * @param formCode   formCode
     * @return 修改日志记录列表
     */
    public PageBeanNew<ModifyLogRecord> listByEntityType(String entityType, String entityId, String formCode, Integer currentPage, Integer numPerPage) {
        ModifyLogRecordExample example = new ModifyLogRecordExample();
        ModifyLogRecordExample.Criteria criteria = example.createCriteria()
                .andEntityTypeEqualTo(entityType)
                .andEntityIdEqualTo(entityId)
                .andDeletedEqualTo(0);
        if (StrUtil.isNotBlank(formCode)) {
            criteria.andFormCodeEqualTo(formCode);
        }
        example.setOrderByClause("id desc");
        int count = (int) modifyLogRecordMapperExt.countByExample(example);
        List<ModifyLogRecord> records = modifyLogRecordMapperExt.selectByExampleWithPaging(example, currentPage * numPerPage, numPerPage);
        return new PageBeanNew<>(currentPage, numPerPage, count, records);
    }

}
