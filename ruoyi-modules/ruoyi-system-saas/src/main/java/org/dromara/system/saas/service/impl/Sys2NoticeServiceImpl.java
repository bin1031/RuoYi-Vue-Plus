package org.dromara.system.saas.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.saas.domain.Sys2Notice;
import org.dromara.system.saas.domain.Sys2User;
import org.dromara.system.saas.domain.bo.Sys2NoticeBo;
import org.dromara.system.saas.domain.vo.Sys2NoticeVo;
import org.dromara.system.saas.domain.vo.Sys2UserVo;
import org.dromara.system.saas.mapper.Sys2NoticeMapper;
import org.dromara.system.saas.mapper.Sys2UserMapper;
import org.dromara.system.saas.service.ISys2NoticeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

/**
 * 公告 服务层实现
 *
 * @author Lion Li
 */
@RequiredArgsConstructor
@Service
public class Sys2NoticeServiceImpl implements ISys2NoticeService {

    private final Sys2NoticeMapper baseMapper;
    private final Sys2UserMapper userMapper;

    @Override
    public TableDataInfo<Sys2NoticeVo> selectPageNoticeList(Sys2NoticeBo notice, PageQuery pageQuery) {
        LambdaQueryWrapper<Sys2Notice> lqw = buildQueryWrapper(notice);
        Page<Sys2NoticeVo> page = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(page);
    }

    /**
     * 查询公告信息
     *
     * @param noticeId 公告ID
     * @return 公告信息
     */
    @Override
    public Sys2NoticeVo selectNoticeById(Long noticeId) {
        return baseMapper.selectVoById(noticeId);
    }

    /**
     * 查询公告列表
     *
     * @param notice 公告信息
     * @return 公告集合
     */
    @Override
    public List<Sys2NoticeVo> selectNoticeList(Sys2NoticeBo notice) {
        LambdaQueryWrapper<Sys2Notice> lqw = buildQueryWrapper(notice);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<Sys2Notice> buildQueryWrapper(Sys2NoticeBo bo) {
        LambdaQueryWrapper<Sys2Notice> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getNoticeTitle()), Sys2Notice::getNoticeTitle, bo.getNoticeTitle());
        lqw.eq(StringUtils.isNotBlank(bo.getNoticeType()), Sys2Notice::getNoticeType, bo.getNoticeType());
        if (StringUtils.isNotBlank(bo.getCreateByName())) {
            Sys2UserVo sysUser = userMapper.selectVoOne(new LambdaQueryWrapper<Sys2User>().eq(Sys2User::getUserName, bo.getCreateByName()));
            lqw.eq(Sys2Notice::getCreateBy, ObjectUtil.isNotNull(sysUser) ? sysUser.getUserId() : null);
        }
        lqw.orderByAsc(Sys2Notice::getNoticeId);
        return lqw;
    }

    /**
     * 新增公告
     *
     * @param bo 公告信息
     * @return 结果
     */
    @Override
    public int insertNotice(Sys2NoticeBo bo) {
        Sys2Notice notice = MapstructUtils.convert(bo, Sys2Notice.class);
        return baseMapper.insert(notice);
    }

    /**
     * 修改公告
     *
     * @param bo 公告信息
     * @return 结果
     */
    @Override
    public int updateNotice(Sys2NoticeBo bo) {
        Sys2Notice notice = MapstructUtils.convert(bo, Sys2Notice.class);
        return baseMapper.updateById(notice);
    }

    /**
     * 删除公告对象
     *
     * @param noticeId 公告ID
     * @return 结果
     */
    @Override
    public int deleteNoticeById(Long noticeId) {
        return baseMapper.deleteById(noticeId);
    }

    /**
     * 批量删除公告信息
     *
     * @param noticeIds 需要删除的公告ID
     * @return 结果
     */
    @Override
    public int deleteNoticeByIds(Long[] noticeIds) {
        return baseMapper.deleteByIds(Arrays.asList(noticeIds));
    }
}
