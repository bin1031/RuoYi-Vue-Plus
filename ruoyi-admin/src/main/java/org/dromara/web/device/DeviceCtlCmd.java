package org.dromara.web.device;

/**
 * @ClassName : DeviceCtlCmd
 * @Author : ZZC
 * @Date : 2024/7/25 0:07
 * @Description : 设备控制命令
 **/
public class DeviceCtlCmd {

    /**
     * 设备控制
     * 命令格式：URC+ECTAS=设备类型,设备命令,设备参数,设备参数,设备参数
     * //开门	                URC+ECTAS=GarageDoor,OpenGarage,100,{},73
     * //半开门	            URC+ECTAS=GarageDoor,PartOpenGarage,{},{},83
     * //门体停止	            URC+ECTAS=GarageDoor,StopGarage,{},{},f5
     * //关门	                URC+ECTAS=GarageDoor,OpenGarage,0,{},30
     * //门体运行状态循环切换	URC+ECTAS=GarageDoor,ToggleGarage,0,{}
     * //复位照明时长	        URC+ECTAS=GarageDoor,ResumeCountDown,{},{},1b
     * //照明灯开关 关	        URC+ECTPS=GarageDoorLightControl,LightSwitch,0,false,{},4d
     * //照明灯开关 开         URC+ECTPS=GarageDoorLightControl,LightSwitch,0,true,{},98
     */
    //开门	URC+ECTAS=GarageDoor,OpenGarage,100,{},73
    public final static String OPT_OPEN_GARAGE = "URC+ECTAS=GarageDoor,OpenGarage,100,{},73\r\n";
    //半开门	URC+ECTAS=GarageDoor,PartOpenGarage,{},{},83
    public final static String OPT_PART_OPEN_GARAGE = "URC+ECTAS=GarageDoor,PartOpenGarage,{},{},83\r\n";
    //门体停止	URC+ECTAS=GarageDoor,StopGarage,{},{},f5
    public final static String OPT_STOP_GARAGE = "URC+ECTAS=GarageDoor,StopGarage,{},{},f5\r\n";
    //关门	URC+ECTAS=GarageDoor,OpenGarage,0,{},30
    public final static String OPT_CLOSE_GARAGE = "URC+ECTAS=GarageDoor,OpenGarage,0,{},30\r\n";
    //门体运行状态循环切换	URC+ECTAS=GarageDoor,ToggleGarage,0,{}
    public final static String OPT_TOGGLE_GARAGE = "URC+ECTAS=GarageDoor,ToggleGarage,0,{}\r\n";
    //复位照明时长	URC+ECTAS=GarageDoor,ResumeCountDown,{},{},1b
    public final static String OPT_RESUME_COUNTDOWN = "URC+ECTAS=GarageDoor,ResumeCountDown,{},{},1b\r\n";

    //照明灯开关	URC+ECTPS=GarageDoorLightControl,LightSwitch,0,false,{},4d
    public static final String LightSwitch_false = "URC+ECTPS=GarageDoorLightControl,LightSwitch,0,false,{},4d\r\n";
    //照明灯开关	URC+ECTPS=GarageDoorLightControl,LightSwitch,0,true,{},98
    public static final String LightSwitch_true = "URC+ECTPS=GarageDoorLightControl,LightSwitch,0,true,{},98\r\n";

    //遥控器对码
    public static final String RFControllorPair = "URC+ECTAS=GarageDoor,RFControllorPair,{},{},\r\n";
    //擦除已匹配的遥控器
    public static final String RFControllorErase = "URC+ECTAS=GarageDoor,RFControllorErase,{},{},\r\n";
    //遥控器退出对码
    public static final String RFControllorExit = "URC+ECTAS=GarageDoor,RFControllorExit,{},{},\r\n";
    public static final String wifiDefault = "wifiDefault\r\n";//wifi默认值 随意填写

}
