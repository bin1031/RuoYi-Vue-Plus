package org.dromara.web.config;

import lombok.Data;
import org.dromara.web.domain.bo.EqAppHomeBo;

import java.io.Serializable;

/**
 * @ClassName : WebSocketParamDto
 * @Author : ZZC
 * @Date : 2024/11/16 21:58
 * @Description :
 **/
@Data
public class LastWebSocketParamDto implements Serializable {
    private String method;
    private EqAppHomeBo bo;

}
