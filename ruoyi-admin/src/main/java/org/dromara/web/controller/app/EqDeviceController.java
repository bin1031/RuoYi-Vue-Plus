package org.dromara.web.controller.app;

import cn.hutool.core.collection.CollUtil;
import jakarta.servlet.http.HttpServletRequest;

import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MessageUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.domain.vo.SysDictDataVo;
import org.dromara.system.domain.vo.SysUserVo;
import org.dromara.system.service.ISysDictTypeService;
import org.dromara.system.service.ISysUserService;
import org.dromara.web.device.iot.DeviceDto;
import org.dromara.web.domain.bo.*;
import org.dromara.web.domain.vo.*;
import org.dromara.web.service.*;
import org.springframework.util.CollectionUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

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

    private final HttpServletRequest request;



    private final IEqAreaService eqAreaService;

    private final IEqEquipmentService eqEquipmentService;

    private final IEqEquipmentLogService logService;

    private final ISysDictTypeService dictTypeService;
    private final IotService iotService;

    private final IEqShareService shareService;



    /**
     * 添加设备
     * @param bo 传参用户id 分布id 设备编码
     * @return
     */
    @GetMapping("/bindDevice")
    public R<Boolean> bindDevice(EqAppHomeBo bo){
        String equipmentCode = bo.getEquipmentCode();
        if (equipmentCode == null) throw new ServiceException("设备编码不能为空");
        if (bo.getUserId() == null) throw new ServiceException("用户ID不能为空");//分享用户要使用家庭主体的用户id
        return R.ok(eqEquipmentService.bindDevice(bo));
    }

    /**
     *
     * 删除设备
     * 传参设备id
     */
    @DeleteMapping("/delete")
    public R<Boolean> delete(EqAppHomeBo bo){
        if (bo.getEquipmentId() == null) throw new ServiceException("设备ID不能为空");
        Long userId = LoginHelper.getUserId();
        if (!userId.equals(bo.getUserId())){
            return R.fail("删除失败，设备不属于当前用户");
        }
        return R.ok(eqEquipmentService.deleteWithValidByIds(Collections.singletonList(bo.getEquipmentId()),Boolean.FALSE));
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
     * 设备状态实时获取
     * 传参 设备编码
     */
    @GetMapping("/getDeviceMsg")
    public R<EqEquipmentDetailVo> getDeviceMsg(EqAppHomeBo bo){
        if (bo.getEquipmentCode() == null) throw new ServiceException("设备编码不能为空");
        if (bo.getEquipmentId() == null) throw new ServiceException("设备ID不能为空");
        return R.ok(eqEquipmentService.getDeviceMsg(bo));
    }


    /**
     * 获取日志
     * @param bo
     * @param pageQuery
     * @return todo
     */
    @GetMapping("/getDeviceLogs")
    public Map<String, List<EqEquipmentLogVo>> getDeviceLogs(EqAppHomeBo bo,PageQuery pageQuery){
        if (bo.getEquipmentId() == null) throw new ServiceException("设备ID不能为空");
        String zoneId = bo.getZoneId();
        if (StringUtils.isEmpty(zoneId)) throw new ServiceException("时区zoneId(如 UTC+08:00)不能为空");
        /*if (StringUtils.isEmpty(zoneId)) throw new ServiceException("时区zoneId不能为空");
        List<SysDictDataVo> eqTimezoneType = dictTypeService.selectDictDataByType("eq_timezone_type");
        String finalZoneId = zoneId;
        List<SysDictDataVo> collect = eqTimezoneType.stream().filter(dictDataVo -> dictDataVo.getDictValue().equals(finalZoneId)).collect(Collectors.toList());
        if (CollUtil.isEmpty(collect)) throw new ServiceException("zoneId不正确："+zoneId);
        zoneId = collect.get(0).getRemark();*/
        if (zoneId.contains(" ")) zoneId = zoneId.replace(" ", "+");
        EqEquipmentLogBo eqEquipmentLogBo = new EqEquipmentLogBo();
        eqEquipmentLogBo.setEquipmentId(bo.getEquipmentId());
        TableDataInfo<EqEquipmentLogVo> data = logService.queryPageList(eqEquipmentLogBo, pageQuery);
        List<EqEquipmentLogVo> rows = data.getRows();
        if (CollUtil.isEmpty(rows)) return new HashMap<>();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String defaultZone = "UTC+08:00";
        String targetZone = zoneId;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        List<EqEquipmentLogVo> rowsData = rows.stream().peek(x -> {
            Integer status = x.getStatus();
            x.setLogStatus(MessageUtils.message("logStatus.name" + status));
            if(!defaultZone.equals(targetZone)){
                String dateTimeStr = simpleDateFormat.format(x.getCreateTime());
                LocalDateTime localDateTime = LocalDateTime.parse(dateTimeStr, formatter);
                ZoneId utc08 = ZoneId.of(defaultZone);// 默认指定原始时区UTC+08:00
                ZonedDateTime zonedDateTime = ZonedDateTime.of(localDateTime, utc08);// 转换为ZonedDateTime对象
                ZoneId utc = ZoneId.of(targetZone);
                String targetUtc = formatter.format(zonedDateTime.withZoneSameInstant(utc));
                x.setCreatedYearSecond(targetUtc);
                x.setCreatedYearDay(targetUtc.split(" ")[0]);
                x.setCreatedYearSecond(targetUtc.split(" ")[1]);
                //zc 字典中数据多语言按照录入
            }
        }).toList();
        return rowsData.stream().collect(Collectors.groupingBy(EqEquipmentLogVo::getCreatedYearDay));
    }

    /**
     * 保存日志(iot使用 设备状态变动时会触发该状态)
     * @param eqEquipmentLogBo
     */
    @GetMapping("/saveDeviceLogs")
    public void saveDeviceLogs(EqEquipmentLogBo eqEquipmentLogBo){

        EqEquipmentBo eqEquipmentBo = new EqEquipmentBo();
        eqEquipmentBo.setEquipmentCode(eqEquipmentLogBo.getEquipmentCode());
        List<EqEquipmentVo> eqEquipmentVos = eqEquipmentService.queryList(eqEquipmentBo);
        if (CollectionUtils.isEmpty(eqEquipmentVos)) return;
        EqEquipmentVo eqEquipmentVo = eqEquipmentVos.get(0);
        eqEquipmentBo.setEquipmentId(eqEquipmentVo.getEquipmentId());
        eqEquipmentLogBo.setUserId(eqEquipmentVo.getUserId());
        eqEquipmentLogBo.setUserName(eqEquipmentVo.getUserName());
        eqEquipmentLogBo.setNickName(eqEquipmentVo.getNickName());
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

        //更新状态
        logService.insertByBo(eqEquipmentLogBo);

        //更新开合度状态到设备
        eqEquipmentBo.setStatus(eqEquipmentLogBo.getOpenStatus());
        eqEquipmentBo.setFaultStatus(eqEquipmentBo.getFaultStatus());
        eqEquipmentBo.setLineStatus(eqEquipmentBo.getLineStatus());
        eqEquipmentService.updateByBo(eqEquipmentBo);
    }

}

