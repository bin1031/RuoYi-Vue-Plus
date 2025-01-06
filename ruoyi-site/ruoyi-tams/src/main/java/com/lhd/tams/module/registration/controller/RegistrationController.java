package com.lhd.tams.module.registration.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.lhd.tams.common.base.BaseController;
import com.lhd.tams.common.model.ApiResult;
import com.lhd.tams.module.registration.model.dto.RegistrationPageQuery;
import com.lhd.tams.module.registration.model.dto.RegistrationSaveDTO;
import com.lhd.tams.module.registration.model.vo.RegistrationListVO;
import com.lhd.tams.module.registration.service.RegistrationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@Tag(name = "上课统计")
@RequestMapping("registration")
@RestController
public class RegistrationController extends BaseController {

    @Autowired
    private RegistrationService registrationService;

    @Operation(summary = "求和列表")
    @PostMapping("sum")
    public ResponseEntity<ApiResult<List<RegistrationListVO>>> listRegistration(@RequestBody RegistrationPageQuery query) {
        if (StringUtils.hasLength(query.getStartClassTime())) {
            query.setStartClassTime(query.getStartClassTime() + " 00:00:00");
        }
        if (StringUtils.hasLength(query.getEndClassTime())) {
            query.setEndClassTime(query.getEndClassTime() + " 23:59:59");
        }
        return success(registrationService.listRegistration(query));
    }

    @Operation(summary = "导出excel")
    @PostMapping("sum/excel")
    public void listRegistrationExcel(HttpServletResponse response, @RequestBody RegistrationPageQuery query) throws IOException {
//
//
//        String filename = (StringUtils.isEmpty(dto.getFilename()) ? "课表" : dto.getFilename()) + ".xlsx";
//        response.reset();
//        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
//        response.setHeader("Content-Disposition", "attachment;filename=" + new String(filename.getBytes(), StandardCharsets.ISO_8859_1));
//
//        workbook.write(response.getOutputStream());
//        response.flushBuffer();
//
//        workbook.close();
    }


    @Operation(summary = "分页列表")
    @PostMapping("page")
    public ResponseEntity<ApiResult<IPage<RegistrationListVO>>> pageRegistration(@RequestBody RegistrationPageQuery pageQuery) {

        return success(registrationService.pageRegistration(pageQuery));
    }

    @Operation(summary = "参照列表")
    @GetMapping("list/ref")
    public ResponseEntity<ApiResult<List<RegistrationListVO>>> refList() {

        return success(registrationService.refList());
    }

    @Operation(summary = "详情")
    @GetMapping("{id}")
    public ResponseEntity<ApiResult<RegistrationListVO>> getRegistrationById(@PathVariable("id") Long id) {

        return success(registrationService.getRegistrationById(id));
    }

    @Operation(summary = "新增")
    @PostMapping
    public ResponseEntity<ApiResult<?>> saveRegistration(@Validated @RequestBody RegistrationSaveDTO saveDTO) {
        return successOrFail(registrationService.saveRegistration(saveDTO));
    }

    @Operation(summary = "修改")
    @PutMapping("{id}")
    public ResponseEntity<ApiResult<?>> updateRegistrationById(@PathVariable("id") Long id, @Validated @RequestBody RegistrationSaveDTO saveDTO) {
        return successOrFail(registrationService.updateRegistrationById(id, saveDTO));
    }

    @Operation(summary = "停启用")
    @PutMapping("{id}/enable-state/{enableState}")
    public ResponseEntity<ApiResult<?>> updateRegistrationEnableStateById(@PathVariable("id") Long id, @PathVariable("enableState") Integer enableState) {

        return successOrFail(registrationService.updateRegistrationEnableStateById(id, enableState));
    }
}
