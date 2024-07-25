package org.dromara.web.controller.app;

import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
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

/**
 * app首页
 *
 * @author Lion Li
 * @date 2024-07-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/app/device")
public class EqDeviceController extends BaseController {

    private final IEqAreaService eqAreaService;

    private final IEqEquipmentService eqEquipmentService;

    private final IEqEquipmentLogService logService;

    private final IEqShareService shareService;
    private final ISysUserService userService;



    /** todo
     * 控制设备 0关 1停 2开
     * 传参设备编码
     */
    @GetMapping("/operate")
    public R<String> operate(EqDeviceCmdBo bo){
        if (bo.getEquipmentCode() == null) throw new ServiceException("设备编码不能为空");
        if (bo.getOperateType() == 0) throw new ServiceException("操作类型不能为0");
        if (bo.getUserId() == null) throw new ServiceException("用户ID不能为空");
        return R.ok(eqEquipmentService.operate(bo));
    }

    @GetMapping("/setting")
    public R<String> setting(EqDeviceSetBo bo){
        if (bo.getEquipmentCode() == null) throw new ServiceException("设备编码不能为空");
        if (bo.getOperateType() == 0) throw new ServiceException("操作类型不能为0");
        if (bo.getUserId() == null) throw new ServiceException("用户ID不能为空");
        return R.ok(eqEquipmentService.setting(bo));
    }

    /**
     * 设备详情
     * 传参 设备id
     */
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

