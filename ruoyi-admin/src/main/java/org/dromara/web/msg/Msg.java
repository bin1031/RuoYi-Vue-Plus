package org.dromara.web.msg;

import lombok.Data;

import java.io.Serializable;

/**
 * @ClassName : Msg
 * @Author : ZZC
 * @Date : 2024/10/20 20:39
 * @Description :
 **/
@Data
public class Msg implements Serializable {
    private String cid;
    private String title;
    private String content;
    private String uid;
}
