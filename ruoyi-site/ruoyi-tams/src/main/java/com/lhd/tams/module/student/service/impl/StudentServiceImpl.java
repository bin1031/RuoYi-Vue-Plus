package com.lhd.tams.module.student.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lhd.tams.common.consts.EnableStateEnum;
import com.lhd.tams.module.student.dao.StudentMapper;
import com.lhd.tams.module.student.model.convert.AbstractStudentConverter;
import com.lhd.tams.module.student.model.data.StudentDO;
import com.lhd.tams.module.student.model.dto.StudentPageQuery;
import com.lhd.tams.module.student.model.dto.StudentSaveDTO;
import com.lhd.tams.module.student.model.vo.StudentListVO;
import com.lhd.tams.module.student.service.StudentService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StudentServiceImpl extends ServiceImpl<StudentMapper, StudentDO> implements StudentService {

    @Override
    public IPage<StudentListVO> pageStudent(StudentPageQuery pageQuery) {

        LambdaQueryWrapper<StudentDO> queryWrapper = Wrappers.<StudentDO>lambdaQuery()
                .eq(pageQuery.getEnableState() != null, StudentDO::getEnableState, pageQuery.getEnableState())
                .orderByAsc(StudentDO::getName);

        IPage<StudentDO> doPage = page(new Page<>(pageQuery.getCurrent(), pageQuery.getSize()), queryWrapper);

        IPage<StudentListVO> voPage = AbstractStudentConverter.INSTANCE.doPage2ListVoPage(doPage);

        return voPage;
    }

    @Override
    public List<StudentListVO> refList() {

        LambdaQueryWrapper<StudentDO> queryWrapper = Wrappers.<StudentDO>lambdaQuery()
                .eq(StudentDO::getEnableState, EnableStateEnum.ENABLED.getCode())
                .orderByAsc(StudentDO::getName);

        List<StudentDO> doList = list(queryWrapper);

        List<StudentListVO> voList = AbstractStudentConverter.INSTANCE.doList2ListVoList(doList);

        return voList;
    }

    @Override
    public StudentListVO getStudentById(Long id) {

        StudentDO dataObj = getById(id);

        StudentListVO vo = AbstractStudentConverter.INSTANCE.do2ListVO(dataObj);

        return vo;
    }

    @Override
    public boolean saveStudent(StudentSaveDTO saveDTO) {

        StudentDO dataObj = AbstractStudentConverter.INSTANCE.saveDto2DO(saveDTO);
        dataObj.setCreateTime(LocalDateTime.now());
        return save(dataObj);
    }

    @Override
    public boolean updateStudentById(Long id, StudentSaveDTO saveDTO) {

        StudentDO dataObj = AbstractStudentConverter.INSTANCE.saveDto2DO(saveDTO);
        dataObj.setId(id);

        return updateById(dataObj);
    }

    @Override
    public boolean updateStudentEnableStateById(Long id, Integer enableState) {

        StudentDO dataObj = new StudentDO();
        dataObj.setId(id);
        dataObj.setEnableState(enableState);

        return updateById(dataObj);
    }
}
