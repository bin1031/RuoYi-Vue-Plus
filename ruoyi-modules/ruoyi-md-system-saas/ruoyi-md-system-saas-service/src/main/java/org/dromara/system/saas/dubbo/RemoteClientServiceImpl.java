package org.dromara.system.saas.dubbo;

import cn.hutool.core.bean.BeanUtil;
import lombok.RequiredArgsConstructor;
import org.apache.dubbo.config.annotation.DubboService;
import org.dromara.system.domain.vo.SysClientVo;
import org.dromara.system.saas.api.RemoteClientService;
import org.dromara.system.saas.api.domain.vo.RemoteClientVo;
import org.dromara.system.service.ISysClientService;
import org.springframework.stereotype.Service;

/**
 * 客户端服务
 *
 * @author Michelle.Chung
 */
@RequiredArgsConstructor
@Service
@DubboService
public class RemoteClientServiceImpl implements RemoteClientService {

    private final ISysClientService clientService;

    /**
     * 根据客户端id获取客户端详情
     */
    @Override
    public RemoteClientVo queryByClientId(String clientId) {
        SysClientVo vo = clientService.queryByClientId(clientId);
        return BeanUtil.copyProperties(vo, RemoteClientVo.class);
    }

}