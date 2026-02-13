package com.pcloud.booksflow.form.controller.feign;

import cn.hutool.core.collection.CollUtil;
import com.pcloud.booksflow.form.api.constant.BaseConstant;
import com.pcloud.booksflow.form.api.dto.FormFieldDictQ;
import com.pcloud.booksflow.form.api.vo.FormFieldDictDifyVo;
import com.pcloud.booksflow.form.api.vo.FormFieldDictVO;
import com.pcloud.booksflow.form.feign.FormFieldDictFeignClient;
import com.pcloud.booksflow.form.mybatis.entity.FormFieldDict;
import com.pcloud.booksflow.form.mybatis.entity.FormFieldDictExample;
import com.pcloud.booksflow.form.service.FormDictService;
import com.pcloud.booksflow.form.service.FormFieldDictService;
import com.pcloud.booksflow.form.utils.TenantHelper;
import com.pcloud.common.utils.string.StringUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

/**
 * FormFieldDict Controller 实现增删改查接口
 *
 * @author 李郑伟
 */
@RestController
@RequestMapping(BaseConstant.CONTEXT_PATH + "formService/field-dict")
public class FormFieldDictFeignController implements FormFieldDictFeignClient {

    @Autowired
    private FormFieldDictService formFieldDictService;

    @Autowired
    private FormDictService formDictService;

    @Override
    public Map<String, List<FormFieldDictVO>> get(Long agentId, Map<String, FormFieldDictQ> q) {
        Map<String, List<FormFieldDictVO>> map1 = TenantHelper.dynamic(agentId.toString(), () -> formFieldDictService.get(q));
        //比较 q在data中不存在的key
        Map<String, FormFieldDictQ> q2 = new HashMap<>();
        Set<String> configCodes = TenantHelper.dynamic(agentId.toString(), () -> formDictService.getNotExistConfigCode(q.keySet()));
        q.forEach((key, value) -> {
            if (configCodes.contains(key)) {
                q2.put(key, q.get(key));
            }
        });
        //查询 通用字典，不区分租户
        Map<String, List<FormFieldDictVO>> map2 = TenantHelper.dynamic(BaseConstant.TplTenantId, () -> formFieldDictService.get(q2));
        map1.putAll(map2);
        return map1;
    }

    @Override
    public Map<String, List<FormFieldDictVO>> dict(Long agentId, List<String> q) {
        if (q == null) {
            return new HashMap<>();
        }
        Map<String, FormFieldDictQ> map = new HashMap<>();
        q.stream().distinct().forEach(key -> map.put(key, null));
        return get(agentId, map);
    }

    @Override
    public List<FormFieldDictVO> getByIds(Long agentId, List<Long> ids, Integer deleted) {
        return TenantHelper.ignore(() -> formFieldDictService.getByIds(ids, deleted));
    }

    @Override
    public List<FormFieldDictVO> getByCodes(Long agentId, String configType, List<String> itemCodes) {
        if (StringUtil.isEmpty(configType)) {
            return new ArrayList<>();
        }
        if (CollUtil.isEmpty(itemCodes)) {
            return new ArrayList<>();
        }
        Map<String, Set<String>> map = new HashMap<>();
        map.put(configType, new HashSet<>(itemCodes));
        Map<String, List<FormFieldDictVO>> byCodes = getByCodes(agentId, map);
        List<FormFieldDictVO> data = byCodes.get(configType);
        if (data == null) {
            return new ArrayList<>();
        }
        return data;
    }


    @Override
    public List<FormFieldDictDifyVo> getByCodesByLevel(Long agentId, String configType, List<Long> parentIds) {
        if (StringUtil.isEmpty(configType)) {
            return new ArrayList<>();
        }
        return TenantHelper.dynamic(BaseConstant.TplTenantId,()->formFieldDictService.getByCodesByLevel(agentId,configType,parentIds));
    }

    @Override
    public Map<String, List<FormFieldDictVO>> getByCodes(Long agentId, Map<String, Set<String>> q) {
        if (q == null) {
            return new HashMap<>();
        }
        Map<String, List<FormFieldDictVO>> map1 = TenantHelper.dynamic(agentId.toString(), () -> formFieldDictService.getByCodes(q));
        //比较 q在data中不存在的key
        Map<String, Set<String>> q2 = new HashMap<>();
        Set<String> configCodes = TenantHelper.dynamic(agentId.toString(), () -> formDictService.getNotExistConfigCode(q.keySet()));
        q.forEach((key, value) -> {
            if (configCodes.contains(key)) {
                q2.put(key, q.get(key));
            }
        });
        if (!q2.isEmpty()) {
            //查询 通用字典，不区分租户
            Map<String, List<FormFieldDictVO>> map2 = TenantHelper.dynamic(BaseConstant.TplTenantId, () -> formFieldDictService.getByCodes(q2));
            map1.putAll(map2);
        }
        return map1;
    }


}