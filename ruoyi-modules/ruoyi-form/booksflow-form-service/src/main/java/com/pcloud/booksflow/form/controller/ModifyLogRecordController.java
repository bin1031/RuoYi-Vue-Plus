package com.pcloud.booksflow.form.controller;

import com.pcloud.booksflow.form.api.constant.BaseConstant;
import com.pcloud.booksflow.form.api.dto.ModifyLogRecordDTO;
import com.pcloud.booksflow.form.mybatis.entity.ModifyLogRecord;
import com.pcloud.booksflow.form.service.ModifyLogRecordService;
import com.pcloud.common.dto.ResponseDto;
import com.pcloud.common.page.PageBeanNew;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * ModifyLogRecord Controller 实现增删改查接口
 *
 * @author 李郑伟
 */
@Api(tags = "修改日志记录")
@RestController
@RequestMapping(BaseConstant.CONTEXT_PATH + "modify-log-record")
public class ModifyLogRecordController {

    @Autowired
    private ModifyLogRecordService modifyLogRecordService;

    /**
     * 批量创建修改日志记录
     *
     * @param modifyLogRecordDTOs 修改日志记录DTO对象列表
     * @return 创建条数
     */
    @ApiOperation("批量创建修改日志记录，最大1000条")
    @PostMapping("/batchCreate")
    public ResponseDto<Integer> batchCreate(@Validated @RequestBody List<ModifyLogRecordDTO> modifyLogRecordDTOs) {
        return new ResponseDto<>(modifyLogRecordService.batchCreate(modifyLogRecordDTOs));
    }

    /**
     * 获取修改日志记录列表
     *
     * @param entityType 实体类型
     * @return 修改日志记录列表
     */
    @ApiOperation("获取修改日志记录列表")
    @GetMapping("/page")
    public ResponseDto<PageBeanNew<ModifyLogRecord>> page(@RequestParam(required = false, defaultValue = "project") String entityType,
                                                                      @RequestParam String entityId,
                                                                      @RequestParam(required = false) String formCode,
                                                                      @RequestParam(value = "currentPage", defaultValue = "0") Integer currentPage,
                                                                      @RequestParam(value = "numPerPage", defaultValue = "10") Integer numPerPage) {
        return new ResponseDto<>(modifyLogRecordService.listByEntityType(entityType, entityId, formCode,currentPage, numPerPage));
    }

}