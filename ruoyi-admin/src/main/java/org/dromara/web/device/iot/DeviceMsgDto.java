package org.dromara.web.device.iot;

import lombok.Data;

/**
 * @ClassName : DeviceMsgDto
 * @Author : ZZC
 * @Date : 2024/7/25 0:44
 * @Description : 设备信息
 **/
@Data
public class DeviceMsgDto {
    //属性上报                  todo 该属性上报 无需解析指令 需要调用api 当前需要创建属性用来装载
    //自动关门功能开关	    AT+ECTPP=GarageDoorLightControl,AutomaticDoorClosingSwitch,0,false,{},b2
    //自动关门功能开关	    AT+ECTPP=GarageDoorLightControl,AutomaticDoorClosingSwitch,0,true,{},a7
    //延时自动关门的延时时长	AT+ECTPP=GarageDoorLightControl,AutomaticDoorClosingTime,1,1,{},98
    //运行次数开关	        AT+ECTPP=GarageDoorLightControl,DoorRunningTimesSwitch,0,true,{},ae
    //运行次数开关	        AT+ECTPP=GarageDoorLightControl,DoorRunningTimesSwitch,0,false,{},2e
    //倒计时剩余时间	        AT+ECTPP=GarageDoorLightControl,ResidualCountDown,1,180
    //运行次数	            AT+ECTPP=GarageDoorLightControl,DoorRunningTimes,1,0
    //车库门异常状态：无异常	AT+ECTPP=GarageDoorLightControl,GarageException,3,none,{}
    //车库门异常状态：运行故障	AT+ECTPP=GarageDoorLightControl,GarageException,3,motorRunException,{}
    //倒计时设置时间	        AT+ECTPP=GarageDoorLightControl,CountDownConfig,1,188
    //照明灯开关	            AT+ECTPP=GarageDoorLightControl,LightSwitch,0,false,{},4d
    //照明灯开关	            AT+ECTPP=GarageDoorLightControl,LightSwitch,0,true,{},98
    //提醒关门时间设置	    AT+ECTPP=CustomGarageDoor,RemindCloseDoorConfig,1,1,{},ee
    //提醒关门功能开关	    AT+ECTPP=CustomGarageDoor,RemindCloseDoorSwitch,0,true,{},7c
    //提醒关门功能开关	    AT+ECTPP=CustomGarageDoor,RemindCloseDoorSwitch,0,false,{},c5
    //半开门高度设置	        AT+ECTPP=CustomGarageDoor,PartOpenConfig,1,10,{},aa
    //半开门功能开关：关	    AT+ECTPP=CustomGarageDoor,PartOpenSwitch,0,false,{},f9
    //半开门功能开关：开	    AT+ECTPP=CustomGarageDoor,PartOpenSwitch,0,true,{},52
    //开合度百分比	        AT+ECTPP=CustomGarageDoor,OpenPercentage,1,50
    //门体运行状态：停止中	AT+ECTPP=CustomGarageDoor,WorkState,3,stop,{}
    //门体运行状态：关闭中	AT+ECTPP=CustomGarageDoor,WorkState,3,closing,{}
    //门体运行状态：开启中	AT+ECTPP=CustomGarageDoor,WorkState,3,openning,{}
    //是否已经校准行程	    AT+ECTPP=GarageDoor,RouteCorrectStatus,0,true
    //遇阻回弹的阻力设置	    AT+ECTPP=GarageDoor,BounceSensitivity,1,3
    //红外感应开关开启	    AT+ECTPP=GarageDoor,IRSwitch,0,true,{},52


    ////枚举型属性枚举值
    //车库门异常状态	AT+ECTPP=GarageDoorLightControl,GarageException,
    //      = {"3,none"};	//车库门异常状态//无故障
    //		= {"3,irException"};	//车库门异常状态//红外故障
    //		= {"3,motorRunException"};	//车库门异常状态//电机运转故障
    //		= {"3,motorMaintainException"};	//车库门异常状态//电机维护故障
    //		= {"3,deviceException"};	//车库门异常状态//设备故障
    //
    //门体开合状态	AT+ECTPP=CustomGarageDoor,WorkState,
    //      = {"3,stop"};	//车库门工作状态//车库门停止中
    //		= {"3,closing"};	//车库门工作状态//车库门正在关闭
    //		= {"3,openning"};	//车库门工作状态//车库门正在开启


    //事件上报
    //烟雾报警	        AT+ECTEP=GarageDoorLightControl,SmokeAlarm,{}
    //红外触发报警	    AT+ECTEP=GarageDoorLightControl,InfraredTrig,{}
    //电机运行报警	    AT+ECTEP=GarageDoorLightControl,MotorAbnormal,{}
    //电机维修报警	    AT+ECTEP=GarageDoorLightControl,MotorMaintenance,{}
    //非APP开门提醒	    AT+ECTEP=GarageDoorLightControl,NonAppOpen,{}
    //非APP关门提醒	    AT+ECTEP=GarageDoorLightControl,NonAppClose,{}
    //关门故障报警	    AT+ECTEP=GarageDoorLightControl,CloseFault,{}
    //开门故障报警	    AT+ECTEP=GarageDoorLightControl,OpenFault,{}
    //开门运行提醒	    AT+ECTEP=GarageDoorLightControl,OpenGarage,{}
    //关门运行提醒	    AT+ECTEP=GarageDoorLightControl,CloseGarage,{}
    //忘记关门提醒	    AT+ECTEP=GarageDoorLightControl,CloseDoorRemind,{}
    //门体手动开启提醒	AT+ECTEP=GarageDoorLightControl,OpenManual,{}
    //半开门运行提醒	    AT+ECTEP=GarageDoorLightControl,PartOpenGarage,{}
    //门体停止运行提醒	AT+ECTEP=GarageDoorLightControl,StopGarage,{}

    //属性上报


    /**
     * //自动关门功能开关 关 false
     * //自动关门功能开关 开 true
     */
    private Boolean AutomaticDoorClosingSwitch;

    /**
     * //延时自动关门的延时时长
     */
    private Integer AutomaticDoorClosingTime;

    /**
     * //运行次数开关 关 false
     * //运行次数开关 开 true
     */
    private Boolean DoorRunningTimesSwitch;

    /**
     * //倒计时剩余时间
     */
    private Integer ResidualCountDown;

    /**
     * //运行次数
     */
    private Integer DoorRunningTimes;

    /**
    车库门异常状态：
     10.无异常 none
     11.红外故障 irException
     12.电机运转故障 motorRunException
     13.电机维护故障 motorMaintainException
     14.设备故障 deviceException
    */
    private Integer GarageException;

    /**
     * //倒计时设置时间
     */
    private Integer CountDownConfig;

    /**
     * //照明灯开关 关 false
     * //照明灯开关 开 true
     */
    private Boolean LightSwitch;

    /**
     * //提醒关门时间设置
     */
    private Integer RemindCloseDoorConfig;

    /**
     * //提醒关门功能开关 关 false
     * //提醒关门功能开关 开 true
     */
    private Boolean RemindCloseDoorSwitch;

    /**
     * //半开门高度设置
     */
    private Integer PartOpenConfig;

    /**
     * //半开门功能开关：关 false
     * //半开门功能开关：开 true
     */
    private Boolean PartOpenSwitch;

    /**
     * //开合度百分比
     */
    private Integer OpenPercentage;

    /**
     * //门体运行状态：
     * 0.停止中 stop
     * 1.关闭中 closing
     * 2.开启中 openning
     */
    private Integer WorkState;

    /**
     * //是否已经校准行程
     */
    private Boolean RouteCorrectStatus;

    /**
     * //遇阻回弹的阻力设置
     */
    private Integer BounceSensitivity;

    /**
     * //红外感应开关开启关闭
     */
    private Boolean IRSwitch;

    /**
     * 事件上报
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
     */
    private Integer warningStatus;


    /**
     * 1.遥控器对码中
     * 2.遥控器对码完成
     * 3.遥控器擦除中
     * 4.遥控器擦除完成
     * 5.遥控器对码失败
     */
    private Integer checkCodeStatus;

    /**
     * 1.遥控器对码中
     * 2.遥控器对码完成
     * 3.遥控器擦除中
     * 4.遥控器擦除完成
     * 5.遥控器对码失败
     */
    private String checkCodeStatusStr;
    /**
     * 已配对遥控器数量
     */
    private Integer rfcNumber;

}

