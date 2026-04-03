package org.dromara.system.saas.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.saas.domain.SysSaasNotice;
import org.dromara.system.saas.domain.SysSaasUser;
import org.dromara.system.saas.domain.bo.SysSaasNoticeBo;
import org.dromara.system.saas.domain.vo.SysSaasNoticeVo;
import org.dromara.system.saas.domain.vo.SysSaasUserVo;
import org.dromara.system.saas.mapper.SysSaasNoticeMapper;
import org.dromara.system.saas.mapper.SysSaasUserMapper;
import org.dromara.system.saas.service.ISysSaasNoticeService;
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
public class SysSaasNoticeServiceImpl implements ISysSaasNoticeService {

    private final SysSaasNoticeMapper baseMapper;
    private final SysSaasUserMapper userMapper;

    @Override
    public TableDataInfo<SysSaasNoticeVo> selectPageNoticeList(SysSaasNoticeBo notice, PageQuery pageQuery) {
        LambdaQueryWrapper<SysSaasNotice> lqw = buildQueryWrapper(notice);
        Page<SysSaasNoticeVo> page = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(page);
    }

    /**
     * 查询公告信息
     *
     * @param noticeId 公告ID
     * @return 公告信息
     */
    @Override
    public SysSaasNoticeVo selectNoticeById(Long noticeId) {
        return baseMapper.selectVoById(noticeId);
    }

    /**
     * 查询公告列表
     *
     * @param notice 公告信息
     * @return 公告集合
     */
    @Override
    public List<SysSaasNoticeVo> selectNoticeList(SysSaasNoticeBo notice) {
        LambdaQueryWrapper<SysSaasNotice> lqw = buildQueryWrapper(notice);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<SysSaasNotice> buildQueryWrapper(SysSaasNoticeBo bo) {
        LambdaQueryWrapper<SysSaasNotice> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getNoticeTitle()), SysSaasNotice::getNoticeTitle, bo.getNoticeTitle());
        lqw.eq(StringUtils.isNotBlank(bo.getNoticeType()), SysSaasNotice::getNoticeType, bo.getNoticeType());
        if (StringUtils.isNotBlank(bo.getCreateByName())) {
            SysSaasUserVo sysUser = userMapper.selectVoOne(new LambdaQueryWrapper<SysSaasUser>().eq(SysSaasUser::getUserName, bo.getCreateByName()));
            lqw.eq(SysSaasNotice::getCreateBy, ObjectUtil.isNotNull(sysUser) ? sysUser.getUserId() : null);
        }
        lqw.orderByAsc(SysSaasNotice::getNoticeId);
        return lqw;
    }

    /**
     * 新增公告
     *
     * @param bo 公告信息
     * @return 结果
     */
    @Override
    public int insertNotice(SysSaasNoticeBo bo) {
        SysSaasNotice notice = MapstructUtils.convert(bo, SysSaasNotice.class);
        return baseMapper.insert(notice);
    }

    /**
     * 修改公告
     *
     * @param bo 公告信息
     * @return 结果
     */
    @Override
    public int updateNotice(SysSaasNoticeBo bo) {
        SysSaasNotice notice = MapstructUtils.convert(bo, SysSaasNotice.class);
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
