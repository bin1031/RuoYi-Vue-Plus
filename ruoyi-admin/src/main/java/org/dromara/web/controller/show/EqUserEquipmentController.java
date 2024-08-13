package org.dromara.web.controller.show;

import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.RequiredArgsConstructor;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.web.service.IEqEquipmentService;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import org.dromara.common.web.core.BaseController;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.web.domain.vo.EqUserEquipmentVo;
import org.dromara.web.domain.bo.EqUserEquipmentBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 设备信息
 *
 * @author zzc
 * @date 2024-08-13
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/device/userEquipment")
public class EqUserEquipmentController extends BaseController {

    private final IEqEquipmentService eqEquipmentService;

    /**
     * 查询设备信息列表
     */
    @SaCheckPermission("device:userEquipment:list")
    @GetMapping("/list")
    public IPage<EqUserEquipmentVo> list(EqUserEquipmentBo bo, PageQuery pageQuery) {
        return eqEquipmentService.queryEqUserEquipment(bo, pageQuery);
    }


}
