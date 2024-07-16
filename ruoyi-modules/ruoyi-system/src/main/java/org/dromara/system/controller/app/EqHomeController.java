package org.dromara.system.controller.app;

import cn.dev33.satoken.annotation.SaCheckPermission;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.domain.model.LoginUser;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.domain.bo.*;
import org.dromara.system.domain.vo.*;
import org.dromara.system.service.*;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * app首页
 *
 * @author Lion Li
 * @date 2024-07-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/app/home")
public class EqHomeController extends BaseController {

    private final IEqAreaService eqAreaService;

    private final IEqAreaEquipmentService eqAreaEquipmentService;

    private final IEqEquipmentService eqEquipmentService;

    private final IEqShareService shareService;
    private final ISysUserService userService;

    /**
     * 查询家庭主体
     */
    @GetMapping("/familyList")
    public  R<List<EqShareVo>> familyList(){
        Long userId = LoginHelper.getUserId();
        SysUserVo sysUserVo = userService.selectUserById(userId);
        EqShareVo firstVo = new EqShareVo();
        firstVo.setSharedUserId(sysUserVo.getUserId());//为了方便前端操作 统一放在被分享者字段中
        firstVo.setSharedUserName(sysUserVo.getNickName());

        EqShareBo bo = new EqShareBo();
        bo.setSharedUserId(userId);
        List<EqShareVo> eqShareVos = shareService.queryList(bo);
        eqShareVos.add(0,firstVo);

        return R.ok(eqShareVos);
    }

    /**
     * 查询指定用户下分布列表
     */
    @GetMapping("/areaList")
    public  R<List<EqAreaVo>> areaList(EqAreaBo bo){
        if (bo.getUserId() == null) throw new ServiceException("用户ID不能为空");
        return R.ok(eqAreaService.queryList(bo));
    }

    /**
     * 首页查看设备列表
     */
    @GetMapping("/list")
    public TableDataInfo<EqEquipmentVo> list(EqAppHomeBo bo, PageQuery pageQuery){
        if (bo.getUserId() == null) throw new ServiceException("用户ID不能为空");
        //TODO 下面返回的状态可能会修改成实时状态
        if (bo.getAreaId() == null){ //无设备分布
            EqEquipmentBo eqEquipmentBo = new EqEquipmentBo();
            eqEquipmentBo.setCreateBy(bo.getUserId());
            return eqEquipmentService.queryPageList(eqEquipmentBo, pageQuery);
        }else{
            EqAreaEquipmentBo eqAreaEquipmentBo = new EqAreaEquipmentBo();
            eqAreaEquipmentBo.setAreaId(bo.getAreaId());
            return eqAreaEquipmentService.selectPageEquipmentList(bo, pageQuery);
        }
    }


}
