package org.dromara.business.service.impl;

import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.dromara.business.domain.bo.BcWarehouseBo;
import org.dromara.business.domain.vo.BcWarehouseVo;
import org.dromara.business.domain.BcWarehouse;
import org.dromara.business.mapper.BcWarehouseMapper;
import org.dromara.business.service.IBcWarehouseService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 仓库信息Service业务层处理
 *
 * @author Lion Li
 * @date 2025-03-17
 */
@RequiredArgsConstructor
@Service
public class BcWarehouseServiceImpl implements IBcWarehouseService {

    private final BcWarehouseMapper baseMapper;

    /**
     * 查询仓库信息
     *
     * @param warehouseId 主键
     * @return 仓库信息
     */
    @Override
    public BcWarehouseVo queryById(Long warehouseId){
        return baseMapper.selectVoById(warehouseId);
    }

    /**
     * 分页查询仓库信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 仓库信息分页列表
     */
    @Override
    public TableDataInfo<BcWarehouseVo> queryPageList(BcWarehouseBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<BcWarehouse> lqw = buildQueryWrapper(bo);
        Page<BcWarehouseVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的仓库信息列表
     *
     * @param bo 查询条件
     * @return 仓库信息列表
     */
    @Override
    public List<BcWarehouseVo> queryList(BcWarehouseBo bo) {
        LambdaQueryWrapper<BcWarehouse> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<BcWarehouse> buildQueryWrapper(BcWarehouseBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<BcWarehouse> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(BcWarehouse::getWarehouseId);
        lqw.like(StringUtils.isNotBlank(bo.getWarehouseName()), BcWarehouse::getWarehouseName, bo.getWarehouseName());
        lqw.eq(bo.getWarehouseSort() != null, BcWarehouse::getWarehouseSort, bo.getWarehouseSort());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), BcWarehouse::getStatus, bo.getStatus());
        return lqw;
    }

    /**
     * 新增仓库信息
     *
     * @param bo 仓库信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(BcWarehouseBo bo) {
        BcWarehouse add = MapstructUtils.convert(bo, BcWarehouse.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setWarehouseId(add.getWarehouseId());
        }
        return flag;
    }

    /**
     * 修改仓库信息
     *
     * @param bo 仓库信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(BcWarehouseBo bo) {
        BcWarehouse update = MapstructUtils.convert(bo, BcWarehouse.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(BcWarehouse entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除仓库信息信息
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
