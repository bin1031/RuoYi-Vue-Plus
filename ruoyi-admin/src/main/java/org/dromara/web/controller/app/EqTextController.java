package org.dromara.web.controller.app;

import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.utils.MessageUtils;
import org.dromara.common.web.core.BaseController;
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


    /**
     * 用户协议和隐私协议
     * @return
     */
    @GetMapping("/protocol")
    public R<Map<String,List<String>>> protocol(){
        Map<String, List<String>> result = new HashMap<>();

        //《登录》login
        result.put("protocol",Arrays.asList(
            MessageUtils.message("protocol.user"),
            MessageUtils.message("protocol.personal")
        ));
        return R.ok(result);
    }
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
            MessageUtils.message("noinit.name18"),
            MessageUtils.message("noinit.name19"),
            MessageUtils.message("noinit.name20")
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

        //《登录》login
        result.put("login",Arrays.asList(
            MessageUtils.message("login.name0"),
            MessageUtils.message("login.name1"),
            MessageUtils.message("login.name2"),
            MessageUtils.message("login.name3"),
            MessageUtils.message("login.name4"),
            MessageUtils.message("login.name5"),
            MessageUtils.message("login.name6"),
            MessageUtils.message("login.name7"),
            MessageUtils.message("login.name8"),
            MessageUtils.message("login.name9"),
            MessageUtils.message("login.name10"),
            MessageUtils.message("login.name11"),
            MessageUtils.message("login.name12"),
            MessageUtils.message("login.name13"),
            MessageUtils.message("login.name14")
        ));

        //《注册》register
        result.put("register",Arrays.asList(
            MessageUtils.message("register.name0"),
            MessageUtils.message("register.name1"),
            MessageUtils.message("register.name2"),
            MessageUtils.message("register.name3"),
            MessageUtils.message("register.name4"),
            MessageUtils.message("register.name5")
        ));

        //《注册成功》registerSuccess
        result.put("registerSuccess",Arrays.asList(
            MessageUtils.message("registerSuccess.name0"),
            MessageUtils.message("registerSuccess.name1"),
            MessageUtils.message("registerSuccess.name2"),
            MessageUtils.message("registerSuccess.name3")
        ));

        //《首页》homepage
        result.put("homepage",Arrays.asList(
            MessageUtils.message("homepage.name0"),
            MessageUtils.message("homepage.name1"),
            MessageUtils.message("homepage.name2"),
            MessageUtils.message("homepage.name3"),
            MessageUtils.message("homepage.name4"),
            MessageUtils.message("homepage.name5"),
            MessageUtils.message("homepage.name6"),
            MessageUtils.message("homepage.name7"),
            MessageUtils.message("homepage.name8"),
            MessageUtils.message("homepage.name9"),
            MessageUtils.message("homepage.name10"),
            MessageUtils.message("homepage.name11"),
            MessageUtils.message("homepage.name12"),
            MessageUtils.message("homepage.name13")
        ));

        //《关门提醒》warningClose
        result.put("warningClose",Arrays.asList(
            MessageUtils.message("warningClose.name0"),
            MessageUtils.message("warningClose.name1"),
            MessageUtils.message("warningClose.name2"),
            MessageUtils.message("warningClose.name3"),
            MessageUtils.message("warningClose.name4"),
            MessageUtils.message("warningClose.name5"),
            MessageUtils.message("warningClose.name6"),
            MessageUtils.message("warningClose.name7"),
            MessageUtils.message("warningClose.name8"),
            MessageUtils.message("warningClose.name9"),
            MessageUtils.message("warningClose.name10")
        ));

        //《添加设备》add
        result.put("add",Arrays.asList(
            MessageUtils.message("add.name0"),
            MessageUtils.message("add.name1"),
            MessageUtils.message("add.name2"),
            MessageUtils.message("add.name3")
        ));

        //《添加成功》addSuccess
        result.put("addSuccess",Arrays.asList(
            MessageUtils.message("addSuccess.name0"),
            MessageUtils.message("addSuccess.name1"),
            MessageUtils.message("addSuccess.name2")
        ));

        //《添加失败》addFailure
        result.put("addFailure",Arrays.asList(
            MessageUtils.message("addFailure.name0"),
            MessageUtils.message("addFailure.name1"),
//            MessageUtils.message("addFailure.name2"),
            MessageUtils.message("addFailure.name3")
        ));

        //《设备详情》detail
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
            MessageUtils.message("detail.name18"),
            MessageUtils.message("detail.name19"),
            MessageUtils.message("detail.name20"),
            MessageUtils.message("detail.name21"),
            MessageUtils.message("detail.name22"),
            MessageUtils.message("detail.name23"),
            MessageUtils.message("detail.name24"),
            MessageUtils.message("detail.name25"),
            MessageUtils.message("detail.name26"),
            MessageUtils.message("detail.name27"),
            MessageUtils.message("detail.name28"),
            MessageUtils.message("detail.name29")
        ));

        //《倒计时设置》countdown
        result.put("countdown",Arrays.asList(
            MessageUtils.message("countdown.name0"),
            MessageUtils.message("countdown.name1"),
            MessageUtils.message("countdown.name2")
        ));

        //《数据日志》log
        result.put("logStatus",Arrays.asList(
            MessageUtils.message("logStatus.name0"),
            MessageUtils.message("logStatus.name1"),
            MessageUtils.message("logStatus.name2"),
            MessageUtils.message("logStatus.name10"),
            MessageUtils.message("logStatus.name11"),
            MessageUtils.message("logStatus.name12"),
            MessageUtils.message("logStatus.name13"),
            MessageUtils.message("logStatus.name14"),
            MessageUtils.message("logStatus.name101"),
            MessageUtils.message("logStatus.name102"),
            MessageUtils.message("logStatus.name103"),
            MessageUtils.message("logStatus.name104"),
            MessageUtils.message("logStatus.name105"),
            MessageUtils.message("logStatus.name106"),
            MessageUtils.message("logStatus.name107"),
            MessageUtils.message("logStatus.name108"),
            MessageUtils.message("logStatus.name109"),
            MessageUtils.message("logStatus.name110"),
            MessageUtils.message("logStatus.name111"),
            MessageUtils.message("logStatus.name112"),
            MessageUtils.message("logStatus.name113"),
            MessageUtils.message("logStatus.name114")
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
            MessageUtils.message("log.name10"),
            MessageUtils.message("log.name11"),
            MessageUtils.message("log.name12"),
            MessageUtils.message("log.name13"),
            MessageUtils.message("log.name14"),
            MessageUtils.message("log.name15"),
            MessageUtils.message("log.name16")
        ));

        //《对码》clearcode
        result.put("checkcode",Arrays.asList(
            MessageUtils.message("checkcode.name0"),
            MessageUtils.message("checkcode.name1"),
            MessageUtils.message("checkcode.name2"),
            MessageUtils.message("checkcode.name3"),
            MessageUtils.message("checkcode.name4"),
            MessageUtils.message("checkcode.name5")
        ));

        //《清码》checkcode
        result.put("clearcode",Arrays.asList(
            MessageUtils.message("clearcode.name0"),
            MessageUtils.message("clearcode.name1"),
            MessageUtils.message("clearcode.name2"),
            MessageUtils.message("clearcode.name3"),
            MessageUtils.message("clearcode.name4"),
            MessageUtils.message("clearcode.name5"),
            MessageUtils.message("clearcode.name6"),
            MessageUtils.message("clearcode.name7"),
            MessageUtils.message("clearcode.name8"),
            MessageUtils.message("clearcode.name9")
        ));

        //《设备掉线详情》offDetail
        result.put("offDetail",Arrays.asList(
            MessageUtils.message("offDetail.name0"),
            MessageUtils.message("offDetail.name1")
        ));

        //《优化-设置》set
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
            MessageUtils.message("set.name21"),
            MessageUtils.message("set.name22"),
            MessageUtils.message("set.name23"),
            MessageUtils.message("set.name24"),
            MessageUtils.message("set.name25"),
            MessageUtils.message("set.name26"),
            MessageUtils.message("set.name27"),
            MessageUtils.message("set.name28"),
            MessageUtils.message("set.name29"),
            MessageUtils.message("set.name30"),
            MessageUtils.message("set.name31"),
            MessageUtils.message("set.name32"),
            MessageUtils.message("set.name33")
        ));

        //《通用》setCommon
        result.put("setCommon",Arrays.asList(
            MessageUtils.message("setCommon.detail"),
            MessageUtils.message("setCommon.add"),
            MessageUtils.message("setCommon.edit"),
            MessageUtils.message("setCommon.delete"),
            MessageUtils.message("setCommon.alert"),
            MessageUtils.message("setCommon.cancel"),
            MessageUtils.message("setCommon.confirm")
        ));

        //《未设置详情》noinit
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
            MessageUtils.message("noinit.name18"),
            MessageUtils.message("noinit.name19"),
            MessageUtils.message("noinit.name20")
        ));

        //《修改设备名称》setEqname
        result.put("setEqname",Arrays.asList(
            MessageUtils.message("setEqname.name0"),
            MessageUtils.message("setEqname.name1"),
            MessageUtils.message("setEqname.name2"),
            MessageUtils.message("setEqname.name3"),
            MessageUtils.message("setEqname.name4")
        ));

        //《设备位置修改》setEqarea
        result.put("setEqarea",Arrays.asList(
            MessageUtils.message("setEqarea.name0"),
            MessageUtils.message("setEqarea.name1"),
            MessageUtils.message("setEqarea.name2")
        ));

        //《反弹力设置》setRebound
        result.put("setRebound",Arrays.asList(
            MessageUtils.message("setRebound.name0"),
            MessageUtils.message("setRebound.name1"),
            MessageUtils.message("setRebound.name2"),
            MessageUtils.message("setRebound.name3")
        ));

        //《删除设备》setDelete
        result.put("setDelete",Arrays.asList(
            MessageUtils.message("setDelete.name0"),
            MessageUtils.message("setDelete.name1"),
            MessageUtils.message("setDelete.name2"),
            MessageUtils.message("setDelete.name3"),
            MessageUtils.message("setDelete.name4")
        ));

        //《时区设置》setZone
        result.put("setZone",Arrays.asList(
            MessageUtils.message("setZone.name0"),
            MessageUtils.message("setZone.name1"),
            MessageUtils.message("setZone.name2")
        ));

        //《wifi网络》setWifi
        result.put("setWifi",Arrays.asList(
            MessageUtils.message("setWifi.name0"),
            MessageUtils.message("setWifi.name1"),
            MessageUtils.message("setWifi.name2"),
            MessageUtils.message("setWifi.name3"),
            MessageUtils.message("setWifi.name4"),
            MessageUtils.message("setWifi.name5")
        ));

        //《设备共享》deviceShare
        result.put("deviceShare",Arrays.asList(
            MessageUtils.message("deviceShare.name0"),
            MessageUtils.message("deviceShare.name1"),
            MessageUtils.message("deviceShare.name2"),
            MessageUtils.message("deviceShare.name3"),
            MessageUtils.message("deviceShare.name4")
        ));

        //《我的》noinit
        result.put("my",Arrays.asList(
            MessageUtils.message("my.name0"),
            MessageUtils.message("my.name1"),
            MessageUtils.message("my.name2"),
            MessageUtils.message("my.name3"),
            MessageUtils.message("my.name4"),
            MessageUtils.message("my.name5"),
            MessageUtils.message("my.name6"),
            MessageUtils.message("my.name7")
        ));

        //《我的账号》account
        result.put("account",Arrays.asList(
            MessageUtils.message("account.name0"),
            MessageUtils.message("account.name1"),
            MessageUtils.message("account.name2"),
            MessageUtils.message("account.name3"),
            MessageUtils.message("account.name4"),
            MessageUtils.message("account.name5"),
            MessageUtils.message("account.name6"),
            MessageUtils.message("account.name7"),
            MessageUtils.message("account.name8"),
            MessageUtils.message("account.name9"),
            MessageUtils.message("account.name10"),
            MessageUtils.message("account.name11"),
            MessageUtils.message("account.name12"),
            MessageUtils.message("account.name13"),
            MessageUtils.message("account.name14"),
            MessageUtils.message("account.name15"),
            MessageUtils.message("account.name16")
        ));

        //《修改昵称》accountForm
        result.put("accountForm",Arrays.asList(
            MessageUtils.message("accountForm.name0"),
            MessageUtils.message("accountForm.name1"),
            MessageUtils.message("accountForm.name2"),
            MessageUtils.message("accountForm.name3"),
            MessageUtils.message("accountForm.name4"),
            MessageUtils.message("accountForm.name5"),
            MessageUtils.message("accountForm.name6"),
            MessageUtils.message("accountForm.name7"),
            MessageUtils.message("accountForm.name8"),
            MessageUtils.message("accountForm.name9"),
            MessageUtils.message("accountForm.name10"),
            MessageUtils.message("accountForm.name11"),
            MessageUtils.message("accountForm.name12"),
            MessageUtils.message("accountForm.name13"),
            MessageUtils.message("accountForm.name14"),
            MessageUtils.message("accountForm.name15"),
            MessageUtils.message("accountForm.name16"),
            MessageUtils.message("accountForm.name17"),
            MessageUtils.message("accountForm.name18"),
            MessageUtils.message("accountForm.name19"),
            MessageUtils.message("accountForm.name20"),
            MessageUtils.message("accountForm.name21"),
            MessageUtils.message("accountForm.name22"),
            MessageUtils.message("accountForm.name23"),
            MessageUtils.message("accountForm.name24"),
            MessageUtils.message("accountForm.name25")
        ));

        //《修改昵称》devForm
        result.put("devForm",Arrays.asList(
            MessageUtils.message("devForm.name0"),
            MessageUtils.message("devForm.name1"),
            MessageUtils.message("devForm.name2"),
            MessageUtils.message("devForm.name3"),
            MessageUtils.message("devForm.name4"),
            MessageUtils.message("devForm.name5"),
            MessageUtils.message("devForm.name6"),
            MessageUtils.message("devForm.name7"),
            MessageUtils.message("devForm.name8")
        ));

        //《分布管理》distribution
        result.put("distribution",Arrays.asList(
            MessageUtils.message("distribution.name0"),
            MessageUtils.message("distribution.name1")
        ));

        //《家庭管理》family
        result.put("family",Arrays.asList(
            MessageUtils.message("family.name0"),
            MessageUtils.message("family.name1"),
            MessageUtils.message("family.name2"),
            MessageUtils.message("family.name3"),
            MessageUtils.message("family.name4"),
            MessageUtils.message("family.name5")
        ));

        //《成员管理》familyDetail
        result.put("familyDetail",Arrays.asList(
            MessageUtils.message("familyDetail.name0"),
            MessageUtils.message("familyDetail.name1"),
            MessageUtils.message("familyDetail.name2"),
            MessageUtils.message("familyDetail.name3"),
            MessageUtils.message("familyDetail.name4"),
            MessageUtils.message("familyDetail.name5"),
            MessageUtils.message("familyDetail.name6"),
            MessageUtils.message("familyDetail.name7"),
            MessageUtils.message("familyDetail.name8"),
            MessageUtils.message("familyDetail.name9")
        ));

        //《设置语言》setLanguage
        result.put("setLanguage",Arrays.asList(
            MessageUtils.message("setLanguage.name0")
        ));

        //《配网》ble
        result.put("ble",Arrays.asList(
            MessageUtils.message("ble.name0"),
            MessageUtils.message("ble.name1"),
            MessageUtils.message("ble.name2"),
            MessageUtils.message("ble.name3"),
            MessageUtils.message("ble.name4"),
            MessageUtils.message("ble.name5"),
            MessageUtils.message("ble.name6"),
            MessageUtils.message("ble.name7"),
            MessageUtils.message("ble.name8"),
            MessageUtils.message("ble.name9"),
            MessageUtils.message("ble.name10"),
            MessageUtils.message("ble.name11"),
            MessageUtils.message("ble.name12"),
            MessageUtils.message("ble.name13"),
            MessageUtils.message("ble.name14"),
            MessageUtils.message("ble.name15"),
            MessageUtils.message("ble.name16"),
            MessageUtils.message("ble.name17"),
            MessageUtils.message("ble.name18"),
            MessageUtils.message("ble.name19"),
            MessageUtils.message("ble.name20"),
            MessageUtils.message("ble.name21"),
            MessageUtils.message("ble.name22"),
            MessageUtils.message("ble.name23"),
            MessageUtils.message("ble.name24"),
            MessageUtils.message("ble.name25"),
            MessageUtils.message("ble.name26"),
            MessageUtils.message("ble.name27"),
            MessageUtils.message("ble.name28"),
            MessageUtils.message("ble.name29"),
            MessageUtils.message("ble.name30"),
            MessageUtils.message("ble.name31"),
            MessageUtils.message("ble.name32"),
            MessageUtils.message("ble.name33"),
            MessageUtils.message("ble.name34"),
            MessageUtils.message("ble.name35"),
            MessageUtils.message("ble.name36"),
            MessageUtils.message("ble.name37"),
            MessageUtils.message("ble.name38"),
            MessageUtils.message("ble.name39"),
            MessageUtils.message("ble.name40"),
            MessageUtils.message("ble.name41"),
            MessageUtils.message("ble.name42"),
            MessageUtils.message("ble.name43"),
            MessageUtils.message("ble.name44"),
            MessageUtils.message("ble.name45"),
            MessageUtils.message("ble.name46"),
            MessageUtils.message("ble.name47"),
            MessageUtils.message("ble.name48"),
            MessageUtils.message("ble.name49"),
            MessageUtils.message("ble.name50"),
            MessageUtils.message("ble.name51"),
            MessageUtils.message("ble.name52"),
            MessageUtils.message("ble.name53"),
            MessageUtils.message("ble.name54"),
            MessageUtils.message("ble.name55"),
            MessageUtils.message("ble.name56"),
            MessageUtils.message("ble.name57"),
            MessageUtils.message("ble.name58"),
            MessageUtils.message("ble.name59"),
            MessageUtils.message("ble.name60"),
            MessageUtils.message("ble.name61"),
            MessageUtils.message("ble.name62"),
            MessageUtils.message("ble.name63"),
            MessageUtils.message("ble.name64"),
            MessageUtils.message("ble.name65"),
            MessageUtils.message("ble.name66"),
            MessageUtils.message("ble.name67"),
            MessageUtils.message("ble.name68"),
            MessageUtils.message("ble.name69"),
            MessageUtils.message("ble.name70"),
            MessageUtils.message("ble.name71"),
            MessageUtils.message("ble.name72"),
            MessageUtils.message("ble.name73"),
            MessageUtils.message("ble.name74")
        ));

        //email
        result.put("email",Arrays.asList(
            MessageUtils.message("email.name0"),
            MessageUtils.message("email.name1"),
            MessageUtils.message("email.name2"),
            MessageUtils.message("email.name3")
        ));

        //checkCodeStatusStr
        result.put("checkCodeStatusStr",Arrays.asList(
            MessageUtils.message("checkCodeStatusStr.name1"),
            MessageUtils.message("checkCodeStatusStr.name2"),
            MessageUtils.message("checkCodeStatusStr.name3"),
            MessageUtils.message("checkCodeStatusStr.name4"),
            MessageUtils.message("checkCodeStatusStr.name5")
        ));

        return R.ok(result);
    }


}

