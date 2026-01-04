package com.lizhw.tpl.module.docx.service;

import com.lizhw.tpl.module.docx.api.vo.TplConfigExportReq;
import com.lizhw.tpl.module.docx.model.TplConfig;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;

import java.util.List;

/**
 * 模板配置服务层
 */
public interface ITplConfigService {

    TableDataInfo<TplConfig> selectPageTplConfigList(TplConfig tplConfig, PageQuery pageQuery);

    /**
     * 查询模板配置信息
     *
     * @param id 模板配置ID
     * @return 模板配置信息
     */
    TplConfig selectTplConfigById(Long id);

    /**
     * 查询模板配置列表
     *
     * @param req 模板配置信息
     * @return 模板配置集合
     */
    List<TplConfig> selectTplConfigList(TplConfig req);

    /**
     * 新增模板配置
     *
     * @param tplConfig 模板配置信息
     * @return 结果
     */
    Boolean insertTplConfig(TplConfig tplConfig);

    /**
     * 修改模板配置
     *
     * @param tplConfig 模板配置信息
     * @return 结果
     */
    Boolean updateTplConfig(TplConfig tplConfig);

    /**
     * 批量删除模板配置信息
     *
     * @param ids 需要删除的模板配置ID
     */
    int deleteTplConfigByIds(List<Long> ids);

    /**
     * 校验模板配置键名是否唯一
     *
     * @param tplConfig 模板配置信息
     * @return 结果
     */
    boolean checkTplConfigUnique(TplConfig tplConfig);

    String export(TplConfigExportReq req);
}
