package com.lizhw.tpl.module.docx.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.lizhw.tpl.module.docx.api.vo.TplConfigExportReq;
import com.lizhw.tpl.module.docx.dao.TplConfigMapper;
import com.lizhw.tpl.module.docx.model.TplConfig;
import com.lizhw.tpl.module.docx.service.ITplConfigService;
import com.lizhw.tpl.module.docx.ttt.NiceDoc;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * 模板配置服务层实现
 */
@RequiredArgsConstructor
@Service
public class TplConfigServiceImpl implements ITplConfigService {

    private final TplConfigMapper baseMapper;

    @Override
    public TableDataInfo<TplConfig> selectPageTplConfigList(TplConfig tplConfig, PageQuery pageQuery) {
        LambdaQueryWrapper<TplConfig> lqw = buildQueryWrapper(tplConfig);
        Page<TplConfig> page = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(page);
    }

    /**
     * 查询模板配置信息
     *
     * @param id 模板配置ID
     * @return 模板配置信息
     */
    @Override
    public TplConfig selectTplConfigById(Long id) {
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询模板配置列表
     *
     * @param tplConfig 模板配置信息
     * @return 模板配置集合
     */
    @Override
    public List<TplConfig> selectTplConfigList(TplConfig tplConfig) {
        LambdaQueryWrapper<TplConfig> lqw = buildQueryWrapper(tplConfig);
        return baseMapper.selectVoList(lqw);
    }


    private LambdaQueryWrapper<TplConfig> buildQueryWrapper(TplConfig tplConfig) {
        Map<String, Object> params = tplConfig.getParams();
        LambdaQueryWrapper<TplConfig> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(tplConfig.getTplName()), TplConfig::getTplName, tplConfig.getTplName());
        lqw.like(StringUtils.isNotBlank(tplConfig.getDescription()), TplConfig::getDescription, tplConfig.getDescription());
        lqw.eq(StringUtils.isNotBlank(tplConfig.getStatus()), TplConfig::getStatus, tplConfig.getStatus());
        lqw.between(params.get("beginTime") != null && params.get("endTime") != null,
            TplConfig::getCreateTime, params.get("beginTime"), params.get("endTime"));
        lqw.orderByAsc(TplConfig::getId);
        return lqw;
    }

    /**
     * 新增模板配置
     *
     * @param tplConfig 模板配置信息
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean insertTplConfig(TplConfig tplConfig) {
        int insert = baseMapper.insert(tplConfig);
        return insert > 0;
    }

    /**
     * 修改模板配置
     *
     * @param tplConfig 模板配置信息
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean updateTplConfig(TplConfig tplConfig) {
        int update = baseMapper.updateById(tplConfig);
        return update > 0;
    }

    /**
     * 批量删除模板配置信息
     *
     * @param ids 需要删除的模板配置ID
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteTplConfigByIds(List<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            throw new ServiceException("请选择要删除的数据");
        }
       return baseMapper.deleteByIds(ids);
    }

    /**
     * 校验模板配置键名是否唯一
     *
     * @param tplConfig 模板配置信息
     * @return 结果
     */
    @Override
    public boolean checkTplConfigUnique(TplConfig tplConfig) {
        long id = ObjectUtil.isNull(tplConfig.getId()) ? -1L : tplConfig.getId();
        TplConfig info = baseMapper.selectOne(new LambdaQueryWrapper<TplConfig>()
            .eq(TplConfig::getTplName, tplConfig.getTplName()));
        if (ObjectUtil.isNotNull(info) && info.getId() != id) {
            return false;
        }
        return true;
    }

    @Override
    public String export(TplConfigExportReq req) {

        TplConfig tplConfig = selectTplConfigById(req.getTplId());
        String tplUrl = tplConfig.getTplUrl();
        //下载文件
        NiceDoc niceDoc = null;
        try {
            niceDoc = new NiceDoc(tplUrl);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        niceDoc.pushLabels(req.getParams());
        niceDoc.save("", UUID.randomUUID() + ".docx");
        return "";
    }

}
