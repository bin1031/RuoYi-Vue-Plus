package org.dromara.web.controller.show;

import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.RequiredArgsConstructor;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.web.domain.bo.EqAppHomeBo;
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
@RequestMapping("/device/showUser")
public class EqUserEquipmentController extends BaseController {

    private final IEqEquipmentService eqEquipmentService;

    /**
     * 查询设备信息列表
     */
    @GetMapping("/list")
    public TableDataInfo<EqUserEquipmentVo> list(EqUserEquipmentBo bo, PageQuery pageQuery) {
        IPage<EqUserEquipmentVo> page = eqEquipmentService.queryEqUserEquipment(bo, pageQuery);
        TableDataInfo<EqUserEquipmentVo> result = new TableDataInfo<>();
        result.setTotal(page.getTotal());
        result.setRows(page.getRecords());
        result.setCode(200);
        return result;
    }

    /**
     * 添加设备
     * @param bo 传参用户id 分布id 设备编码
     * @return
     */
    @PostMapping("/bindDevice")
    public R<Boolean> bindDevice(@RequestBody EqAppHomeBo bo){
        String equipmentCode = bo.getEquipmentCode();
        if (equipmentCode == null) throw new ServiceException("设备编码不能为空");
        if (bo.getUserId() == null) throw new ServiceException("用户ID不能为空");//分享用户要使用家庭主体的用户id
        return R.ok(eqEquipmentService.bindDevice(bo));
    }


}
