package org.dromara.md.form.controller.feign;

import org.dromara.md.form.api.constant.BaseConstant;
import org.dromara.md.form.api.dto.ModifyLogRecordDTO;
import org.dromara.md.form.feign.ModifyLogRecordFeignClient;
import org.dromara.md.form.service.ModifyLogRecordService;
import org.dromara.common.tenant.helper.TenantHelper;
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
