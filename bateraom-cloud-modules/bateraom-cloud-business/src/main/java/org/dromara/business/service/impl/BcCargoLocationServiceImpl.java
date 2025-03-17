package org.dromara.business.service.impl;

import org.dromara.business.domain.BcCargoLocation;
import org.dromara.business.domain.bo.BcCargoLocationBo;
import org.dromara.business.domain.vo.BcCargoLocationVo;
import org.dromara.business.mapper.BcCargoLocationMapper;
import org.dromara.business.service.IBcCargoLocationService;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Collection;
/**
 * @Author zengdy
 * @Description TODO
 * @Date 2025/3/17 15:29
 * @Version 1.0
 */
@RequiredArgsConstructor
@Service
public class BcCargoLocationServiceImpl implements IBcCargoLocationService {

    private final BcCargoLocationMapper baseMapper;

    /**
     * 查询货位信息
     *
     * @param locationId 主键
     * @return 货位信息
     */
    @Override
    public BcCargoLocationVo queryById(Long locationId){
        return baseMapper.selectVoById(locationId);
    }

    /**
     * 分页查询货位信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 货位信息分页列表
     */
    @Override
    public TableDataInfo<BcCargoLocationVo> queryPageList(BcCargoLocationBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<BcCargoLocation> lqw = buildQueryWrapper(bo);
        Page<BcCargoLocationVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的货位信息列表
     *
     * @param bo 查询条件
     * @return 货位信息列表
     */
    @Override
    public List<BcCargoLocationVo> queryList(BcCargoLocationBo bo) {
        LambdaQueryWrapper<BcCargoLocation> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<BcCargoLocation> buildQueryWrapper(BcCargoLocationBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<BcCargoLocation> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(BcCargoLocation::getLocationId);
        lqw.like(StringUtils.isNotBlank(bo.getLocationName()), BcCargoLocation::getLocationName, bo.getLocationName());
        lqw.eq(bo.getLocationSort() != null, BcCargoLocation::getLocationSort, bo.getLocationSort());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), BcCargoLocation::getStatus, bo.getStatus());
        return lqw;
    }

    /**
     * 新增货位信息
     *
     * @param bo 货位信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(BcCargoLocationBo bo) {
        BcCargoLocation add = MapstructUtils.convert(bo, BcCargoLocation.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setLocationId(add.getLocationId());
        }
        return flag;
    }

    /**
     * 修改货位信息
     *
     * @param bo 货位信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(BcCargoLocationBo bo) {
        BcCargoLocation update = MapstructUtils.convert(bo, BcCargoLocation.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(BcCargoLocation entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除货位信息信息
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
