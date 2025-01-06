package com.lhd.tams.module.registration.model.convert;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.lhd.tams.module.registration.model.data.RegistrationDO;
import com.lhd.tams.module.registration.model.dto.RegistrationSaveDTO;
import com.lhd.tams.module.registration.model.vo.RegistrationListVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public abstract class AbstractRegistrationConverter {

    public static AbstractRegistrationConverter INSTANCE = Mappers.getMapper(AbstractRegistrationConverter.class);

    public abstract Page<RegistrationListVO> doPage2ListVoPage(IPage<RegistrationDO> doPage);

    public abstract List<RegistrationListVO> doList2ListVoList(List<RegistrationDO> doList);

    public abstract RegistrationListVO do2ListVO(RegistrationDO dataObj);

    public abstract RegistrationDO saveDto2DO(RegistrationSaveDTO saveDTO);

}
