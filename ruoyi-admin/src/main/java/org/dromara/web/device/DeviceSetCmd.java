package org.dromara.web.device;

/**
 * @ClassName : DeviceCtlCmd
 * @Author : ZZC
 * @Date : 2024/7/25 0:07
 * @Description : 设备设置命令
 **/
public class DeviceSetCmd {

    /**
     * 设备设置
     */

    //自动关门功能开关	    URC+ECTPS=GarageDoorLightControl,AutomaticDoorClosingSwitch,0,false,{},b2
    //自动关门功能开关	    URC+ECTPS=GarageDoorLightControl,AutomaticDoorClosingSwitch,0,true,{},a7
    //延时自动关门的延时时长	URC+ECTPS=GarageDoorLightControl,AutomaticDoorClosingTime,1,1,{},98
    //运行次数开关	        URC+ECTPS=GarageDoorLightControl,DoorRunningTimesSwitch,0,true,{},ae
    //运行次数开关	        URC+ECTPS=GarageDoorLightControl,DoorRunningTimesSwitch,0,false,{},2e
    //倒计时设置时间	        URC+ECTPS=GarageDoorLightControl,CountDownConfig,1,50,{}
    //提醒关门时间设置	    URC+ECTPS=CustomGarageDoor,RemindCloseDoorConfig,1,1,{},ee
    //提醒关门功能开关	    URC+ECTPS=CustomGarageDoor,RemindCloseDoorSwitch,0,true,{},7c
    //提醒关门功能开关	    URC+ECTPS=CustomGarageDoor,RemindCloseDoorSwitch,0,false,{},c5
    //半开门高度设置	        URC+ECTPS=CustomGarageDoor,PartOpenConfig,1,10,{},aa
    //半开门功能开关：关	    URC+ECTPS=CustomGarageDoor,PartOpenSwitch,0,false,{},f9
    //半开门功能开关：开	    URC+ECTPS=CustomGarageDoor,PartOpenSwitch,0,true,{},52
    //遇阻回弹的阻力设置	    URC+ECTPS=GarageDoor,BounceSensitivity,1,5,{}
    //红外感应开关开启	    URC+ECTPS=GarageDoor,IRSwitch,0,true,{},52
    //红外感应开关关闭	    URC+ECTPS=GarageDoor,IRSwitch,0,false,{},f9 todo 协议没有


    //value值替换模板
    public static final String MODEL = "MODEL";

    //自动关门功能开关	URC+ECTPS=GarageDoorLightControl,AutomaticDoorClosingSwitch,0,false,{},b2
    public static final String AutomaticDoorClosingSwitch_false = "URC+ECTPS=GarageDoorLightControl,AutomaticDoorClosingSwitch,0,false,{},b2\\r\\n";
    //自动关门功能开关	URC+ECTPS=GarageDoorLightControl,AutomaticDoorClosingSwitch,0,true,{},a7
    public static final String AutomaticDoorClosingSwitch_true = "URC+ECTPS=GarageDoorLightControl,AutomaticDoorClosingSwitch,0,true,{},a7\\r\\n";

    //延时自动关门的延时时长	URC+ECTPS=GarageDoorLightControl,AutomaticDoorClosingTime,1,1,{},98
    public static final String AutomaticDoorClosingTime = "URC+ECTPS=GarageDoorLightControl,AutomaticDoorClosingTime,1,MODEL,{},98\\r\\n";//MODEL
    //运行次数开关	URC+ECTPS=GarageDoorLightControl,DoorRunningTimesSwitch,0,true,{},ae
    public static final String DoorRunningTimesSwitch_true = "URC+ECTPS=GarageDoorLightControl,DoorRunningTimesSwitch,0,true,{},ae\\r\\n";
    //运行次数开关	URC+ECTPS=GarageDoorLightControl,DoorRunningTimesSwitch,0,false,{},2e
    public static final String DoorRunningTimesSwitch_false = "URC+ECTPS=GarageDoorLightControl,DoorRunningTimesSwitch,0,false,{},2e\\r\\n";
    //倒计时设置时间	URC+ECTPS=GarageDoorLightControl,CountDownConfig,1,50,{}
    public static final String CountDownConfig = "URC+ECTPS=GarageDoorLightControl,CountDownConfig,1,MODEL,{},98\\r\\n";//MODEL



    //提醒关门时间设置	URC+ECTPS=CustomGarageDoor,RemindCloseDoorConfig,1,1,{},ee
    public static final String RemindCloseDoorConfig = "URC+ECTPS=CustomGarageDoor,RemindCloseDoorConfig,1,MODEL,{},ee\\r\\n";
    //提醒关门功能开关	URC+ECTPS=CustomGarageDoor,RemindCloseDoorSwitch,0,true,{},7c
    public static final String RemindCloseDoorSwitch_true = "URC+ECTPS=CustomGarageDoor,RemindCloseDoorSwitch,0,true,{},7c\\r\\n";
    //提醒关门功能开关	URC+ECTPS=CustomGarageDoor,RemindCloseDoorSwitch,0,false,{},c5
    public static final String RemindCloseDoorSwitch_false = "URC+ECTPS=CustomGarageDoor,RemindCloseDoorSwitch,0,false,{},c5\\r\\n";
    //半开门高度设置	URC+ECTPS=CustomGarageDoor,PartOpenConfig,1,10,{},aa
    public static final String PartOpenConfig = "URC+ECTPS=CustomGarageDoor,PartOpenConfig,1,MODEL,{},aa\\r\\n";
    //半开门功能开关：关	URC+ECTPS=CustomGarageDoor,PartOpenSwitch,0,false,{},f9
    public static final String PartOpenSwitch_false = "URC+ECTPS=CustomGarageDoor,PartOpenSwitch,0,false,{},f9\\r\\n";
    //半开门功能开关：开	URC+ECTPS=CustomGarageDoor,PartOpenSwitch,0,true,{},52
    public static final String PartOpenSwitch_true = "URC+ECTPS=CustomGarageDoor,PartOpenSwitch,0,true,{},52\\r\\n";

    /*//门体运行状态：停止中	URC+ECTPS=CustomGarageDoor,WorkState,3,stop,{}
    public static final String WorkState_stop = "URC+ECTPS=CustomGarageDoor,WorkState,3,stop,{}";
    //门体运行状态：关闭中	URC+ECTPS=CustomGarageDoor,WorkState,3,closing,{}
    public static final String WorkState_closing = "URC+ECTPS=CustomGarageDoor,WorkState,3,closing,{}";
    //门体运行状态：开启中	URC+ECTPS=CustomGarageDoor,WorkState,3,openning,{}
    public static final String WorkState_openning = "URC+ECTPS=CustomGarageDoor,WorkState,3,openning,{}";*/


    //遇阻回弹的阻力设置	URC+ECTPS=GarageDoor,BounceSensitivity,1,5,{}
    public static final String BounceSensitivity = "URC+ECTPS=GarageDoor,BounceSensitivity,1,MODEL,{}\\r\\n";
    //红外感应开关开启	URC+ECTPS=GarageDoor,IRSwitch,0,true,{},52
    public static final String IRSwitch_true = "URC+ECTPS=GarageDoor,IRSwitch,0,true,{},52\\r\\n";
    //红外感应开关关闭	URC+ECTPS=GarageDoor,IRSwitch,0,false,{},f9 (该指令协议目前没有)
    public static final String IRSwitch_false = "URC+ECTPS=GarageDoor,IRSwitch,0,false,{},f9\\r\\n";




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
