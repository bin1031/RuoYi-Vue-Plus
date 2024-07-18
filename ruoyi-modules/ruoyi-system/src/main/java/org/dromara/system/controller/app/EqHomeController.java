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

import java.util.Arrays;
import java.util.Collections;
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
        EqEquipmentBo eqEquipmentBo = new EqEquipmentBo();
        eqEquipmentBo.setCreateBy(bo.getUserId());
        return eqEquipmentService.queryPageList(eqEquipmentBo, pageQuery); //在设备表中增加了分布id
        /*if (bo.getAreaId() == null){ //无设备分布
            EqEquipmentBo eqEquipmentBo = new EqEquipmentBo();
            eqEquipmentBo.setCreateBy(bo.getUserId());
            return eqEquipmentService.queryPageList(eqEquipmentBo, pageQuery);
        }else{
            EqAreaEquipmentBo eqAreaEquipmentBo = new EqAreaEquipmentBo();
            eqAreaEquipmentBo.setAreaId(bo.getAreaId());
            return eqAreaEquipmentService.selectPageEquipmentList(bo, pageQuery);
        }*/
    }

    /**
     * 控制设备 0关 1停 2开
     * 传参设备编码
     */
    @GetMapping("/operate")
    public R<String> operate(EqAppHomeBo bo){
//        if (bo.getEquipmentId() == null) throw new ServiceException("设备ID不能为空");
        if (bo.getEquipmentCode() == null) throw new ServiceException("设备编码不能为空");
        return R.ok(eqEquipmentService.operate(bo));
    }

    /**
     * 设备详情
     * 传参 设备id
     */
    @GetMapping("/info")
    public R<EqEquipmentVo> info(EqAppHomeBo bo){
        if (bo.getEquipmentId() == null) throw new ServiceException("设备ID不能为空");
        return R.ok(eqEquipmentService.queryById(bo.getEquipmentId()));
    }

    /**
     * 添加设备
     * @param bo 传参用户id 分布id 设备编码
     * @return
     */
    @GetMapping("/add")
    public R<Boolean> add(EqAppHomeBo bo){
        if (bo.getEquipmentCode() == null) throw new ServiceException("设备编码不能为空");
        if (bo.getUserId() == null) throw new ServiceException("用户ID不能为空");
        if (bo.getAreaId() == null) throw new ServiceException("分布ID不能为空");
        //从iot平台设置用户绑定 并获取设备信息
        EqEquipmentBo eqEquipmentBo = new EqEquipmentBo();
        eqEquipmentBo.setEquipmentCode(bo.getEquipmentCode());
//        eqEquipmentBo.setUserId(bo.getUserId());
//        eqEquipmentBo.setAreaId(bo.getAreaId());
        //TODO 未完
        return R.ok(eqEquipmentService.insertByBo(eqEquipmentBo));
    }

    /**
     *
     * 删除设备
     * 传参设备id
     */
    @GetMapping("/delete")
    public R<Boolean> delete(EqAppHomeBo bo){
        if (bo.getEquipmentId() == null) throw new ServiceException("设备ID不能为空");
        Long userId = LoginHelper.getUserId();
        if (!userId.equals(bo.getUserId())){
            return R.fail("删除失败，设备不属于当前用户");
        }
        return R.ok(eqEquipmentService.deleteWithValidByIds(Collections.singletonList(bo.getEquipmentId()),Boolean.FALSE));
    }


    /**
     * 密码已验证
     * @param password
     * @return
     */
    @GetMapping("/checkPassword")
    public R<Boolean> checkPassword(String password){
        //密码验证
        return R.ok(true);
    }

    /**
     * 未设置设备详情页
     */
    @GetMapping("/noInitDevicePage")
    public R<List<String>> noInitDevicePage(){
        List<String> list = Arrays.asList(
            "详情",
            "行程未校准",
            "设备未校准行程，将不能进行设备控制",
            "行程校准教程",
            "请在设备上操作",
            "设置开门位置:",
            "1.请长按“SET”键",
            "观察:显示器显示”1”闪烁",
            "2.再次按下\"SET\"键",
            "观察:显示器显示为”1”常亮",
            "3.长按\"UP\"键,使门至最大开门位置后松手停止",
            "观察:门向开门方向运行,当门达到最大开门位置后",
            "设置关门位置:",
            "4.再次按下\"SET\"键",
            "观察:显示器显示为”2”常亮",
            "5.长按“向下”键至关闭位置后松手",
            "观察:门向关门方向运行,当门达到关闭位置后停止",
            "自动校验:",
            "6.再次按下\"SET\"键"
        );
        return R.ok(list);
    }

}

