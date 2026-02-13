package com.pcloud.booksflow.form.service;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.pcloud.booksflow.form.api.dto.ModifyLogRecordDTO;
import com.pcloud.booksflow.form.mybatis.entity.ModifyLogRecord;
import com.pcloud.booksflow.form.mybatis.mapper.ModifyLogRecordMapper;
import org.dromara.common.core.exception.ServiceException;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * ModifyLogRecord Service 实现增删改查业务逻辑
 */
@Service
public class ModifyLogRecordService extends ServiceImpl<ModifyLogRecordMapper, ModifyLogRecord> {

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

        return saveBatch(modifyLogRecords) ? modifyLogRecords.size() : 0;
    }

    /**
     * 获取修改日志记录列表
     *
     * @param entityType 实体类型
     * @param formCode   formCode
     * @return 修改日志记录列表
     */
    public IPage<ModifyLogRecord> listByEntityType(String entityType, String entityId, String formCode, Integer currentPage, Integer numPerPage) {
        LambdaQueryWrapper<ModifyLogRecord> queryWrapper = new LambdaQueryWrapper<ModifyLogRecord>()
            .eq(ModifyLogRecord::getEntityType, entityType)
            .eq(ModifyLogRecord::getEntityId, entityId)
            .eq(ModifyLogRecord::getDeleted, 0)
            .orderByDesc(ModifyLogRecord::getId);
        
        if (StrUtil.isNotBlank(formCode)) {
            queryWrapper.eq(ModifyLogRecord::getFormCode, formCode);
        }
        
        Page<ModifyLogRecord> page = new Page<>(currentPage, numPerPage);
        return baseMapper.selectPage(page, queryWrapper);
    }

}