package com.lhd.tams.module.student.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.lhd.tams.common.base.BaseController;
import com.lhd.tams.common.model.ApiResult;
import com.lhd.tams.module.student.model.dto.StudentPageQuery;
import com.lhd.tams.module.student.model.dto.StudentSaveDTO;
import com.lhd.tams.module.student.model.vo.StudentListVO;
import com.lhd.tams.module.student.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "学员")
@RequestMapping("student")
@RestController
public class StudentController extends BaseController {

    @Autowired
    private StudentService studentService;

    @Operation(summary = "分页列表")
    @GetMapping
    public ResponseEntity<ApiResult<IPage<StudentListVO>>> pageStudent(StudentPageQuery pageQuery) {

        return success(studentService.pageStudent(pageQuery));
    }

    @Operation(summary = "参照列表")
    @GetMapping("list/ref")
    public ResponseEntity<ApiResult<List<StudentListVO>>> refList() {

        return success(studentService.refList());
    }

    @Operation(summary = "详情")
    @GetMapping("{id}")
    public ResponseEntity<ApiResult<StudentListVO>> getStudentById(@PathVariable("id") Long id) {

        return success(studentService.getStudentById(id));
    }

    @Operation(summary = "新增")
    @PostMapping
    public ResponseEntity<ApiResult<?>> saveStudent(@Validated @RequestBody StudentSaveDTO saveDTO) {
        return successOrFail(studentService.saveStudent(saveDTO));
    }

    @Operation(summary = "修改")
    @PutMapping("{id}")
    public ResponseEntity<ApiResult<?>> updateStudentById(@PathVariable("id") Long id, @Validated @RequestBody StudentSaveDTO saveDTO) {
        return successOrFail(studentService.updateStudentById(id, saveDTO));
    }

    @Operation(summary = "停启用")
    @PutMapping("{id}/enable-state/{enableState}")
    public ResponseEntity<ApiResult<?>> updateStudentEnableStateById(@PathVariable("id") Long id, @PathVariable("enableState") Integer enableState) {

        return successOrFail(studentService.updateStudentEnableStateById(id, enableState));
    }
}
