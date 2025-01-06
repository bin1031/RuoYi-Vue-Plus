package com.lhd.tams.module.student.model.convert;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.lhd.tams.module.student.model.data.StudentDO;
import com.lhd.tams.module.student.model.dto.StudentSaveDTO;
import com.lhd.tams.module.student.model.vo.StudentListVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public abstract class AbstractStudentConverter {

    public static AbstractStudentConverter INSTANCE = Mappers.getMapper(AbstractStudentConverter.class);

    public abstract Page<StudentListVO> doPage2ListVoPage(IPage<StudentDO> doPage);

    public abstract List<StudentListVO> doList2ListVoList(List<StudentDO> doList);

    public abstract StudentListVO do2ListVO(StudentDO dataObj);

    public abstract StudentDO saveDto2DO(StudentSaveDTO saveDTO);

}
