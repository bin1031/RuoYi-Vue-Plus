package org.dromara.web.service.impl;

import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.common.satoken.utils.LoginHelper;
import org.springframework.stereotype.Service;
import org.dromara.web.domain.bo.EqShareBo;
import org.dromara.web.domain.vo.EqShareVo;
import org.dromara.web.domain.EqShare;
import org.dromara.web.mapper.EqShareMapper;
import org.dromara.web.service.IEqShareService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 分享Service业务层处理
 *
 * @author zzc
 * @date 2024-07-19
 */
@RequiredArgsConstructor
@Service
public class EqShareServiceImpl implements IEqShareService {

    private final EqShareMapper baseMapper;

    /**
     * 查询分享
     *
     * @param shareId 主键
     * @return 分享
     */
    @Override
    public EqShareVo queryById(Long shareId){
        return baseMapper.selectVoById(shareId);
    }

    /**
     * 分页查询分享列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 分享分页列表
     */
    @Override
    public TableDataInfo<EqShareVo> queryPageList(EqShareBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EqShare> lqw = buildQueryWrapper(bo);
        Page<EqShareVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的分享列表
     *
     * @param bo 查询条件
     * @return 分享列表
     */
    @Override
    public List<EqShareVo> queryList(EqShareBo bo) {
        LambdaQueryWrapper<EqShare> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<EqShare> buildQueryWrapper(EqShareBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EqShare> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getShareUserId() != null, EqShare::getShareUserId, bo.getShareUserId());
        lqw.like(StringUtils.isNotBlank(bo.getShareUserName()), EqShare::getShareUserName, bo.getShareUserName());
        lqw.eq(bo.getSharedUserId() != null, EqShare::getSharedUserId, bo.getSharedUserId());
        lqw.like(StringUtils.isNotBlank(bo.getSharedUserName()), EqShare::getSharedUserName, bo.getSharedUserName());
        return lqw;
    }

    /**
     * 新增分享
     *
     * @param bo 分享
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EqShareBo bo) {
        EqShare add = MapstructUtils.convert(bo, EqShare.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setShareId(add.getShareId());
        }
        return flag;
    }

    /**
     * 修改分享
     *
     * @param bo 分享
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EqShareBo bo) {
        EqShare update = MapstructUtils.convert(bo, EqShare.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EqShare entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除分享信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteByIds(ids) > 0;
    }

    @Override
    public Boolean deleteBySharedId(String sharedId) {
        Long userId = LoginHelper.getUserId();
        LambdaQueryWrapper<EqShare> query = Wrappers.lambdaQuery();
        query.eq(EqShare::getShareUserId, userId).eq(EqShare::getSharedUserId, sharedId);
        int delete = baseMapper.delete(query);
        return true;
    }

    @Override
    public Boolean deleteByShareId(String shareId) {
        Long userId = LoginHelper.getUserId();
        LambdaQueryWrapper<EqShare> query = Wrappers.lambdaQuery();
        query.eq(EqShare::getShareUserId, shareId).eq(EqShare::getSharedUserId, userId);
        int delete = baseMapper.delete(query);
        return true;
    }
}
