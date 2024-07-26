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

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/**
 * app 设备业务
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
     * 添加设备
     * @param bo 传参用户id 分布id 设备编码
     * @return
     */
    @GetMapping("/bindDevice")
    public R<Boolean> bindDevice(EqAppHomeBo bo){
        if (bo.getEquipmentCode() == null) throw new ServiceException("设备编码不能为空");
        if (bo.getUserId() == null) throw new ServiceException("用户ID不能为空");
        if (bo.getAreaId() == null) throw new ServiceException("分布ID不能为空");
        //从iot平台设置用户绑定 并获取设备信息
        EqEquipmentBo eqEquipmentBo = new EqEquipmentBo();
        eqEquipmentBo.setEquipmentCode(bo.getEquipmentCode());
        eqEquipmentBo.setUserId(bo.getUserId());
        eqEquipmentBo.setAreaId(bo.getAreaId());
        return R.ok(eqEquipmentService.bindDevice(eqEquipmentBo));
    }

    /**
     * 控制设备 门 灯光 控制
     * 传参设备编码
     */
    @GetMapping("/operate")
    public R<String> operate(EqDeviceCmdBo bo){
        if (bo.getEquipmentCode() == null) throw new ServiceException("设备编码不能为空");
        if (bo.getOperateType() == 0) throw new ServiceException("操作类型不能为0");
        if (bo.getUserId() == null) throw new ServiceException("用户ID不能为空");
        return R.ok(eqEquipmentService.operate(bo));
    }

    /**
     * 设备设置 门 灯光 红外 弹力 提醒等设置
     * @param bo
     * @return
     */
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
    @GetMapping("/getDeviceMsg")
    public R<EqEquipmentStatusVo> getDeviceMsg(EqAppHomeBo bo){
        if (bo.getEquipmentCode() == null) throw new ServiceException("设备编码不能为空");
        return R.ok(eqEquipmentService.getDeviceMsg(bo));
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
        Date createTime = eqEquipmentLogBo.getCreateTime();
        if (createTime == null) {
            createTime = new Date();
            eqEquipmentLogBo.setCreateTime(createTime);
        }
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        // 格式化当前时间
        String formattedDate = dateFormat.format(createTime);
        String[] timeStr = formattedDate.split(" ");
        eqEquipmentLogBo.setCreatedYearDay(timeStr[0]);//年月日
        eqEquipmentLogBo.setCreatedHourSecond(timeStr[1]);//时分秒
        //星期
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(createTime);
        int dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK);
        eqEquipmentLogBo.setDayOfWeek(dayOfWeek - 1);// Calendar类中星期日为1，星期一为2，依此类推

        logService.insertByBo(eqEquipmentLogBo);
    }

}

