package org.dromara.web.device;

/**
 * @ClassName : DeviceCmd
 * @Author : ZZC
 * @Date : 2024/7/25 0:07
 * @Description : 设备命令
 **/
public class DeviceCmd {

    /**
     * 设备控制
     * 命令格式：URC+ECTAS=设备类型,设备命令,设备参数,设备参数,设备参数
     * 开门	URC+ECTAS=GarageDoor,OpenGarage,100,{},73
     * 半开门	URC+ECTAS=GarageDoor,PartOpenGarage,{},{},83
     * 门体停止	URC+ECTAS=GarageDoor,StopGarage,{},{},f5
     * 关门	URC+ECTAS=GarageDoor,OpenGarage,0,{},30
     * 门体运行状态循环切换	URC+ECTAS=GarageDoor,ToggleGarage,0,{}
     * 复位照明时长	URC+ECTAS=GarageDoor,ResumeCountDown,{},{},1b
     */
    //开门	URC+ECTAS=GarageDoor,OpenGarage,100,{},73
    public final static String OPT_OPEN_GARAGE = "URC+ECTAS=GarageDoor,OpenGarage,100,{},73";
    //半开门	URC+ECTAS=GarageDoor,PartOpenGarage,{},{},83
    public final static String OPT_PART_OPEN_GARAGE = "URC+ECTAS=GarageDoor,PartOpenGarage,{},{},83";
    //门体停止	URC+ECTAS=GarageDoor,StopGarage,{},{},f5
    public final static String OPT_STOP_GARAGE = "URC+ECTAS=GarageDoor,StopGarage,{},{},f5";
    //关门	URC+ECTAS=GarageDoor,OpenGarage,0,{},30
    public final static String OPT_CLOSE_GARAGE = "URC+ECTAS=GarageDoor,OpenGarage,0,{},30";
    //门体运行状态循环切换	URC+ECTAS=GarageDoor,ToggleGarage,0,{}
    public final static String OPT_TOGGLE_GARAGE = "URC+ECTAS=GarageDoor,ToggleGarage,0,{}";
    //复位照明时长	URC+ECTAS=GarageDoor,ResumeCountDown,{},{},1b
    public final static String OPT_RESUME_COUNTDOWN = "URC+ECTAS=GarageDoor,ResumeCountDown,{},{},1b";


    /**
     * 设备设置
     */

    //自动关门功能开关	URC+ECTPS=GarageDoorLightControl,AutomaticDoorClosingSwitch,0,false,{},b2
    //自动关门功能开关	URC+ECTPS=GarageDoorLightControl,AutomaticDoorClosingSwitch,0,true,{},a7
    //延时自动关门的延时时长	URC+ECTPS=GarageDoorLightControl,AutomaticDoorClosingTime,1,1,{},98
    //运行次数开关	URC+ECTPS=GarageDoorLightControl,DoorRunningTimesSwitch,0,true,{},ae
    //运行次数开关	URC+ECTPS=GarageDoorLightControl,DoorRunningTimesSwitch,0,false,{},2e
    //倒计时设置时间	URC+ECTPS=GarageDoorLightControl,CountDownConfig,1,50,{}
    //照明灯开关	URC+ECTPS=GarageDoorLightControl,LightSwitch,0,false,{},4d
    //照明灯开关	URC+ECTPS=GarageDoorLightControl,LightSwitch,0,true,{},98
    //提醒关门时间设置	URC+ECTPS=CustomGarageDoor,RemindCloseDoorConfig,1,1,{},ee
    //提醒关门功能开关	URC+ECTPS=CustomGarageDoor,RemindCloseDoorSwitch,0,true,{},7c
    //提醒关门功能开关	URC+ECTPS=CustomGarageDoor,RemindCloseDoorSwitch,0,false,{},c5
    //半开门高度设置	URC+ECTPS=CustomGarageDoor,PartOpenConfig,1,10,{},aa
    //半开门功能开关：关	URC+ECTPS=CustomGarageDoor,PartOpenSwitch,0,false,{},f9
    //半开门功能开关：开	URC+ECTPS=CustomGarageDoor,PartOpenSwitch,0,true,{},52
    //门体运行状态：停止中	URC+ECTPS=CustomGarageDoor,WorkState,3,stop,{}
    //门体运行状态：关闭中	URC+ECTPS=CustomGarageDoor,WorkState,3,closing,{}
    //门体运行状态：开启中	URC+ECTPS=CustomGarageDoor,WorkState,3,openning,{}
    //遇阻回弹的阻力设置	URC+ECTPS=GarageDoor,BounceSensitivity,1,5,{}
    //红外感应开关开启	URC+ECTPS=GarageDoor,IRSwitch,0,true,{},52

    //自动关门功能开关	URC+ECTPS=GarageDoorLightControl,AutomaticDoorClosingSwitch,0,false,{},b2
    public static final String AutomaticDoorClosingSwitch_false = "URC+ECTPS=GarageDoorLightControl,AutomaticDoorClosingSwitch,0,false,{},b2";
    //自动关门功能开关	URC+ECTPS=GarageDoorLightControl,AutomaticDoorClosingSwitch,0,true,{},a7
    public static final String AutomaticDoorClosingSwitch_true = "URC+ECTPS=GarageDoorLightControl,AutomaticDoorClosingSwitch,0,true,{},a7";

    //延时自动关门的延时时长	URC+ECTPS=GarageDoorLightControl,AutomaticDoorClosingTime,1,1,{},98
    public static final String AutomaticDoorClosingTime = "URC+ECTPS=GarageDoorLightControl,AutomaticDoorClosingTime,1,MODEL,{},98";//MODEL
    //运行次数开关	URC+ECTPS=GarageDoorLightControl,DoorRunningTimesSwitch,0,true,{},ae
    public static final String DoorRunningTimesSwitch_true = "URC+ECTPS=GarageDoorLightControl,DoorRunningTimesSwitch,0,true,{},ae";
    //运行次数开关	URC+ECTPS=GarageDoorLightControl,DoorRunningTimesSwitch,0,false,{},2e
    public static final String DoorRunningTimesSwitch_false = "URC+ECTPS=GarageDoorLightControl,DoorRunningTimesSwitch,0,false,{},2e";
    //倒计时设置时间	URC+ECTPS=GarageDoorLightControl,CountDownConfig,1,50,{}
    public static final String CountDownConfig = "URC+ECTPS=GarageDoorLightControl,CountDownConfig,1,MODEL,{},98";//MODEL
    //照明灯开关	URC+ECTPS=GarageDoorLightControl,LightSwitch,0,false,{},4d
    public static final String LightSwitch_false = "URC+ECTPS=GarageDoorLightControl,LightSwitch,0,false,{},4d";
    //照明灯开关	URC+ECTPS=GarageDoorLightControl,LightSwitch,0,true,{},98
    public static final String LightSwitch_true = "URC+ECTPS=GarageDoorLightControl,LightSwitch,0,true,{},98";
    //提醒关门时间设置	URC+ECTPS=CustomGarageDoor,RemindCloseDoorConfig,1,1,{},ee
    public static final String RemindCloseDoorConfig = "URC+ECTPS=CustomGarageDoor,RemindCloseDoorConfig,1,MODEL,{},ee";
    //提醒关门功能开关	URC+ECTPS=CustomGarageDoor,RemindCloseDoorSwitch,0,true,{},7c
    public static final String RemindCloseDoorSwitch_true = "URC+ECTPS=CustomGarageDoor,RemindCloseDoorSwitch,0,true,{},7c";
    //提醒关门功能开关	URC+ECTPS=CustomGarageDoor,RemindCloseDoorSwitch,0,false,{},c5
    public static final String RemindCloseDoorSwitch_false = "URC+ECTPS=CustomGarageDoor,RemindCloseDoorSwitch,0,false,{},c5";
    //半开门高度设置	URC+ECTPS=CustomGarageDoor,PartOpenConfig,1,10,{},aa
    public static final String PartOpenConfig = "URC+ECTPS=CustomGarageDoor,PartOpenConfig,1,MODEL,{},aa";
    //半开门功能开关：关	URC+ECTPS=CustomGarageDoor,PartOpenSwitch,0,false,{},f9
    public static final String PartOpenSwitch_false = "URC+ECTPS=CustomGarageDoor,PartOpenSwitch,0,false,{},f9";
    //半开门功能开关：开	URC+ECTPS=CustomGarageDoor,PartOpenSwitch,0,true,{},52
    public static final String PartOpenSwitch_true = "URC+ECTPS=CustomGarageDoor,PartOpenSwitch,0,true,{},52";
    //门体运行状态：停止中	URC+ECTPS=CustomGarageDoor,WorkState,3,stop,{}
    public static final String WorkState_stop = "URC+ECTPS=CustomGarageDoor,WorkState,3,stop,{}";
    //门体运行状态：关闭中	URC+ECTPS=CustomGarageDoor,WorkState,3,closing,{}
    public static final String WorkState_closing = "URC+ECTPS=CustomGarageDoor,WorkState,3,closing,{}";
    //门体运行状态：开启中	URC+ECTPS=CustomGarageDoor,WorkState,3,openning,{}
    public static final String WorkState_openning = "URC+ECTPS=CustomGarageDoor,WorkState,3,openning,{}";
    //遇阻回弹的阻力设置	URC+ECTPS=GarageDoor,BounceSensitivity,1,5,{}
    public static final String BounceSensitivity = "URC+ECTPS=GarageDoor,BounceSensitivity,1,MODEL,{}";
    //红外感应开关开启	URC+ECTPS=GarageDoor,IRSwitch,0,true,{},52
    public static final String IRSwitch_true = "URC+ECTPS=GarageDoor,IRSwitch,0,true,{},52";
    //红外感应开关关闭	URC+ECTPS=GarageDoor,IRSwitch,0,false,{},f9 (该指令协议目前没有)
    public static final String IRSwitch_false = "URC+ECTPS=GarageDoor,IRSwitch,0,false,{},f9";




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
