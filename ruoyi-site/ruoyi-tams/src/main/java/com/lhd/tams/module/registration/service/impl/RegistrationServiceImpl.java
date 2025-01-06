package com.lhd.tams.module.registration.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lhd.tams.common.consts.EnableStateEnum;
import com.lhd.tams.module.course.model.vo.CourseListVO;
import com.lhd.tams.module.course.service.CourseService;
import com.lhd.tams.module.registration.dao.RegistrationMapper;
import com.lhd.tams.module.registration.model.convert.AbstractRegistrationConverter;
import com.lhd.tams.module.registration.model.data.RegistrationDO;
import com.lhd.tams.module.registration.model.dto.RegistrationPageQuery;
import com.lhd.tams.module.registration.model.dto.RegistrationSaveDTO;
import com.lhd.tams.module.registration.model.vo.RegistrationListVO;
import com.lhd.tams.module.registration.service.RegistrationService;
import com.lhd.tams.module.student.model.vo.StudentListVO;
import com.lhd.tams.module.student.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RegistrationServiceImpl extends ServiceImpl<RegistrationMapper, RegistrationDO> implements RegistrationService {

    @Autowired
    private StudentService studentService;

    @Autowired
    private CourseService courseService;

    @Override
    public List<RegistrationListVO> listRegistration(RegistrationPageQuery query) {
        return baseMapper.selectRegistrationMapperSum(query);
    }

    @Override
    public IPage<RegistrationListVO> pageRegistration(RegistrationPageQuery query) {
        LambdaQueryWrapper<RegistrationDO> queryWrapper = Wrappers.<RegistrationDO>lambdaQuery()
                .eq(query.getEnableState() != null, RegistrationDO::getEnableState, query.getEnableState());
        if (!CollectionUtils.isEmpty(query.getStudentIdList())) {
            queryWrapper.in(RegistrationDO::getStudentId, query.getStudentIdList());
        }
        if (!CollectionUtils.isEmpty(query.getCourseIdList())) {
            queryWrapper.in(RegistrationDO::getCourseId, query.getCourseIdList());
        }
        if (StringUtils.hasLength(query.getStartClassTime())) {
            queryWrapper.ge(RegistrationDO::getClassTime, query.getStartClassTime());

        }
        if (StringUtils.hasLength(query.getEndClassTime())) {
            queryWrapper.le(RegistrationDO::getClassTime, query.getEndClassTime());
        }
        queryWrapper.orderByDesc(RegistrationDO::getCreateTime);
        IPage<RegistrationDO> doPage = page(new Page<>(query.getCurrent(), query.getSize()), queryWrapper);
        IPage<RegistrationListVO> voPage = AbstractRegistrationConverter.INSTANCE.doPage2ListVoPage(doPage);
        return voPage;
    }

    @Override
    public IPage<RegistrationListVO> pageRegistrationList(RegistrationPageQuery pageQuery) {

        LambdaQueryWrapper<RegistrationDO> queryWrapper = Wrappers.<RegistrationDO>lambdaQuery()
                .eq(pageQuery.getEnableState() != null, RegistrationDO::getEnableState, pageQuery.getEnableState())
                .orderByDesc(RegistrationDO::getCreateTime);

        IPage<RegistrationDO> doPage = page(new Page<>(pageQuery.getCurrent(), pageQuery.getSize()), queryWrapper);

        IPage<RegistrationListVO> voPage = AbstractRegistrationConverter.INSTANCE.doPage2ListVoPage(doPage);

        return voPage;
    }

    @Override
    public List<RegistrationListVO> refList() {

        LambdaQueryWrapper<RegistrationDO> queryWrapper = Wrappers.<RegistrationDO>lambdaQuery()
                .eq(RegistrationDO::getEnableState, EnableStateEnum.ENABLED.getCode())
                .orderByAsc(RegistrationDO::getStudentName);

        List<RegistrationDO> doList = list(queryWrapper);

        List<RegistrationListVO> voList = AbstractRegistrationConverter.INSTANCE.doList2ListVoList(doList);

        return voList;
    }

    @Override
    public RegistrationListVO getRegistrationById(Long id) {

        RegistrationDO dataObj = getById(id);

        RegistrationListVO vo = AbstractRegistrationConverter.INSTANCE.do2ListVO(dataObj);

        return vo;
    }

    @Override
    public boolean saveRegistration(RegistrationSaveDTO saveDTO) {
        Long courseId = saveDTO.getCourseId();
        CourseListVO course = courseService.getCourseById(courseId);
        if(saveDTO.getDuration() == null){
            saveDTO.setDuration(course.getDuration());
        }
        if(saveDTO.getLesson() == null){
            saveDTO.setLesson(course.getLesson());
        }

        List<Long> studentIds = saveDTO.getStudentIds();
        for (Long studentId : studentIds) {
            StudentListVO student = studentService.getStudentById(studentId);

            RegistrationDO dataObj = AbstractRegistrationConverter.INSTANCE.saveDto2DO(saveDTO);
            dataObj.setStudentId(studentId);
            dataObj.setCourseName(course.getName());
            dataObj.setStudentName(student.getName());
            dataObj.setStudentPhone(student.getPhone());
            dataObj.setCreateTime(LocalDateTime.now());
            save(dataObj);
        }
        return true;
    }

    @Override
    public boolean updateRegistrationById(Long id, RegistrationSaveDTO saveDTO) {

        RegistrationDO dataObj = AbstractRegistrationConverter.INSTANCE.saveDto2DO(saveDTO);
        dataObj.setId(id);

        return updateById(dataObj);
    }

    @Override
    public boolean updateRegistrationEnableStateById(Long id, Integer enableState) {

        RegistrationDO dataObj = new RegistrationDO();
        dataObj.setId(id);
        dataObj.setEnableState(enableState);

        return updateById(dataObj);
    }
}
