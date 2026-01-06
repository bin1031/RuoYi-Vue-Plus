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
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.util.*;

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
        LambdaQueryWrapper<TplConfig> lqw = Wrappers.lambdaQuery();
        lqw.likeRight(StringUtils.isNotBlank(tplConfig.getTplName()), TplConfig::getTplName, tplConfig.getTplName());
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


        Map<String, Object> labels = new HashMap<>();
        //值标签
        labels.put("startTime", "1881年9月25日");
        labels.put("endTime", "1936年10月19日");
        labels.put("title", "精选作品目录");
        labels.put("press", "鲁迅同学出版社");

        //枚举标签
        labels.put("likeBook", 2);
        //布尔标签
        labels.put("isQ", true);
        //等于
        labels.put("isNew", 2);
        //多选二进制值
        labels.put("look", 3);
        //if语句
        labels.put("showContent", 2);
        //日期格式标签
        labels.put("printDate", new Date());

        labels.put("fileReceiveBy", "陈先生");
        labels.put("fileRelation", 2);
        labels.put("fileDate", new Date());

        //添加头像
        labels.put("headImg", "D:\\project\\java\\lizhw\\RuoYi-Vue-Plus\\ruoyi-site\\ruoyi-tpl\\src\\main\\resources\\static\\head.png");

        //表格
        List<Map<String, Object>> books = new ArrayList<>();
        Map<String, Object> book1 = new HashMap<>();
        book1.put("name", "汉文学史纲要");
        book1.put("time", "1938年，鲁迅全集出版社");
        books.add(book1);
        Map<String, Object> book2 = new HashMap<>();
        book2.put("name", "中国小说史略");
        book2.put("time", "1923年12月，上册；1924年6月，下册");
        books.add(book2);

        try (NiceDoc niceDoc = new NiceDoc(tplUrl)) {
            niceDoc.pushLabels(req.getParams());
            niceDoc.pushTable("books", books);
            XWPFDocument docx = niceDoc.getDocx();
            niceDoc.save("D:\\project\\", UUID.randomUUID() + ".docx");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return "";
    }

}
