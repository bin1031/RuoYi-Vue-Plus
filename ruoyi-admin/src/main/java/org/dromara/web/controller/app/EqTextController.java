package org.dromara.web.controller.app;

import cn.dev33.satoken.secure.BCrypt;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MessageUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.domain.vo.SysUserVo;
import org.dromara.system.service.ISysUserService;
import org.dromara.web.domain.bo.*;
import org.dromara.web.domain.vo.*;
import org.dromara.web.service.IEqAreaService;
import org.dromara.web.service.IEqEquipmentLogService;
import org.dromara.web.service.IEqEquipmentService;
import org.dromara.web.service.IEqShareService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * app 固定文本获取
 *
 * @author zzc
 * @date 2024-07-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/app/text")
public class EqTextController extends BaseController {

    private final IEqAreaService eqAreaService;

    private final IEqEquipmentService eqEquipmentService;

    private final IEqEquipmentLogService logService;

    private final IEqShareService shareService;
    private final ISysUserService userService;


    /**
     * 未设置设备详情页
     */
    @GetMapping("/noInitDevicePage")
    public R<List<String>> noInitDevicePage(){
        List<String> list = Arrays.asList(
            MessageUtils.message("route.detail1"),
            MessageUtils.message("route.detail2"),
            MessageUtils.message("route.detail3"),
            MessageUtils.message("route.detail4"),
            MessageUtils.message("route.detail5"),
            MessageUtils.message("route.detail6"),
            MessageUtils.message("route.detail7"),
            MessageUtils.message("route.detail8"),
            MessageUtils.message("route.detail9"),
            MessageUtils.message("route.detail10"),
            MessageUtils.message("route.detail11"),
            MessageUtils.message("route.detail12"),
            MessageUtils.message("route.detail13"),
            MessageUtils.message("route.detail14"),
            MessageUtils.message("route.detail15"),
            MessageUtils.message("route.detail16"),
            MessageUtils.message("route.detail17"),
            MessageUtils.message("route.detail18"),
            MessageUtils.message("route.detail19")
        );
        return R.ok(list);
    }


}

