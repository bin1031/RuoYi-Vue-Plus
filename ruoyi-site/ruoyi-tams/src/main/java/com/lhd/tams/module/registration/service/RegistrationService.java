package com.lhd.tams.module.registration.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.lhd.tams.module.registration.model.dto.RegistrationPageQuery;
import com.lhd.tams.module.registration.model.dto.RegistrationSaveDTO;
import com.lhd.tams.module.registration.model.vo.RegistrationListVO;

import java.util.List;

public interface RegistrationService {

    IPage<RegistrationListVO> pageRegistration(RegistrationPageQuery pageQuery);

    List<RegistrationListVO> refList();

    RegistrationListVO getRegistrationById(Long id);

    boolean saveRegistration(RegistrationSaveDTO saveDTO);

    boolean updateRegistrationById(Long id, RegistrationSaveDTO saveDTO);

    boolean updateRegistrationEnableStateById(Long id, Integer enableState);

    IPage<RegistrationListVO> pageRegistrationList(RegistrationPageQuery pageQuery);

    List<RegistrationListVO> listRegistration(RegistrationPageQuery pageQuery);
}
