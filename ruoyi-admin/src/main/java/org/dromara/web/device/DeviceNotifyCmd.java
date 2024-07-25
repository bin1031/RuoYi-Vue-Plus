package org.dromara.web.device;

/**
 * @ClassName : DeviceCtlCmd
 * @Author : ZZC
 * @Date : 2024/7/25 0:07
 * @Description : 设备通知命令
 **/
public class DeviceNotifyCmd {

    //属性获取 todo 该指令是用于触发属性状态的发送
    //自动关门功能开关	URC+ECTPG=GarageDoorLightControl,AutomaticDoorClosingSwitch
    //延时自动关门的延时时长	URC+ECTPG=GarageDoorLightControl,AutomaticDoorClosingTime
    //运行次数开关	URC+ECTPG=GarageDoorLightControl,DoorRunningTimesSwitch
    //倒计时剩余时间	URC+ECTPG=GarageDoorLightControl,ResidualCountDown
    //运行次数	URC+ECTPG=GarageDoorLightControl,DoorRunningTimes
    //车库门异常状态	URC+ECTPG=GarageDoorLightControl,GarageException
    //倒计时设置时间	URC+ECTPG=GarageDoorLightControl,CountDownConfig
    //照明灯开关	URC+ECTPG=GarageDoorLightControl,LightSwitch
    //提醒关门时间设置	URC+ECTPG=CustomGarageDoor,RemindCloseDoorConfig
    //提醒关门功能开关	URC+ECTPG=CustomGarageDoor,RemindCloseDoorSwitch
    //半开门高度设置	URC+ECTPG=CustomGarageDoor,PartOpenConfig
    //半开门功能开关	URC+ECTPG=CustomGarageDoor,PartOpenSwitch
    //开合度百分比	URC+ECTPG=CustomGarageDoor,OpenPercentage
    //门体运行状态	URC+ECTPG=CustomGarageDoor,WorkState
    //是否已经校准行程	URC+ECTPG=GarageDoor,RouteCorrectStatus
    //遇阻回弹的阻力设置	URC+ECTPG=GarageDoor,BounceSensitivity
    //红外感应开关	URC+ECTPG=GarageDoor,IRSwitch
}
