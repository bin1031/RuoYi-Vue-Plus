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
import org.dromara.web.service.*;
import org.dromara.web.domain.bo.EqAppHomeBo;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * app首页
 *
 * @author Lion Li
 * @date 2024-07-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/app/home")
public class EqHomeController extends BaseController {

    private final IEqAreaService eqAreaService;

    private final IEqEquipmentService eqEquipmentService;

    private final IEqEquipmentLogService logService;

    private final IEqShareService shareService;
    private final ISysUserService userService;

    /**
     * 查询家庭主体
     */
    @GetMapping("/familyList")
    public  R<List<EqShareVo>> familyList(){
        Long userId = LoginHelper.getUserId();
        SysUserVo sysUserVo = userService.selectUserById(userId);
        EqShareVo firstVo = new EqShareVo();
        firstVo.setSharedUserId(sysUserVo.getUserId());//为了方便前端操作 统一放在被分享者字段中
        firstVo.setSharedUserName(sysUserVo.getNickName());

        EqShareBo bo = new EqShareBo();
        bo.setSharedUserId(userId);
        List<EqShareVo> eqShareVos = shareService.queryList(bo);
        eqShareVos.add(0,firstVo);

        return R.ok(eqShareVos);
    }

    /**
     * 查询指定用户下分布列表
     */
    @GetMapping("/areaList")
    public  R<List<EqAreaVo>> areaList(EqAreaBo bo){
        if (bo.getUserId() == null) throw new ServiceException("用户ID不能为空");
        return R.ok(eqAreaService.queryList(bo));
    }

    /** todo
     * 首页查看设备列表
     */
    @GetMapping("/list")
    public TableDataInfo<EqEquipmentVo> list(EqAppHomeBo bo, PageQuery pageQuery){
        if (bo.getUserId() == null) throw new ServiceException("用户ID不能为空");
        //TODO 下面返回的状态可能会修改成实时状态
        EqEquipmentBo eqEquipmentBo = new EqEquipmentBo();
        eqEquipmentBo.setCreateBy(bo.getUserId());
        return eqEquipmentService.queryPageList(eqEquipmentBo, pageQuery); //在设备表中增加了分布id
    }

    /** todo
     * 控制设备 0关 1停 2开
     * 传参设备编码
     */
    @GetMapping("/operate")
    public R<String> operate(EqAppHomeBo bo){
        if (bo.getEquipmentCode() == null) throw new ServiceException("设备编码不能为空");
        if (bo.getOperateType() == 0) throw new ServiceException("操作类型不能为0");
        if (bo.getUserId() == null) throw new ServiceException("用户ID不能为空");
        return R.ok(eqEquipmentService.operate(bo));
    }

    /**
     * 设备详情
     * 传参 设备id
     */
    @GetMapping("/info")
    public R<EqEquipmentVo> info(EqAppHomeBo bo){
        if (bo.getEquipmentId() == null) throw new ServiceException("设备ID不能为空");
        return R.ok(eqEquipmentService.queryById(bo.getEquipmentId()));
    }

    /** todo
     * 添加设备
     * @param bo 传参用户id 分布id 设备编码
     * @return
     */
    @GetMapping("/add")
    public R<Boolean> add(EqAppHomeBo bo){
        if (bo.getEquipmentCode() == null) throw new ServiceException("设备编码不能为空");
        if (bo.getUserId() == null) throw new ServiceException("用户ID不能为空");
        if (bo.getAreaId() == null) throw new ServiceException("分布ID不能为空");
        //从iot平台设置用户绑定 并获取设备信息
        EqEquipmentBo eqEquipmentBo = new EqEquipmentBo();
        eqEquipmentBo.setEquipmentCode(bo.getEquipmentCode());
//        eqEquipmentBo.setUserId(bo.getUserId());
//        eqEquipmentBo.setAreaId(bo.getAreaId());
        //TODO 未完
        return R.ok(eqEquipmentService.insertByBo(eqEquipmentBo));
    }

    /**
     *
     * 删除设备
     * 传参设备id
     */
    @GetMapping("/delete")
    public R<Boolean> delete(EqAppHomeBo bo){
        if (bo.getEquipmentId() == null) throw new ServiceException("设备ID不能为空");
        Long userId = LoginHelper.getUserId();
        if (!userId.equals(bo.getUserId())){
            return R.fail("删除失败，设备不属于当前用户");
        }
        return R.ok(eqEquipmentService.deleteWithValidByIds(Collections.singletonList(bo.getEquipmentId()),Boolean.FALSE));
    }


    /**
     * 密码已验证
     * @param bo
     * @return
     */
    @GetMapping("/checkPassword")
    public R<Boolean> checkPassword(EqAppHomeBo bo){
        //密码验证
        if (bo.getUserId()==null||bo.getPassword()== null) throw new ServiceException("用户ID或密码不能为空");
        SysUserVo sysUserVo = userService.selectUserById(bo.getUserId());
        if (sysUserVo == null) throw new ServiceException("用户不存在");
        return R.ok(BCrypt.checkpw(bo.getPassword(), sysUserVo.getPassword()));
//        return R.ok(BCrypt.hashpw(bo.getPassword()).equals(sysUserVo.getPassword()));
    }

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

    /** todo
     * 设备状态实时获取
     * @param bo
     * @return
     */
    @GetMapping("/getDeviceStatus")
    public R<EqEquipmentStatusVo> getDeviceStatus(EqAppHomeBo bo){
        EqEquipmentStatusVo result = new EqEquipmentStatusVo();


        return R.ok(result);
    }


    /**
     * 获取日志
     * @param bo
     * @param pageQuery
     * @return
     */
    @GetMapping("/getDeviceLogs")
    public TableDataInfo<EqEquipmentLogVo> getDeviceLogs(EqAppHomeBo bo,PageQuery pageQuery){
        EqEquipmentLogBo eqEquipmentLogBo = new EqEquipmentLogBo();
        eqEquipmentLogBo.setEquipmentId(bo.getEquipmentId());
        return logService.queryPageList(eqEquipmentLogBo, pageQuery);
    }

    /**
     * 保存日志
     * @param eqEquipmentLogBo
     */
    @GetMapping("/saveDeviceLogs")
    public void saveDeviceLogs(EqEquipmentLogBo eqEquipmentLogBo){
        logService.insertByBo(eqEquipmentLogBo);
    }

}

