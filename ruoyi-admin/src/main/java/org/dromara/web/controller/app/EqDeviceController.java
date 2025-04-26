package org.dromara.web.controller.app;

import cn.dev33.satoken.annotation.SaIgnore;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.http.HttpResponse;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSONObject;
import jakarta.servlet.http.HttpServletRequest;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.dromara.common.core.constant.Constants;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.domain.model.LoginUser;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MessageUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.redis.utils.RedisUtils;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.common.web.core.BaseController;
import org.dromara.common.websocket.dto.WebSocketMessageDto;
import org.dromara.common.websocket.utils.WebSocketUtils;
import org.dromara.system.domain.vo.SysDictDataVo;
import org.dromara.system.domain.vo.SysUserVo;
import org.dromara.system.service.ISysDictTypeService;
import org.dromara.system.service.ISysUserService;
import org.dromara.web.config.LastWebSocketParamDto;
import org.dromara.web.device.iot.DeviceByDeviceName;
import org.dromara.web.device.iot.DeviceDto;
import org.dromara.web.domain.bo.*;
import org.dromara.web.domain.vo.*;
import org.dromara.web.service.*;
import org.dromara.web.utils.WebSocketBusinessHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * app 设备业务
 *
 * @author Lion Li
 * @date 2024-07-14
 */
@Validated
@Log4j2
@RequiredArgsConstructor
@RestController
@RequestMapping("/app/device")
public class EqDeviceController extends BaseController {

    private final HttpServletRequest request;

    private final ScheduledExecutorService scheduledExecutorService;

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
    public R<Long> bindDevice(EqAppHomeBo bo){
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
     * ota升级到最新版本
     */
    @GetMapping("/ota")
    public R<String> ota(String equipmentCode){
        if (equipmentCode == null) throw new ServiceException("设备编码不能为空");
        return R.ok(eqEquipmentService.ota(equipmentCode));
    }

    /**
     * 查看当前版本和最新版本
     * @param equipmentCode
     * @return
     */
    @GetMapping("/otaVersion")
    public R<EqVersionBo> otaVersion(String equipmentCode){
        if (equipmentCode == null) throw new ServiceException("设备编码不能为空");
        return R.ok(eqEquipmentService.otaVersion(equipmentCode));
    }

    /**
     * 控制设备 门 灯光 控制
     * 传参设备编码
     */
    @GetMapping("/operate")
    public R<String> operate(EqDeviceCmdBo bo){
        log.info("设备控制参数 userId：{}, equipmentCode：{}, operateType：{}",bo.getUserId(),bo.getEquipmentCode(),bo.getOperateType());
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

    @Autowired
    private IEqClientIdService eqClientIdService;
    /**
     * app通知
     */
    @GetMapping("/appAdvice")
    public R<Void> appAdvice(@RequestBody EqEquipmentLogBo param){
        JSONObject pushInfo = new JSONObject();
        //设备查询
        EqEquipmentBo eqEquipmentBo = new EqEquipmentBo();
        eqEquipmentBo.setEquipmentCode(param.getEquipmentCode());
        List<EqEquipmentVo> eqEquipmentVos = eqEquipmentService.queryList(eqEquipmentBo);
        if (CollectionUtils.isEmpty(eqEquipmentVos)) return R.ok("设备未绑定用户");
        EqEquipmentVo eqEquipmentVo = eqEquipmentVos.get(0);

        //cid查询
        EqClientIdBo bo = new EqClientIdBo();
        bo.setUserId(eqEquipmentVo.getUserId());
        List<EqClientIdVo> eqClientIdVos = eqClientIdService.queryList(bo);
        if (CollectionUtils.isEmpty(eqClientIdVos)) return R.ok("为查询到设备cid");
        EqClientIdVo eqClientId = eqClientIdVos.get(0);


        pushInfo.put("cids", Collections.singletonList(eqClientId.getCid()));
//pushInfo.put("getui_alias","unipush2_"+ pay0rder.getStoreId());
        pushInfo.put("title","莫克通知");
        pushInfo.put("content",param.getStatus());//todo
        pushInfo.put("data",new JSONObject());
        HttpResponse response = HttpUtil.createPost("appPushconfig.getuniPushcloudurl()").body(pushInfo.toJSONString()).execute();
        return R.ok("消息发送成功");
    }



    /**
     * 获取日志
     * @param bo
     * @param pageQuery
     * @return todo
     */
    @GetMapping("/getDeviceLogs")
    public Map<String, List<EqEquipmentLogVo>> getDeviceLogs(EqAppHomeBo bo,String createdYearDay,PageQuery pageQuery){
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
        BeanUtil.copyProperties(bo, eqEquipmentLogBo);
        eqEquipmentLogBo.setCreatedYearDay(createdYearDay);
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
        return rowsData.stream()
            .collect(Collectors.groupingBy(
                EqEquipmentLogVo::getCreatedYearDay,
                () -> new TreeMap<>(Comparator.reverseOrder()), // 提供一个倒序的TreeMap
                Collectors.toList() // 将每个key对应的元素收集到列表中
            ));
//        return rowsData.stream().collect(Collectors.groupingBy(EqEquipmentLogVo::getCreatedYearDay));
    }

    /**
     * 状态 eq_status_log_type
     *
     * 0.停止中 stop
     * 1.关闭中 closing
     * 2.开启中 openning
     *
     * 10.无异常 none
     * 11.红外故障 irException
     * 12.电机运转故障 motorRunException
     * 13.电机维护故障 motorMaintainException
     * 14.设备故障 deviceException
     *
     * 101.烟雾报警
     * 102.红外触发报警
     * 103.电机运行报警
     * 104.电机维修报警
     * 105.非APP开门提醒
     * 106.非APP关门提醒
     * 107.关门故障报警
     * 108.开门故障报警
     * 109.开门运行提醒
     * 110.关门运行提醒
     * 111.忘记关门提醒
     * 112.门体手动开启提醒
     * 113.半开门运行提醒
     * 114.门体停止运行提醒
     *
     * 500.设备离线 offline
     * 501.设备在线 online
     */
    /**
     * 保存日志(iot使用 设备状态变动时会触发该状态)
     * @param eqEquipmentLogBo
     */
    @SaIgnore
    @PostMapping("/saveDeviceLogs")
    public void saveDeviceLogs(@RequestBody EqEquipmentLogBo eqEquipmentLogBo){
        String equipmentName = eqEquipmentLogBo.getEquipmentName();
        Integer status = eqEquipmentLogBo.getStatus();
//        List<String> statusList = Arrays.asList("101", "102", "103", "104", "105", "106", "107", "108", "1", "2", "112", "113");
        List<String> statusList = Arrays.asList("101", "102", "103", "104", "105", "106", "107", "108","109","110","112", "113");

        //设备id查询
        DeviceByDeviceName deviceByNameDto = iotService.apiTenantDevicesByName(equipmentName);//无信息会抛异常 无需判断
        if (deviceByNameDto==null) throw new RuntimeException("设备不存在");
        String equipmentCode = deviceByNameDto.getId().getId();
        //设备查询
        EqEquipmentBo eqEquipmentBo = new EqEquipmentBo();
        eqEquipmentBo.setEquipmentCode(equipmentCode);
        List<EqEquipmentVo> eqEquipmentVos = eqEquipmentService.queryList(eqEquipmentBo);
        if (CollectionUtils.isEmpty(eqEquipmentVos)) return;
        EqEquipmentVo eqEquipmentVo = eqEquipmentVos.get(0);
        //日志数据组装
        eqEquipmentLogBo.setEquipmentId(eqEquipmentVo.getEquipmentId());
        eqEquipmentLogBo.setEquipmentCode(equipmentCode);
        eqEquipmentLogBo.setEquipmentName(equipmentName);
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
        eqEquipmentLogBo.setStatus(status);//状态
        //星期
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(createTime);
        int dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK);
        eqEquipmentLogBo.setDayOfWeek(dayOfWeek - 1);// Calendar类中星期日为1，星期一为2，依此类推

        //更新状态
        if (statusList.contains(status.toString()) )
//        if(!(status==0 ||status==108 ||status==109 ||status==110 ||status==111 ||status==112 ||status==113||status==114||status==500||status==501) )
        {
            logService.insertByBo(eqEquipmentLogBo);
        }

        //更新开合度状态到设备
        eqEquipmentBo.setEquipmentId(eqEquipmentVo.getEquipmentId());
//        eqEquipmentBo.setStatus(eqEquipmentLogBo.getOpenStatus());//该参数暂时无用
        if (status == 500||status==501){
            eqEquipmentBo.setLineStatus(status-500);
        }
        if (status>=10&&status<=14){
            eqEquipmentBo.setFaultStatus(eqEquipmentBo.getFaultStatus());
        }
        eqEquipmentBo.setStatus(status);
        eqEquipmentService.updateByBo(eqEquipmentBo);
    }


    /**
     * 实时发送设备状态信息
     * 在设备状态变化的时候会实时推送设备信息到前端
     * @param eqEquipmentLogBo
     */
    /*@SaIgnore
    @PostMapping("/sendDeviceMsg")
    public void sendDeviceMsg(@RequestBody EqEquipmentLogBo eqEquipmentLogBo){
        String equipmentName = eqEquipmentLogBo.getEquipmentName();
        //设备id查询
        DeviceByDeviceName deviceByNameDto = iotService.apiTenantDevicesByName(equipmentName);//无信息会抛异常 无需判断
        if (deviceByNameDto==null) throw new RuntimeException("设备不存在");
        String equipmentCode = deviceByNameDto.getId().getId();
        //查询设备信息
        EqEquipmentBo eqEquipmentBo = new EqEquipmentBo();
        eqEquipmentBo.setEquipmentCode(equipmentCode);
        List<EqEquipmentVo> eqEquipmentVos = eqEquipmentService.queryList(eqEquipmentBo);
        if (CollectionUtils.isEmpty(eqEquipmentVos)) return;
        EqEquipmentVo eqEquipmentVo = eqEquipmentVos.get(0);

        Long userId = eqEquipmentVo.getUserId();
        //设备详情查询
        EqAppHomeBo bo = new EqAppHomeBo();
        bo.setEquipmentId(eqEquipmentVo.getEquipmentId());
        bo.setEquipmentCode(eqEquipmentVo.getEquipmentCode());
        EqEquipmentDetailVo deviceMsg = eqEquipmentService.getDeviceMsg(bo);

        //设备列表
        EqEquipmentBo eqEquipmentBo2 = new EqEquipmentBo();
        eqEquipmentBo2.setUserId(userId);
        List<EqEquipmentVo> list2 = eqEquipmentService.queryList(eqEquipmentBo2);
        eqEquipmentService.initEqEquipmentVo(list2);


        //查看设备被分享者
        EqShareBo shareBo = new EqShareBo();
        shareBo.setShareUserId(userId);
        List<EqShareVo> eqShareVos = shareService.queryList(shareBo);
        List<Long> userIds = new ArrayList<>();
        userIds.add(userId);
        if (CollUtil.isNotEmpty(eqShareVos)){
            for (EqShareVo eqShareVo : eqShareVos) {
                userIds.add(eqShareVo.getSharedUserId());
            }
        }
        //数据结构
        Map<String, Object> result = new HashMap<>();
        result.put("detail", deviceMsg);
        result.put("list", list2);

        //推送消息
        scheduledExecutorService.schedule(() -> {
            WebSocketMessageDto dto = new WebSocketMessageDto();
            dto.setMessage(JSONObject.toJSONString(result));
//            dto.setSessionKeys(List.of(userId));
            dto.setSessionKeys(userIds);
            WebSocketUtils.publishMessage(dto);
        }, 3, TimeUnit.SECONDS);

    }*/


}

