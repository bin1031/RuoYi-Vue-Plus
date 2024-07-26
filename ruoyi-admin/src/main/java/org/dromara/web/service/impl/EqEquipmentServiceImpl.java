package org.dromara.web.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.web.config.CommonYmlConfig;
import org.dromara.web.device.*;
import org.dromara.web.domain.bo.EqAppHomeBo;
import org.dromara.web.domain.bo.EqDeviceCmdBo;
import org.dromara.web.domain.bo.EqDeviceSetBo;
import org.dromara.web.domain.vo.EqEquipmentStatusVo;
import org.springframework.stereotype.Service;
import org.dromara.web.domain.bo.EqEquipmentBo;
import org.dromara.web.domain.vo.EqEquipmentVo;
import org.dromara.web.domain.EqEquipment;
import org.dromara.web.mapper.EqEquipmentMapper;
import org.dromara.web.service.IEqEquipmentService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 设备信息Service业务层处理
 *
 * @author zzc
 * @date 2024-07-19
 */
@RequiredArgsConstructor
@Service
public class EqEquipmentServiceImpl implements IEqEquipmentService {

    private final EqEquipmentMapper baseMapper;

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
    public TableDataInfo<EqEquipmentVo> queryPageList(EqEquipmentBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EqEquipment> lqw = buildQueryWrapper(bo);
        Page<EqEquipmentVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的设备信息列表
     *
     * @param bo 查询条件
     * @return 设备信息列表
     */
    @Override
    public List<EqEquipmentVo> queryList(EqEquipmentBo bo) {
        LambdaQueryWrapper<EqEquipment> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<EqEquipment> buildQueryWrapper(EqEquipmentBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EqEquipment> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getAreaId() != null, EqEquipment::getAreaId, bo.getAreaId());
        lqw.eq(bo.getType() != null, EqEquipment::getType, bo.getType());
        lqw.like(StringUtils.isNotBlank(bo.getUserName()), EqEquipment::getUserName, bo.getUserName());
        lqw.like(StringUtils.isNotBlank(bo.getNickName()), EqEquipment::getNickName, bo.getNickName());
        lqw.eq(StringUtils.isNotBlank(bo.getEquipmentCode()), EqEquipment::getEquipmentCode, bo.getEquipmentCode());
        lqw.like(StringUtils.isNotBlank(bo.getEquipmentName()), EqEquipment::getEquipmentName, bo.getEquipmentName());
        lqw.eq(bo.getStatus() != null, EqEquipment::getStatus, bo.getStatus());
        lqw.eq(bo.getFaultStatus() != null, EqEquipment::getFaultStatus, bo.getFaultStatus());
        lqw.eq(bo.getLineStatus() != null, EqEquipment::getLineStatus, bo.getLineStatus());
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
        int operateType = bo.getOperateType();
        switch (operateType){
            case 1: cmd = DeviceCtlCmd.OPT_OPEN_GARAGE; break;//开门
            case 2: cmd = DeviceCtlCmd.OPT_PART_OPEN_GARAGE; break;//半开门
            case 3: cmd = DeviceCtlCmd.OPT_STOP_GARAGE; break;//门体停止
            case 4: cmd = DeviceCtlCmd.OPT_CLOSE_GARAGE; break;//关门
            case 5: cmd = DeviceCtlCmd.OPT_TOGGLE_GARAGE; break;//门体运行状态循环切换
            case 6: cmd = DeviceCtlCmd.OPT_RESUME_COUNTDOWN; break;//复位照明时长
            case 7: cmd = DeviceCtlCmd.LightSwitch_false; break;//照明灯开关 关
            case 8: cmd = DeviceCtlCmd.LightSwitch_true; break;//照明灯开关 开
            default:
                return "指令类型错误";
        }
        //增加操作次数 更新到设备表中
        return httpCtlPostSend(bo.getEquipmentCode(),cmd);
    }

    @Override
    public String setting(EqDeviceSetBo bo) {
        String cmd = "";
        int operateType = bo.getOperateType();
        switch (operateType){
            case  1: cmd = DeviceSetCmd.AutomaticDoorClosingSwitch_false; break;//自动关门功能开关 关
            case  2: cmd = DeviceSetCmd.AutomaticDoorClosingSwitch_true; break;//自动关门功能开关 开
            case  3: cmd = DeviceSetCmd.AutomaticDoorClosingTime; break;//延时自动关门的延时时长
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
        return httpCtlPostSend(bo.getEquipmentCode(),cmd);
    }

    @Override
    public EqEquipmentStatusVo getDeviceMsg(EqAppHomeBo bo) {
        EqEquipmentStatusVo result = new EqEquipmentStatusVo();
        result.setEquipmentId(bo.getEquipmentId());
        result.setEquipmentCode(bo.getEquipmentCode());

        //获取服务属性状态
        String serverMsg = httpServerGetSend(bo.getEquipmentCode());
        DeviceServerMsgDto serverMsgDto = JSONObject.parseObject(serverMsg, DeviceServerMsgDto.class);
        if (!serverMsgDto.getLineStatus()){
            result.setLineStatus(0);//离线
            return result;
        }
        //获取遥测数据
        String telemetryMsg = httpTelemetryGetSend(bo.getEquipmentCode());
        DeviceMsgDto deviceMsgDto = JSONObject.parseObject(telemetryMsg, DeviceMsgDto.class);
        BeanUtil.copyProperties(deviceMsgDto,result,true);
        return result;
    }

    @Override
    public Boolean bindDevice(EqEquipmentBo eqEquipmentBo) {
        String equipmentCode = eqEquipmentBo.getEquipmentCode();

        return null;
    }


    /**
     * 设备控制指令
     * @param deviceCode
     * @param cmd
     * @return
     */
    private String httpCtlPostSend(String deviceCode,String cmd){
        DeviceCtlDto dto = new DeviceCtlDto();
//        dto.setMethod();//todo 方法
        DeviceCtlDto.Params params = dto.getParams();
        params.setCommand(cmd);
        dto.setParams(params);
        // todo 登录相关 token
        String url = CommonYmlConfig.URL_IOT_BASEURL+CommonYmlConfig.URL_IOT_OPERATE;
        url = url.replace("{deviceId}",deviceCode) ;
        return HttpUtil.post(url, JSON.toJSONString(dto));
    }

    /**
     * 获取设备信息
     * @param deviceCode
     * @return
     */
    private String httpTelemetryGetSend(String deviceCode){
        String url = CommonYmlConfig.URL_IOT_BASEURL+CommonYmlConfig.URL_IOT_TELEMETRY;
        url = url.replace("{entityType}","DEVICE") ;
        url = url.replace("{entityId}",deviceCode) ;
        // todo 登录相关 token
        return HttpUtil.get(url);
    }

    /**
     * 获取服务端属性信息
     * @param deviceCode
     * @return
     */
    private String httpServerGetSend(String deviceCode){
        String url = CommonYmlConfig.URL_IOT_BASEURL+CommonYmlConfig.URL_IOT_SERVER_ATTRIBUTE;
        url = url.replace("{entityType}","DEVICE") ;
        url = url.replace("{entityId}",deviceCode) ;
        // todo 登录相关 token
        return HttpUtil.get(url);
    }


    /**
     * 获取设备信息
     * @param deviceCode
     * @return
     */
    private String httpDeviceGetSend(String deviceCode){
        String url = CommonYmlConfig.URL_IOT_BASEURL+CommonYmlConfig.URL_IOT_DEVICE;
        url = url.replace("{deviceId}",deviceCode) ;
        // todo 登录相关 token
        return HttpUtil.get(url);
    }

}
