package org.dromara.system.service.impl;

import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.BSellerBo;
import org.dromara.system.domain.vo.BSellerVo;
import org.dromara.system.domain.BSeller;
import org.dromara.system.mapper.BSellerMapper;
import org.dromara.system.service.IBSellerService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 卖家信息Service业务层处理
 *
 * @author Lion Li
 * @date 2025-09-12
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class BSellerServiceImpl implements IBSellerService {

    private final BSellerMapper baseMapper;

    /**
     * 查询卖家信息
     *
     * @param id 主键
     * @return 卖家信息
     */
    @Override
    public BSellerVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询卖家信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 卖家信息分页列表
     */
    @Override
    public TableDataInfo<BSellerVo> queryPageList(BSellerBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<BSeller> lqw = buildQueryWrapper(bo);
        Page<BSellerVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的卖家信息列表
     *
     * @param bo 查询条件
     * @return 卖家信息列表
     */
    @Override
    public List<BSellerVo> queryList(BSellerBo bo) {
        LambdaQueryWrapper<BSeller> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<BSeller> buildQueryWrapper(BSellerBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<BSeller> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(BSeller::getId);
        lqw.like(StringUtils.isNotBlank(bo.getNickName()), BSeller::getNickName, bo.getNickName());
        lqw.eq(StringUtils.isNotBlank(bo.getPhone()), BSeller::getPhone, bo.getPhone());
        lqw.like(StringUtils.isNotBlank(bo.getName()), BSeller::getName, bo.getName());
        lqw.eq(StringUtils.isNotBlank(bo.getAddress()), BSeller::getAddress, bo.getAddress());
        return lqw;
    }

    /**
     * 新增卖家信息
     *
     * @param bo 卖家信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(BSellerBo bo) {
        BSeller add = MapstructUtils.convert(bo, BSeller.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改卖家信息
     *
     * @param bo 卖家信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(BSellerBo bo) {
        BSeller update = MapstructUtils.convert(bo, BSeller.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(BSeller entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除卖家信息信息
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
