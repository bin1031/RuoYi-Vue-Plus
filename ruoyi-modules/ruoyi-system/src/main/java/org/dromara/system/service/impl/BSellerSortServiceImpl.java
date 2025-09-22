package org.dromara.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.system.domain.vo.BSellerVo;
import org.dromara.system.mapper.BSellerMapper;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.BSellerSortBo;
import org.dromara.system.domain.vo.BSellerSortVo;
import org.dromara.system.domain.BSellerSort;
import org.dromara.system.mapper.BSellerSortMapper;
import org.dromara.system.service.IBSellerSortService;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 上麦顺序Service业务层处理
 *
 * @author Lion Li
 * @date 2025-09-12
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class BSellerSortServiceImpl implements IBSellerSortService {

    private final BSellerSortMapper baseMapper;
    private final BSellerMapper sellerMapper;

    /**
     * 查询上麦顺序
     *
     * @param id 主键
     * @return 上麦顺序
     */
    @Override
    public BSellerSortVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    @Override
    public BSellerSortVo queryByPayDate(String payDate) {
        BSellerSortVo bSellerSortVo =new BSellerSortVo();
        QueryWrapper<BSellerSort> objectQueryWrapper = new QueryWrapper<>();
        objectQueryWrapper.eq("pay_date",payDate);
        objectQueryWrapper.orderByAsc("sort");
        List<BSellerSortVo> bSellerSortVos = baseMapper.selectVoList(objectQueryWrapper);
        StringBuilder sellerIds= new StringBuilder();
        for(int i=0;i<bSellerSortVos.size();i++){
            if(i==bSellerSortVos.size()-1){
                sellerIds.append(bSellerSortVos.get(i).getSellerId());
            }else{
                sellerIds.append(bSellerSortVos.get(i).getSellerId()).append(",");
            }
        }
        bSellerSortVo.setSellerIds(sellerIds.toString());
        return bSellerSortVo;
    }

    /**
     * 分页查询上麦顺序列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 上麦顺序分页列表
     */
    @Override
    public TableDataInfo<BSellerSortVo> queryPageList(BSellerSortBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<BSellerSort> lqw = buildQueryWrapper(bo);
        Page<BSellerSortVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的上麦顺序列表
     *
     * @param bo 查询条件
     * @return 上麦顺序列表
     */
    @Override
    public List<BSellerSortVo> queryList(BSellerSortBo bo) {
        LambdaQueryWrapper<BSellerSort> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    @Override
    public List<BSellerVo> querySellerList() {
        List<BSellerVo> bSellerVos = sellerMapper.selectVoList();
        for (BSellerVo bSellerVo : bSellerVos) {
            bSellerVo.setNickName(bSellerVo.getNickName()+ (StringUtils.isNotBlank(bSellerVo.getPhone())? " "+bSellerVo.getPhone():""));
        }
        return bSellerVos;
    }

    private LambdaQueryWrapper<BSellerSort> buildQueryWrapper(BSellerSortBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<BSellerSort> lqw = Wrappers.lambdaQuery();
        lqw.orderByDesc(BSellerSort::getPayDate);
        lqw.eq(bo.getSellerId() != null, BSellerSort::getSellerId, bo.getSellerId());
        lqw.like(StringUtils.isNotBlank(bo.getSellerNickName()), BSellerSort::getSellerNickName, bo.getSellerNickName());
        lqw.eq(bo.getPayDate() != null, BSellerSort::getPayDate, bo.getPayDate());
        lqw.eq(bo.getSort() != null, BSellerSort::getSort, bo.getSort());
        return lqw;
    }

    /**
     * 新增上麦顺序
     *
     * @param bo 上麦顺序
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(BSellerSortBo bo) {
        QueryWrapper<BSellerSort> objectQueryWrapper = new QueryWrapper<>();
        objectQueryWrapper.eq("pay_date",bo.getPayDate());
        baseMapper.delete(objectQueryWrapper);
        String[] split = bo.getSellerIds().split(",");
        List<BSellerSort> saveList = new ArrayList<>();
        for (int j = 0; j < split.length; j++) {
            BSellerSort add = new BSellerSort();
            add.setPayDate(bo.getPayDate());
            add.setSort((long) (j+1));
            BSellerVo bSellerVo = sellerMapper.selectVoById(split[j]);
            add.setSellerId(bSellerVo.getId());
            add.setSellerNickName(bSellerVo.getNickName());
            saveList.add(add);
        }
        return baseMapper.insertBatch(saveList);
    }

    /**
     * 修改上麦顺序
     *
     * @param bo 上麦顺序
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(BSellerSortBo bo) {
        BSellerSort update = MapstructUtils.convert(bo, BSellerSort.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(BSellerSort entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除上麦顺序信息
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
