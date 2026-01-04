package com.lizhw.tpl.module.docx.controller;

import com.lizhw.tpl.module.docx.api.vo.TplConfigExportReq;
import com.lizhw.tpl.module.docx.model.TplConfig;
import com.lizhw.tpl.module.docx.service.ITplConfigService;
import lombok.RequiredArgsConstructor;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 模板配置控制器
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/tpl/config")
public class TplConfigController {

    private final ITplConfigService tplConfigService;

    /**
     * 查询模板配置列表
     */
    @GetMapping("/list")
    public TableDataInfo<TplConfig> list(TplConfig tplConfig, PageQuery pageQuery) {
        List<TplConfig> list = tplConfigService.selectTplConfigList(tplConfig);
        return TableDataInfo.build(list);
    }

    /**
     * 查询模板配置列表（分页）
     */
    @PostMapping("/page")
    public TableDataInfo<TplConfig> pageList(@RequestBody TplConfig tplConfig, PageQuery pageQuery) {
        return tplConfigService.selectPageTplConfigList(tplConfig, pageQuery);
    }

    /**
     * 导出模板，填充key值
     */
    @PostMapping("/export")
    public String export(@RequestBody TplConfigExportReq req) {
        return tplConfigService.export(req);
    }

    /**
     * 获取模板配置详细信息
     *
     * @param id 主键
     */
    @GetMapping("/getInfoById")
    public TplConfig getInfo(@RequestParam("id") Long id) {
        return tplConfigService.selectTplConfigById(id);
    }

    /**
     * 新增模板配置
     */
    @PostMapping
    public Boolean add(@RequestBody TplConfig tplConfig) {
        return tplConfigService.insertTplConfig(tplConfig);
    }

    /**
     * 修改模板配置
     */
    @PostMapping("edit")
    public Boolean edit(@RequestBody TplConfig tplConfig) {
        return tplConfigService.updateTplConfig(tplConfig);
    }

    /**
     * 删除模板配置
     *
     * @param ids 主键
     */
    @PostMapping("remove")
    public Integer remove(@RequestBody List<Long> ids) {
        return tplConfigService.deleteTplConfigByIds(ids);
    }

}
