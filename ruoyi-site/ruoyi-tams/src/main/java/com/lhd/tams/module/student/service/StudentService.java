package com.lhd.tams.module.student.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.lhd.tams.module.student.model.dto.StudentPageQuery;
import com.lhd.tams.module.student.model.dto.StudentSaveDTO;
import com.lhd.tams.module.student.model.vo.StudentListVO;

import java.util.List;

public interface StudentService {

    IPage<StudentListVO> pageStudent(StudentPageQuery pageQuery);

    List<StudentListVO> refList();

    StudentListVO getStudentById(Long id);

    boolean saveStudent(StudentSaveDTO saveDTO);

    boolean updateStudentById(Long id, StudentSaveDTO saveDTO);

    boolean updateStudentEnableStateById(Long id, Integer enableState);
}
