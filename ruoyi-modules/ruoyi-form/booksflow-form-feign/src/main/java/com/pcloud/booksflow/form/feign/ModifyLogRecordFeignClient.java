package com.pcloud.booksflow.form.feign;

import com.pcloud.booksflow.form.api.constant.BaseConstant;
import com.pcloud.booksflow.form.api.dto.ModifyLogRecordDTO;
import io.swagger.annotations.Api;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * 修改日志记录 Feign 客户端
 */
@Api(tags = "openfeign-修改日志记录")
@FeignClient(name = BaseConstant.ServiceName, path = BaseConstant.CONTEXT_PATH + "formService/modify-log-record")
public interface ModifyLogRecordFeignClient {

    /**
     * 批量创建修改日志记录
     *
     * @param dtos 修改日志记录DTO对象列表
     * @return 创建条数
     */
    @PostMapping("/batchCreate")
    Integer batchCreate(@RequestParam("agent_id") Long agentId,  @RequestBody List<ModifyLogRecordDTO> dtos);


}