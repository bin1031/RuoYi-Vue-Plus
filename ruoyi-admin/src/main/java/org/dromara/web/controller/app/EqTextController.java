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

import java.util.*;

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
            MessageUtils.message("noinit.name0"),
            MessageUtils.message("noinit.name1"),
            MessageUtils.message("noinit.name2"),
            MessageUtils.message("noinit.name3"),
            MessageUtils.message("noinit.name4"),
            MessageUtils.message("noinit.name5"),
            MessageUtils.message("noinit.name6"),
            MessageUtils.message("noinit.name7"),
            MessageUtils.message("noinit.name8"),
            MessageUtils.message("noinit.name9"),
            MessageUtils.message("noinit.name10"),
            MessageUtils.message("noinit.name11"),
            MessageUtils.message("noinit.name12"),
            MessageUtils.message("noinit.name13"),
            MessageUtils.message("noinit.name14"),
            MessageUtils.message("noinit.name15"),
            MessageUtils.message("noinit.name16"),
            MessageUtils.message("noinit.name17"),
            MessageUtils.message("noinit.name18")
        );
        return R.ok(list);
    }

    /**
     * 固定字段文本输出
     * @return
     */
    @GetMapping("/allText")
    public R<Map<String,List<String>>> allText(){
        Map<String, List<String>> result = new HashMap<>();
        result.put("login",Arrays.asList(
            MessageUtils.message("login.name0"),
            MessageUtils.message("login.name1"),
            MessageUtils.message("login.name2"),
            MessageUtils.message("login.name3"),
            MessageUtils.message("login.name4")
        ));
        result.put("register",Arrays.asList(
            MessageUtils.message("register.name0"),
            MessageUtils.message("register.name1"),
            MessageUtils.message("register.name2"),
            MessageUtils.message("register.name3"),
            MessageUtils.message("register.name4")
        ));
        result.put("registerSuccess",Arrays.asList(
            MessageUtils.message("registerSuccess.name0"),
            MessageUtils.message("registerSuccess.name1"),
            MessageUtils.message("registerSuccess.name2"),
            MessageUtils.message("registerSuccess.name3")
        ));
        result.put("homepage",Arrays.asList(
            MessageUtils.message("homepage.name0"),
            MessageUtils.message("homepage.name1"),
            MessageUtils.message("homepage.name2"),
            MessageUtils.message("homepage.name3")
        ));
        result.put("warningClose",Arrays.asList(
            MessageUtils.message("warningClose.name0"),
            MessageUtils.message("warningClose.name1"),
            MessageUtils.message("warningClose.name2")
        ));
        result.put("add",Arrays.asList(
            MessageUtils.message("add.name0"),
            MessageUtils.message("add.name1"),
            MessageUtils.message("add.name2"),
            MessageUtils.message("add.name3")
        ));
        result.put("addSuccess",Arrays.asList(
            MessageUtils.message("addSuccess.name0"),
            MessageUtils.message("addSuccess.name1"),
            MessageUtils.message("addSuccess.name2")
        ));
        result.put("addFailure",Arrays.asList(
            MessageUtils.message("addFailure.name0"),
            MessageUtils.message("addFailure.name1"),
            MessageUtils.message("addFailure.name2"),
            MessageUtils.message("addFailure.name3")
        ));
        result.put("detail",Arrays.asList(
            MessageUtils.message("detail.name0"),
            MessageUtils.message("detail.name1"),
            MessageUtils.message("detail.name2"),
            MessageUtils.message("detail.name3"),
            MessageUtils.message("detail.name4"),
            MessageUtils.message("detail.name5"),
            MessageUtils.message("detail.name6"),
            MessageUtils.message("detail.name7"),
            MessageUtils.message("detail.name8"),
            MessageUtils.message("detail.name9"),
            MessageUtils.message("detail.name10"),
            MessageUtils.message("detail.name11"),
            MessageUtils.message("detail.name12"),
            MessageUtils.message("detail.name13"),
            MessageUtils.message("detail.name14"),
            MessageUtils.message("detail.name15"),
            MessageUtils.message("detail.name16"),
            MessageUtils.message("detail.name17"),
            MessageUtils.message("detail.name18")
        ));
        result.put("countdown",Arrays.asList(
            MessageUtils.message("countdown.name0"),
            MessageUtils.message("countdown.name1"),
            MessageUtils.message("countdown.name2")
        ));
        result.put("log",Arrays.asList(
            MessageUtils.message("log.name0"),
            MessageUtils.message("log.name1"),
            MessageUtils.message("log.name2"),
            MessageUtils.message("log.name3"),
            MessageUtils.message("log.name4"),
            MessageUtils.message("log.name5"),
            MessageUtils.message("log.name6"),
            MessageUtils.message("log.name7"),
            MessageUtils.message("log.name8"),
            MessageUtils.message("log.name9"),
            MessageUtils.message("log.name10")
        ));

        result.put("checkcode",Arrays.asList(
            MessageUtils.message("checkcode.name0"),
            MessageUtils.message("checkcode.name1"),
            MessageUtils.message("checkcode.name2"),
            MessageUtils.message("checkcode.name3")
        ));

        result.put("clearcode",Arrays.asList(
            MessageUtils.message("clearcode.name0"),
            MessageUtils.message("clearcode.name1"),
            MessageUtils.message("clearcode.name2"),
            MessageUtils.message("clearcode.name3"),
            MessageUtils.message("clearcode.name4"),
            MessageUtils.message("clearcode.name5")
        ));

        result.put("offDetail",Arrays.asList(
            MessageUtils.message("offDetail.name0"),
            MessageUtils.message("offDetail.name1")
        ));


        result.put("set",Arrays.asList(
            MessageUtils.message("set.name0"),
            MessageUtils.message("set.name1"),
            MessageUtils.message("set.name2"),
            MessageUtils.message("set.name3"),
            MessageUtils.message("set.name4"),
            MessageUtils.message("set.name5"),
            MessageUtils.message("set.name6"),
            MessageUtils.message("set.name7"),
            MessageUtils.message("set.name8"),
            MessageUtils.message("set.name9"),
            MessageUtils.message("set.name10"),
            MessageUtils.message("set.name11"),
            MessageUtils.message("set.name12"),
            MessageUtils.message("set.name13"),
            MessageUtils.message("set.name14"),
            MessageUtils.message("set.name15"),
            MessageUtils.message("set.name16"),
            MessageUtils.message("set.name17"),
            MessageUtils.message("set.name18"),
            MessageUtils.message("set.name19"),
            MessageUtils.message("set.name20"),
            MessageUtils.message("set.name21")
        ));


        result.put("setCommon",Arrays.asList(
            MessageUtils.message("setCommon.detail"),
            MessageUtils.message("setCommon.add"),
            MessageUtils.message("setCommon.edit"),
            MessageUtils.message("setCommon.delete"),
            MessageUtils.message("setCommon.alert"),
            MessageUtils.message("setCommon.cancel"),
            MessageUtils.message("setCommon.confirm")
        ));

        result.put("noinit",Arrays.asList(
            MessageUtils.message("noinit.name0"),
            MessageUtils.message("noinit.name1"),
            MessageUtils.message("noinit.name2"),
            MessageUtils.message("noinit.name3"),
            MessageUtils.message("noinit.name4"),
            MessageUtils.message("noinit.name5"),
            MessageUtils.message("noinit.name6"),
            MessageUtils.message("noinit.name7"),
            MessageUtils.message("noinit.name8"),
            MessageUtils.message("noinit.name9"),
            MessageUtils.message("noinit.name10"),
            MessageUtils.message("noinit.name11"),
            MessageUtils.message("noinit.name12"),
            MessageUtils.message("noinit.name13"),
            MessageUtils.message("noinit.name14"),
            MessageUtils.message("noinit.name15"),
            MessageUtils.message("noinit.name16"),
            MessageUtils.message("noinit.name17"),
            MessageUtils.message("noinit.name18")
        ));

        result.put("setEqname",Arrays.asList(
            MessageUtils.message("setEqname.name0"),
            MessageUtils.message("setEqname.name1"),
            MessageUtils.message("setEqname.name2"),
            MessageUtils.message("setEqname.name3"),
            MessageUtils.message("setEqname.name4")
        ));

        result.put("setEqarea",Arrays.asList(
            MessageUtils.message("setEqarea.name0"),
            MessageUtils.message("setEqarea.name1"),
            MessageUtils.message("setEqarea.name2")
        ));


        result.put("setRebound",Arrays.asList(
            MessageUtils.message("setRebound.name0"),
            MessageUtils.message("setRebound.name1"),
            MessageUtils.message("setRebound.name2"),
            MessageUtils.message("setRebound.name3")
        ));

        result.put("setZone",Arrays.asList(
            MessageUtils.message("setZone.name0"),
            MessageUtils.message("setZone.name1")
        ));

        result.put("setWifi",Arrays.asList(
            MessageUtils.message("setWifi.name0"),
            MessageUtils.message("setWifi.name1"),
            MessageUtils.message("setWifi.name2"),
            MessageUtils.message("setWifi.name3"),
            MessageUtils.message("setWifi.name4"),
            MessageUtils.message("setWifi.name5"),
            MessageUtils.message("setWifi.name6")
        ));

        return R.ok(result);
    }


}

