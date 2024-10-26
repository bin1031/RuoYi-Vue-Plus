package org.dromara.web.dto;

import com.getui.push.v2.sdk.api.PushApi;
import com.getui.push.v2.sdk.api.UserApi;
import lombok.Data;

/**
 * @Author zzc
 * @Date 22:24 2024/10/23
 * @Description
 **/

@Data
public class PushUniDoing {

    private String  cid;

    private String title;

    private String content;
    /**
     * 1.苹果  2.Android
     */
    private Integer  clientType;
    /***
     * 需要打开的地址  msg:消息
     */
    private String  path;

    private PushApi pushApi;

    private UserApi userApi;
    /***
     * 应用包名
     */
    private String packageName;
}
