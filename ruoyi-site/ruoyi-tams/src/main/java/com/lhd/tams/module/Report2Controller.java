package com.lhd.tams.module;

import com.lhd.tams.common.base.BaseController;
import com.lhd.tams.common.model.ApiResult;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


/**
 * 测试feign 用的，后面删除
 */
@Tag(name = "报表")
@RequestMapping()
@RestController
public class Report2Controller extends BaseController {

    @Autowired
    private TenantRpc tenantRpc;

    //todo 测试rpc、然后在测试免权限rpc、在测试传递租户信息、用户信息、链路追踪id

    @GetMapping("/resource/sms/code")
    public ResponseEntity<ApiResult<Object>> getReportTeacherCount() {
        return success(tenantRpc.emailCode());
    }

    @GetMapping("/system/client/{id}")
    public ResponseEntity<ApiResult<Object>> getReportTeacherCount2(@PathVariable Long id) {
        return success(tenantRpc.getInfo(id));
    }

}
