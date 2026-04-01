package org.dromara.md.h5.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.dromara.md.h5.mapper.entity.H5Form;

import java.util.List;

public interface H5FormDefinitionService extends IService<H5Form> {

    List<H5Form> listByTempletId(Long templetId, Boolean hasDeleted);

    H5Form getByTempletFormId(Long templetFormId);
}
