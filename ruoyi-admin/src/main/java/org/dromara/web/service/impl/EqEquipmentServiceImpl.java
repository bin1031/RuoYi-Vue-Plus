package org.dromara.web.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.MessageUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.system.domain.vo.SysUserVo;
import org.dromara.system.service.ISysUserService;
import org.dromara.web.device.*;
import org.dromara.web.device.iot.*;
import org.dromara.web.domain.EqArea;
import org.dromara.web.domain.bo.*;
import org.dromara.web.domain.vo.*;
import org.dromara.web.mapper.EqAreaMapper;
import org.dromara.web.service.IEqShareService;
import org.dromara.web.service.IotService;
import org.springframework.stereotype.Service;
import org.dromara.web.domain.EqEquipment;
import org.dromara.web.mapper.EqEquipmentMapper;
import org.dromara.web.service.IEqEquipmentService;
import org.springframework.util.CollectionUtils;

import java.util.*;

/**
 * 设备信息Service业务层处理
 *
 * @author zzc
 * @date 2024-07-19
 */
@RequiredArgsConstructor
@Service
@Slf4j
public class EqEquipmentServiceImpl implements IEqEquipmentService {

    private final EqEquipmentMapper baseMapper;
    private final IEqShareService shareService;

    private final EqAreaMapper areaMapper;

    private final IotService iotService;

    private final ISysUserService userService;

    /**
     * 查询设备信息
     *
     * @param equipmentId 主键
     * @return 设备信息
     */
    @Override
    public EqEquipmentVo queryById(Long equipmentId){
        return baseMapper.selectVoById(equipmentId);
    }

    /**
     * 分页查询设备信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 设备信息分页列表
     */
    @Override
    public TableDataInfo<EqEquipmentVo> queryPageList(EqEquipmentBo bo, PageQuery pageQuery,boolean shared,List<Long> equipmentIdIds) {
        LambdaQueryWrapper<EqEquipment> lqw = buildQueryWrapper(bo,shared,equipmentIdIds);
        Page<EqEquipmentVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<EqEquipmentVo> records = result.getRecords();
        if (CollUtil.isEmpty(records)) return TableDataInfo.build(result);
        //获取遥测数据
        initEqEquipmentVo(records);
        return TableDataInfo.build(result);
    }

    @Override
    public void initEqEquipmentVo(List<EqEquipmentVo> records) {
        for (EqEquipmentVo record : records) {
            String equipmentCode = record.getEquipmentCode();
            if (record.getLineStatus() == 1){//在线更新数据
                DeviceMsgDto telemetryMsg = iotService.httpTelemetryGetSend(equipmentCode);
                if (telemetryMsg == null ){
                    record.setLineStatus(0);//未获取到数据统一为离线
                    log.warn("检测到设备离线状态未更新 设备[{}]离线为更新", equipmentCode);
                    EqEquipment eqEquipment = new EqEquipment();
                    eqEquipment.setEquipmentId(record.getEquipmentId());
                    eqEquipment.setLineStatus(0);
                    baseMapper.updateById(eqEquipment);
                    log.warn("检测到设备离线状态未更新 设备[{}]离线已更新", equipmentCode);
                    continue;
                }
                int status = 0;
                Integer garageException = telemetryMsg.getGarageException();
                if (garageException ==11||garageException ==12||garageException ==13||garageException ==14){
                    status = garageException;
                }else{//10 无故障
                    if (telemetryMsg.getWorkState()==0){
//                        status = telemetryMsg.getOpenPercentage();
                        status = telemetryMsg.getWorkState();
                    }else {
                        status = telemetryMsg.getWorkState();
                    }
                }
                record.setStatus(status);
                record.setFaultStatus(garageException);
                record.setPartOpenSwitch(telemetryMsg.getPartOpenSwitch());

                //开合状态
                record.setOpenStatus(telemetryMsg.getOpenPercentage());
                record.setOpenStatusText(
                    telemetryMsg.getOpenPercentage()==0
                        ?MessageUtils.message("openStatus.name0")
                        :MessageUtils.message("openStatus.name1"));

                //运行状态
                record.setRunStatus(garageException ==10?telemetryMsg.getWorkState(): garageException);
                String runStatusText = "";
                if (status == 0){
                    runStatusText = record.getOpenStatusText();
                }else {
                    runStatusText = MessageUtils.message("runStatus.name"+record.getRunStatus());
                }
                record.setRunStatusText(runStatusText);
            }else{
                // 离线不需要调用接口 也不更新状态 在线离线状态要在事件触发的时候更新 否则性能很差
            }
        }
    }

    /**
     * 查询符合条件的设备信息列表
     *
     * @param bo 查询条件
     * @return 设备信息列表
     */
    @Override
    public List<EqEquipmentVo> queryList(EqEquipmentBo bo) {
        LambdaQueryWrapper<EqEquipment> lqw = buildQueryWrapper(bo,false,null);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<EqEquipment> buildQueryWrapper(EqEquipmentBo bo,boolean shared,List<Long> equipmentIdIds) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EqEquipment> lqw = Wrappers.lambdaQuery();
        //查询分享的过滤设备ID
        if(shared&& !CollectionUtils.isEmpty(equipmentIdIds)){
            lqw.in(EqEquipment::getEquipmentId, equipmentIdIds);
        }
        lqw.eq(bo.getAreaId() != null, EqEquipment::getAreaId, bo.getAreaId());
        lqw.eq(bo.getUserId() != null, EqEquipment::getUserId, bo.getUserId());
        lqw.eq(bo.getType() != null, EqEquipment::getType, bo.getType());
        lqw.like(StringUtils.isNotBlank(bo.getUserName()), EqEquipment::getUserName, bo.getUserName());
        lqw.like(StringUtils.isNotBlank(bo.getNickName()), EqEquipment::getNickName, bo.getNickName());
        lqw.eq(StringUtils.isNotBlank(bo.getEquipmentCode()), EqEquipment::getEquipmentCode, bo.getEquipmentCode());
        lqw.like(StringUtils.isNotBlank(bo.getEquipmentName()), EqEquipment::getEquipmentName, bo.getEquipmentName());
        lqw.eq(bo.getStatus() != null, EqEquipment::getStatus, bo.getStatus());
        lqw.eq(bo.getFaultStatus() != null, EqEquipment::getFaultStatus, bo.getFaultStatus());
        lqw.eq(bo.getLineStatus() != null, EqEquipment::getLineStatus, bo.getLineStatus());
        lqw.orderBy(true, true,EqEquipment::getOrderNum);
        return lqw;
    }

    /**
     * 新增设备信息
     *
     * @param bo 设备信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EqEquipmentBo bo) {
        EqEquipment add = MapstructUtils.convert(bo, EqEquipment.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setEquipmentId(add.getEquipmentId());
        }
        return flag;
    }

    /**
     * 修改设备信息
     *
     * @param bo 设备信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EqEquipmentBo bo) {
        EqEquipment update = MapstructUtils.convert(bo, EqEquipment.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EqEquipment entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除设备信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteByIds(ids) > 0;
    }

    @Override
    public String operate(EqDeviceCmdBo bo) {
        String cmd = "";
        if (!checkOnline(bo.getEquipmentCode())) throw new RuntimeException("设备不在线");
        int operateType = bo.getOperateType();
        switch (operateType){
            case 1: cmd = DeviceCtlCmd.OPT_OPEN_GARAGE; break;//开门
            case 2: cmd = DeviceCtlCmd.OPT_PART_OPEN_GARAGE; break;//半开门
            case 3: cmd = DeviceCtlCmd.OPT_STOP_GARAGE; break;//门体停止
            case 4: cmd = DeviceCtlCmd.OPT_CLOSE_GARAGE; break;//关门
            case 5: cmd = DeviceCtlCmd.OPT_TOGGLE_GARAGE; break;//门体运行状态循环切换
            case 6: cmd = DeviceCtlCmd.OPT_RESUME_COUNTDOWN; break;//复位照明时长
            case 7: cmd = DeviceCtlCmd.LightSwitch_true; break;//照明灯开关 开
            case 8: cmd = DeviceCtlCmd.LightSwitch_false; break;//照明灯开关 关
            case 9: cmd = DeviceCtlCmd.RFControllorPair; break;//对码
            case 10: cmd = DeviceCtlCmd.RFControllorErase; break;//清码
            case 11: cmd = DeviceCtlCmd.RFControllorExit; break;//遥控器退出对码
            case 20: cmd = DeviceCtlCmd.wifiDefault; break;//wifi单独修改
            default:
                return "指令类型错误";
        }
        //增加操作次数 更新到设备表中
        if (operateType == 20){
            return iotService.httpCtlPostWifiSend(bo.getEquipmentCode(),cmd);
        }else {
            return iotService.httpCtlPostSend(bo.getEquipmentCode(),cmd);
        }

    }

    @Override
    public String setting(EqDeviceSetBo bo) {
        String cmd = "";
        if (!checkOnline(bo.getEquipmentCode())) throw new RuntimeException("设备不在线");
        int operateType = bo.getOperateType();
        switch (operateType){
            case  1: cmd = DeviceSetCmd.AutomaticDoorClosingSwitch_false; break;//自动关门功能开关 关
            case  2: cmd = DeviceSetCmd.AutomaticDoorClosingSwitch_true; break;//自动关门功能开关 开
            case  3: cmd = DeviceSetCmd.AutomaticDoorClosingTime; break;//延时自动关门的延时时长(刷新倒计时时间)
            case  4: cmd = DeviceSetCmd.DoorRunningTimesSwitch_true; break;//运行次数开关
            case  5: cmd = DeviceSetCmd.DoorRunningTimesSwitch_false; break;//运行次数开关
            case  6: cmd = DeviceSetCmd.CountDownConfig; break;//倒计时设置时间
            case  7: cmd = DeviceSetCmd.RemindCloseDoorConfig; break;//提醒关门时间设置
            case  8: cmd = DeviceSetCmd.RemindCloseDoorSwitch_true; break;//提醒关门功能开关
            case  9: cmd = DeviceSetCmd.RemindCloseDoorSwitch_false; break;//提醒关门功能开关
            case 10: cmd = DeviceSetCmd.PartOpenConfig; break;//半开门高度设置
            case 11: cmd = DeviceSetCmd.PartOpenSwitch_false; break;//半开门功能开关：关
            case 12: cmd = DeviceSetCmd.PartOpenSwitch_true; break;//半开门功能开关：开
            case 13: cmd = DeviceSetCmd.BounceSensitivity; break;//遇阻回弹的阻力设置
            case 14: cmd = DeviceSetCmd.IRSwitch_true; break;//红外感应开关开启
            case 15: cmd = DeviceSetCmd.IRSwitch_false; break;//红外感应开关关闭
            default:
                return "指令类型错误";
        }
        if (operateType == 3 || operateType == 6 || operateType == 7 || operateType == 10 || operateType == 13){
            cmd = cmd.replace(DeviceSetCmd.MODEL,bo.getOperateValue()+"");
        }
        //增加操作次数 更新到设备表中
        return iotService.httpCtlPostSend(bo.getEquipmentCode(),cmd);
    }

    public boolean checkOnline(String equipmentCode){
        DeviceServerMsgDto serverMsg = iotService.httpServerGetSend(equipmentCode);
        return serverMsg.getLineStatus();
    }

    @Override
    public EqEquipmentDetailVo getDeviceMsg(EqAppHomeBo bo) {
        log.info("OpenStatusText开合状态:{},{}",MessageUtils.message("openStatus.name0"),MessageUtils.message("openStatus.name1"));
        EqEquipmentDetailVo result = new EqEquipmentDetailVo();
        result.setEquipmentId(bo.getEquipmentId());
        result.setEquipmentCode(bo.getEquipmentCode());
        //查看设备
        EqEquipmentVo eqEquipmentVo = baseMapper.selectVoById(bo.getEquipmentId());
        EqArea eqArea = areaMapper.selectById(eqEquipmentVo.getAreaId());
        result.setAreaId(eqArea==null?null:eqArea.getAreaId());
        result.setAreaName(eqArea==null?null:eqArea.getAreaName());
        result.setOwnerUserId(eqEquipmentVo.getUserId());

        //获取服务属性状态
        DeviceServerMsgDto serverMsg = iotService.httpServerGetSend(bo.getEquipmentCode());
        result.setLineStatus(serverMsg.getLineStatus()?1:0);
        if (!serverMsg.getLineStatus()) return result;
        //获取客户端属性
        DeviceClientMsgDto clientMsg = iotService.httpClientGetSend(bo.getEquipmentCode());
        result.setEquipmentType(clientMsg.getEquipmentType());
        result.setSerializableNum(clientMsg.getSerializableNum());
        result.setModelVersion(clientMsg.getModelVersion());
        result.setMcuVersion(clientMsg.getMcuVersion());
        result.setWifiName(clientMsg.getWifiName());


        //获取遥测数据
        DeviceMsgDto telemetryMsg = iotService.httpTelemetryGetSend(bo.getEquipmentCode());
        if (telemetryMsg == null) {
            System.out.println("未获取到设备信息");
            result.setLineStatus(0);
        }
        //开合状态
        result.setOpenStatus(telemetryMsg.getOpenPercentage());
        result.setOpenStatusText(
            telemetryMsg.getOpenPercentage()==0
            ?MessageUtils.message("openStatus.name0")
            :MessageUtils.message("openStatus.name1"));

        //运行状态
        result.setRunStatus(telemetryMsg.getGarageException()==10?telemetryMsg.getWorkState():telemetryMsg.getGarageException());
        Integer runStatus = result.getRunStatus();
        String runStatusText = "";
        if (runStatus == 0){
            runStatusText = result.getOpenStatusText();
        }else {
            runStatusText = MessageUtils.message("runStatus.name"+result.getRunStatus());
        }
        result.setRunStatusText(runStatusText);
//        result.setRunStatusText(MessageUtils.message("runStatus.name"+ runStatus));

        result.setEquipmentName(eqEquipmentVo.getEquipmentName());
        result.setBindTime(eqEquipmentVo.getBindTime());
        result.setDeviceMsgDto(telemetryMsg);
        return result;
    }

    @Override
    public Long bindDevice(EqAppHomeBo bo) {

        String equipmentCode = bo.getEquipmentCode(); //这里的设备编码改成了设备mac地址
        //通过设备mac地址查询设备编码
        final String macPrefix = "mock_";

        equipmentCode = macPrefix + equipmentCode.toLowerCase();

        //根据设备名称地址查询设备id（设备code）
        DeviceByDeviceName deviceByNameDto = iotService.apiTenantDevicesByName(equipmentCode);//无信息会抛异常 无需判断
        if (deviceByNameDto==null) throw new RuntimeException(MessageUtils.message("iot.device.notFound"));
        String equipmentName = equipmentCode;//暂时不存设备名称 下面从其他接口获取并存入了
        equipmentCode = deviceByNameDto.getId().getId();



        DeviceServerMsgDto deviceServerMsgDto = iotService.httpServerGetSend(equipmentCode);
        if (!deviceServerMsgDto.getLineStatus()) {
            System.out.println("设备离线");//设备离线也给添加设备
//            throw new RuntimeException(MessageUtils.message("message.fault.device.offline"));
        }



        //从iot平台设置用户绑定 并获取设备信息
        DeviceDto deviceDto = iotService.httpDeviceGetSend(equipmentCode);//无信息会抛异常 无需判断
        EqEquipmentBo eqEquipmentBo = new EqEquipmentBo();
        eqEquipmentBo.setEquipmentCode(equipmentCode);
        eqEquipmentBo.setUserId(bo.getUserId());
        eqEquipmentBo.setAreaId(bo.getAreaId());
        eqEquipmentBo.setEquipmentName(deviceDto.getName());//默认使用iot的设备名称
        eqEquipmentBo.setType(0);
        eqEquipmentBo.setBindTime(new Date());
        SysUserVo sysUserVo = userService.selectUserById(bo.getUserId());
        eqEquipmentBo.setUserName(sysUserVo.getUserName());
        eqEquipmentBo.setNickName(sysUserVo.getNickName());
        DeviceMsgDto deviceMsgDto = iotService.httpTelemetryGetSend(equipmentCode);
        if (deviceMsgDto==null){
            eqEquipmentBo.setLineStatus(0);//离线
            eqEquipmentBo.setStatus(0);
        }else{
            eqEquipmentBo.setStatus(deviceMsgDto.getOpenPercentage());//使用半开作为状态值
            eqEquipmentBo.setFaultStatus(deviceMsgDto.getGarageException());
            eqEquipmentBo.setLineStatus(1);//在线
        }


        //判断是否获取到信息 无信息会抛异常 无需判断
        EqEquipment add = MapstructUtils.convert(eqEquipmentBo, EqEquipment.class);

        LambdaQueryWrapper<EqEquipment> lqw = Wrappers.lambdaQuery();
        lqw.eq( EqEquipment::getEquipmentCode,equipmentCode);
        EqEquipmentVo eqEquipmentVo = baseMapper.selectVoOne(lqw);
//        if (eqEquipmentVo!=null) throw new RuntimeException(MessageUtils.message("message.fault.device.isbind"));
        if (eqEquipmentVo!=null){
            assert add != null;
            add.setEquipmentId(eqEquipmentVo.getEquipmentId());
            baseMapper.updateById(add);
        }else{
            baseMapper.insert(add);
        }
        return add.getEquipmentId();
    }

    @Override
    public boolean updateByBos(List<EqAppHomeBo> bos) {
        List<EqEquipment> eqEquipments = new ArrayList<>();
        for (EqAppHomeBo bo : bos) {
            EqEquipment eqEquipment = new EqEquipment();
            eqEquipment.setEquipmentId(bo.getEquipmentId());
            eqEquipment.setOrderNum(bo.getOrderNum());
            eqEquipments.add(eqEquipment);
        }
        return baseMapper.updateBatchById(eqEquipments);
    }
    @Override
    public IPage<EqUserEquipmentVo> queryEqUserEquipment(EqUserEquipmentBo bo, PageQuery pageQuery) {
        Page<EqEquipment> page = new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize());
        // 调用Mapper中的新方法
        return baseMapper.selectEquipmentVoPage(page, bo.getNickName());
    }

    @Override
    public EqEquipmentStatisticsVo selectEquipmentStatistic(Integer type, String startTime, String endTime) {
        EqEquipmentStatisticsVo result = baseMapper.selectEquipmentStatistic(type, startTime, endTime);
        result.setType(type);
        return result;
    }

    @Override
    public String ota(String equipmentCode) {
        //1.从iot平台设置用户绑定 并获取设备信息
        DeviceDto deviceDto = iotService.httpDeviceGetSend(equipmentCode);
        DeviceDto.DeviceProfileId deviceProfileId = deviceDto.getDeviceProfileId();
        String profileIdId = deviceProfileId.getId();//获取配置id
        //2.查询OTA资源包
        DeviceOtaPackages deviceOtaPackages = iotService.httpOtaLastPackages(profileIdId);
        //3.查询设备凭证
        DeviceCredentials deviceCredentials = iotService.httpCredentials(equipmentCode);
        String assesToken = deviceCredentials.getCredentialsId();
        //4拿到凭证修改设备 使用获取设备信息的类信息作为参数
        if (deviceDto.getFirmwareId()==null) deviceDto.setFirmwareId(new DeviceDto.FirmwareId());
        deviceDto.getFirmwareId().setEntityType("OTA_PACKAGE");
        deviceDto.getFirmwareId().setId(deviceOtaPackages.getId().getId());//设置升级包id

        return iotService.httpPostUpdateOta(assesToken,deviceDto);
    }

    @Override
    public EqVersionBo otaVersion(String equipmentCode) {
        EqVersionBo eqVersionBo = new EqVersionBo();
        //1.从iot平台设置用户绑定 并获取设备信息
        DeviceDto deviceDto = iotService.httpDeviceGetSend(equipmentCode);
        DeviceDto.DeviceProfileId deviceProfileId = deviceDto.getDeviceProfileId();
        String profileIdId = deviceProfileId.getId();//获取配置id
        //2.查询OTA资源包
//        DeviceOtaPackages deviceOtaPackages = iotService.httpOtaLastPackages(profileIdId);
        List<DeviceOtaPackages> list = iotService.httpOtaPackages(profileIdId);
        if (CollUtil.isEmpty(list)) throw new ServiceException("未获取到OTA资源包");
        DeviceOtaPackages lastOtaPackage = list.get(0);
        DeviceOtaPackages currentOtaPackage = null;

        //获取客户端属性
        DeviceClientMsgDto clientMsg = iotService.httpClientGetSend(equipmentCode);
        String currentVersion = clientMsg.getModelVersion();
        //设备包版本id
        if (deviceDto.getFirmwareId()==null && StringUtils.isBlank(currentVersion)) throw new RuntimeException("设备未绑定OTA版本");

        //3.判断设备是否需要升级
        if (lastOtaPackage == null){
            eqVersionBo.setNeedUpdate(false);
            eqVersionBo.setCurrentVersion(currentVersion);
            eqVersionBo.setLatestVersion(null);
        }else{
            if (StringUtils.isBlank(currentVersion)) throw new RuntimeException("设备无当前OTA版本");
            eqVersionBo.setNeedUpdate(!currentVersion.equals(lastOtaPackage.getVersion()));
            eqVersionBo.setCurrentVersion(currentVersion);
            eqVersionBo.setLatestVersion(lastOtaPackage.getVersion());
        }
        /*String lastPackageId = lastOtaPackage.getId().getId();
        for (DeviceOtaPackages deviceOtaPackages : list) {
            if (deviceOtaPackages.getVersion().equals(currentVersion))
                currentOtaPackage = deviceOtaPackages;
        }
        if (currentOtaPackage == null) throw new RuntimeException("当前设备版本不存在与升级版本包中");
        String currentPackageId = currentOtaPackage.getId().getId();
        if (currentPackageId.equals(lastPackageId)){
            eqVersionBo.setNeedUpdate(false);
            eqVersionBo.setCurrentVersionId(currentPackageId);
            eqVersionBo.setCurrentVersion(currentOtaPackage.getVersion());
        }else {
            eqVersionBo.setNeedUpdate(true);
            eqVersionBo.setCurrentVersionId(currentPackageId);
            eqVersionBo.setCurrentVersion(currentOtaPackage.getVersion());
            eqVersionBo.setLatestVersionId(lastPackageId);
            eqVersionBo.setLatestVersion(lastOtaPackage.getVersion());
        }*/
        return eqVersionBo;
    }

    /**
     * 检查要查询的userId 是否为分享给当前用户的userId
     * 如果不是 则抛出异常 zzc  目前操作不进行对设备控制设置的权限控制 后续如有需要再添加该方法进行验证
     * @param userId
     * @param currentUserId
     */
    private void checkUserId(Long userId, Long currentUserId) {
        if (!currentUserId.equals(userId)){
            EqShareBo eqShareBo = new EqShareBo();
            eqShareBo.setShareUserId(userId);
            eqShareBo.setSharedUserId(currentUserId);
            List<EqShareVo> eqShareVos = shareService.queryList(eqShareBo);
            if (CollectionUtils.isEmpty(eqShareVos)){
                throw new RuntimeException("您没有权限查看该设备");
            }
        }
    }
}
