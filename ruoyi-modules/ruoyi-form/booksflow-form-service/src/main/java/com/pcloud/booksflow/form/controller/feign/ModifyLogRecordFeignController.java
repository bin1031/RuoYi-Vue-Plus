package com.pcloud.booksflow.form.controller.feign;

import com.pcloud.booksflow.form.api.constant.BaseConstant;
import com.pcloud.booksflow.form.api.dto.ModifyLogRecordDTO;
import com.pcloud.booksflow.form.feign.ModifyLogRecordFeignClient;
import com.pcloud.booksflow.form.service.ModifyLogRecordService;
import com.pcloud.booksflow.form.utils.TenantHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * ModifyLogRecord Controller 实现增删改查接口
 *
 * @author 李郑伟
 */
@RestController
@RequestMapping(BaseConstant.CONTEXT_PATH + "formService/modify-log-record")
public class ModifyLogRecordFeignController implements ModifyLogRecordFeignClient {

    @Autowired
    private ModifyLogRecordService modifyLogRecordService;

    @Override
    public Integer batchCreate(Long agentId, List<ModifyLogRecordDTO> dtos) {
        return TenantHelper.dynamic(agentId.toString(), () -> modifyLogRecordService.batchCreate(dtos));
    }

}