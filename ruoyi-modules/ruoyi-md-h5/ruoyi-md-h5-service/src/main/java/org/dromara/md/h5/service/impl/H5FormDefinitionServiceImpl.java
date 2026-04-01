package org.dromara.md.h5.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.dromara.md.h5.mapper.mapper.H5FormDao;
import org.dromara.md.h5.mapper.entity.H5Form;
import org.dromara.md.h5.service.H5FormDefinitionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class H5FormDefinitionServiceImpl extends ServiceImpl<H5FormDao, H5Form> implements H5FormDefinitionService {

    @Override
    public List<H5Form> listByTempletId(Long templetId, Boolean hasDeleted) {
        LambdaQueryWrapper<H5Form> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(H5Form::getTempletId, templetId);
        if (hasDeleted != null && hasDeleted) {
            wrapper.eq(H5Form::getDeleted, 1);
        } else {
            wrapper.eq(H5Form::getDeleted, 0);
        }
        wrapper.orderByDesc(H5Form::getCreateTime);
        return this.list(wrapper);
    }

    @Override
    public H5Form getByTempletFormId(Long templetFormId) {
        LambdaQueryWrapper<H5Form> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(H5Form::getId, templetFormId);
        wrapper.eq(H5Form::getDeleted, 0);
        return this.getOne(wrapper);
    }
}
