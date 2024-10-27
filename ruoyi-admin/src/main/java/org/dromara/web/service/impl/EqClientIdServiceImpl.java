package org.dromara.web.service.impl;

import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.dromara.web.domain.bo.EqClientIdBo;
import org.dromara.web.domain.vo.EqClientIdVo;
import org.dromara.web.domain.EqClientId;
import org.dromara.web.mapper.EqClientIdMapper;
import org.dromara.web.service.IEqClientIdService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 客户端与用户关联Service业务层处理
 *
 * @author zzc
 * @date 2024-10-27
 */
@RequiredArgsConstructor
@Service
public class EqClientIdServiceImpl implements IEqClientIdService {

    private final EqClientIdMapper baseMapper;

    /**
     * 查询客户端与用户关联
     *
     * @param id 主键
     * @return 客户端与用户关联
     */
    @Override
    public EqClientIdVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询客户端与用户关联列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 客户端与用户关联分页列表
     */
    @Override
    public TableDataInfo<EqClientIdVo> queryPageList(EqClientIdBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EqClientId> lqw = buildQueryWrapper(bo);
        Page<EqClientIdVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的客户端与用户关联列表
     *
     * @param bo 查询条件
     * @return 客户端与用户关联列表
     */
    @Override
    public List<EqClientIdVo> queryList(EqClientIdBo bo) {
        LambdaQueryWrapper<EqClientId> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<EqClientId> buildQueryWrapper(EqClientIdBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EqClientId> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getUserId() != null, EqClientId::getUserId, bo.getUserId());
        lqw.eq(StringUtils.isNotBlank(bo.getCid()), EqClientId::getCid, bo.getCid());
        return lqw;
    }

    @Override
    public Boolean saveBo(EqClientIdBo bo) {
        EqClientId update = MapstructUtils.convert(bo, EqClientId.class);
        validEntityBeforeSave(update);
        if (bo.getId()== null){
            return baseMapper.insert(update) > 0;
        }
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 新增客户端与用户关联
     *
     * @param bo 客户端与用户关联
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EqClientIdBo bo) {
        EqClientId add = MapstructUtils.convert(bo, EqClientId.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改客户端与用户关联
     *
     * @param bo 客户端与用户关联
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EqClientIdBo bo) {
        EqClientId update = MapstructUtils.convert(bo, EqClientId.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EqClientId entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除客户端与用户关联信息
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
}
