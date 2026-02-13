package com.pcloud.booksflow.form.service;

import com.pcloud.booksflow.form.mybatis.entity.TenantInitStatus;
import com.pcloud.booksflow.form.mybatis.entity.TenantInitStatusExample;
import com.pcloud.booksflow.form.mybatis.mapper.TenantInitStatusMapperExt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * 租户初始化状态服务类
 * 管理租户初始化状态的增删改查操作
 */
@Service
public class TenantInitStatusService {

    @Autowired
    private TenantInitStatusMapperExt tenantInitStatusMapperExt;

    /**
     * 根据租户ID获取初始化状态
     *
     * @param tenantId 租户ID
     * @return 租户初始化状态，如果不存在则返回null
     */
    public TenantInitStatus getByTenantId(Long tenantId) {
        TenantInitStatusExample example = new TenantInitStatusExample();
        example.createCriteria().andAgentIdEqualTo(tenantId);
        List<TenantInitStatus> list = tenantInitStatusMapperExt.selectByExample(example);
        return list.isEmpty() ? null : list.get(0);
    }

    /**
     * 检查租户是否已初始化
     *
     * @param tenantId 租户ID
     * @return true:已初始化,false:未初始化
     */
    public boolean isTenantInitialized(Long tenantId) {
        TenantInitStatus status = getByTenantId(tenantId);
        return status != null && status.getInitialized() == 1;
    }

    /**
     * 创建租户初始化状态记录
     *
     * @param tenantId    租户ID
     * @param initialized 初始化状态(0:未初始化,1:已初始化)
     * @return 创建的租户初始化状态对象
     */
    public TenantInitStatus create(Long tenantId, Integer initialized) {
        TenantInitStatus status = new TenantInitStatus();
        status.setAgentId(tenantId);
        status.setInitialized(initialized);
        status.setCreateTime(new Date());
        status.setUpdateTime(new Date());
        tenantInitStatusMapperExt.insertSelective(status);
        return status;
    }

    /**
     * 标记租户为已初始化状态
     *
     * @param tenantId 租户ID
     * @return 更新的记录数
     */
    public void markAsInitialized(Long tenantId) {
        create(tenantId, 1);
    }
}