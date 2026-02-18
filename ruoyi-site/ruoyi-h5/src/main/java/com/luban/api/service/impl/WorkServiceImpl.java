package com.luban.api.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.luban.api.convert.WorkConvert;
import com.luban.api.dao.WorkDao;
import com.luban.api.dto.WorkQueryDTO;
import com.luban.api.entity.Work;
import com.luban.api.service.WorkService;
import com.luban.api.vo.WorkVO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author WeiHongBin
 * @since 2019-11-26
 */
@Service
public class WorkServiceImpl extends ServiceImpl<WorkDao, Work> implements WorkService {

    @Override
    public IPage<WorkVO> pageWorks(WorkQueryDTO dto) {
        WorkVO vo = new WorkVO();
        vo.setTemplate(dto.getIsTemplate());
        BeanUtils.copyProperties(dto, vo);
        IPage<Work> page = this.page(new Page<>(dto.getPage(), dto.getSize()),
            new LambdaQueryWrapper<>(WorkConvert.toEntity(vo)).orderByDesc(Work::getCreateTime));
        List<WorkVO> voList = page.getRecords().stream()
            .map(WorkConvert::toVO)
            .collect(Collectors.toList());
        return new Page<WorkVO>(page.getCurrent(), page.getSize(), page.getTotal())
            .setPages(page.getPages())
            .setRecords(voList);
    }

}
