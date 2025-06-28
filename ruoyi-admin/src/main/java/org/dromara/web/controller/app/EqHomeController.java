package org.dromara.web.controller.app;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaIgnore;
import cn.dev33.satoken.secure.BCrypt;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import jakarta.validation.constraints.NotEmpty;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.domain.model.LoginUser;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.common.web.core.BaseController;
import org.dromara.common.websocket.dto.WebSocketMessageDto;
import org.dromara.common.websocket.utils.WebSocketUtils;
import org.dromara.system.domain.vo.SysUserVo;
import org.dromara.system.service.ISysUserService;
import org.dromara.web.domain.bo.*;
import org.dromara.web.domain.vo.*;
import org.dromara.web.service.*;
import org.dromara.web.domain.bo.EqAppHomeBo;
import org.springframework.util.CollectionUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * app通用业务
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
    private final IEqFamilyService eqFamilyService;
    private final IEqEquipmentService eqEquipmentService;
    private final IEqShareService shareService;
    private final ISysUserService userService;
    private final IEqUserConfigService eqUserConfigService;

    /**
     * 获取用户配置
     */
    @GetMapping("/userConfig")
    public R<EqUserConfigVo> userConfig() {
        return R.ok(eqUserConfigService.userConfig());
    }

    /**
     * 修改用户配置
     * @param bo
     * @return
     */
    @Log(title = "用户配置", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @SaIgnore
    @PutMapping("/editUserConfig")
    public R<Void> editUserConfig(@Validated(EditGroup.class) @RequestBody EqUserConfigBo bo) {
        return toAjax(eqUserConfigService.updateByBo(bo));
    }
    /**
     * 首页切换 查询家庭主体（显示用户名称）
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
     * 首页切换 新版家庭主体（显示家庭账号）
     * @return
     */
    @GetMapping("/homeFamilyList")
    public  R<List<EqShareDetailVo>> homeFamilyList(){
        List<EqShareDetailVo> result = new ArrayList<>();
        LoginUser loginUser = LoginHelper.getLoginUser();
        Long userId = loginUser.getUserId();
        String username = loginUser.getUsername();

        EqShareVo firstVo = new EqShareVo();
        firstVo.setShareUserId(userId);
        firstVo.setShareUserName(username);
        firstVo.setSharedUserId(userId);//为了方便前端操作 统一放在被分享者字段中
        firstVo.setSharedUserName(username);

        EqShareBo bo = new EqShareBo();
        bo.setSharedUserId(userId);
        List<EqShareVo> eqShareVos = shareService.queryList(bo);
        eqShareVos.add(0,firstVo);

        for (EqShareVo eqShareVo : eqShareVos) {
            Long shareUserId = eqShareVo.getShareUserId();
            EqShareDetailVo eqShareDetailVo = new EqShareDetailVo();

            eqShareDetailVo.setShareId(eqShareVo.getShareId());
            eqShareDetailVo.setShareUserId(eqShareVo.getShareUserId());
            eqShareDetailVo.setShareUserName(eqShareVo.getShareUserName());
            eqShareDetailVo.setSharedUserId(eqShareVo.getSharedUserId());
            eqShareDetailVo.setSharedUserName(eqShareVo.getSharedUserName());

            List<EqFamilyVo> familyVos = eqFamilyService.queryList(new EqFamilyBo(shareUserId));
            String familyName = "";
            if (!familyVos.isEmpty()) {
                familyName = familyVos.get(0).getFamilyName()+"的家";
            }else{
                familyName = userId.equals(shareUserId)?"我的家":eqShareVo.getShareUserName()+"的家";
            }
            eqShareDetailVo.setFamilyName(familyName);

            result.add(eqShareDetailVo);
        }
        return R.ok(result);
    }

    /**
     * 我的家庭 查询家庭列表详细
     * @return
     */
    @GetMapping("/familyListDetail")
    public  R<List<EqShareDetailVo>> familyListDetail(){
        List<EqShareDetailVo> result = new ArrayList<>();
        LoginUser loginUser = LoginHelper.getLoginUser();
        Long userId = loginUser.getUserId();
        String username = loginUser.getUsername();

        EqShareVo firstVo = new EqShareVo();
        firstVo.setShareUserId(userId);
        firstVo.setShareUserName(username);
        firstVo.setSharedUserId(userId);//为了方便前端操作 统一放在被分享者字段中
        firstVo.setSharedUserName(username);

        EqShareBo bo = new EqShareBo();
        bo.setSharedUserId(userId);
        List<EqShareVo> eqShareVos = shareService.queryList(bo);
        eqShareVos.add(0,firstVo);

        for (EqShareVo eqShareVo : eqShareVos) {
            Long shareUserId = eqShareVo.getShareUserId();
            EqShareDetailVo eqShareDetailVo = new EqShareDetailVo();

            eqShareDetailVo.setShareId(eqShareVo.getShareId());
            eqShareDetailVo.setShareUserId(eqShareVo.getShareUserId());
            eqShareDetailVo.setShareUserName(eqShareVo.getShareUserName());
            eqShareDetailVo.setSharedUserId(eqShareVo.getSharedUserId());
            eqShareDetailVo.setSharedUserName(eqShareVo.getSharedUserName());

            List<EqAreaVo> eqAreaVos = eqAreaService.queryList(new EqAreaBo(shareUserId));
            List<EqEquipmentVo> eqEquipmentVos = eqEquipmentService.queryList(new EqEquipmentBo(shareUserId));
            eqShareDetailVo.setEqAreaVos(eqAreaVos);
            eqShareDetailVo.setEqEquipmentVos(eqEquipmentVos);
            eqShareDetailVo.setAreaNum(eqAreaVos.size());
            eqShareDetailVo.setEqNum(eqEquipmentVos.size());

            List<EqFamilyVo> familyVos = eqFamilyService.queryList(new EqFamilyBo(shareUserId));
            String familyName = "";
            if (!familyVos.isEmpty()) {
                familyName = familyVos.get(0).getFamilyName()+"的家";
            }else{
                familyName = userId.equals(shareUserId)?"我的家":eqShareVo.getShareUserName()+"的家";
            }
            eqShareDetailVo.setFamilyName(familyName);

            result.add(eqShareDetailVo);
        }
        return R.ok(result);
    }

    /**
     * 修改家庭名称
     */
    @PostMapping("/updateFamilyName")
    public R<Void> updateFamilyName(@RequestBody EqFamilyBo bo) {
        if (bo.getFamilyName() == null) return R.fail("家庭名称不能为空");
        if (bo.getUserId() == null) return R.fail("用户id不能为空");
        if (!LoginHelper.getUserId().equals(bo.getUserId())) throw new RuntimeException("不能操作其他家庭主体名称");
        List<EqFamilyVo> eqFamilyVos = eqFamilyService.queryList(new EqFamilyBo(bo.getUserId()));
        if (eqFamilyVos.isEmpty()) {
            EqFamilyBo eqFamilyBo = new EqFamilyBo();
            eqFamilyBo.setUserId(bo.getUserId());
            eqFamilyBo.setFamilyName(bo.getFamilyName());
            eqFamilyService.insertByBo(eqFamilyBo);
        }else{
            EqFamilyVo eqFamilyVo = eqFamilyVos.get(0);
            eqFamilyVo.setFamilyName(bo.getFamilyName());
            eqFamilyService.updateByBo(bo);
        }
        return R.ok();
    }


    /**
     * 成员管理 查询家庭成员
     */
    @GetMapping("/familyMemberList")
    public  R<List<EqShareVo>> familyMemberList(){
        Long userId = LoginHelper.getUserId();
        SysUserVo sysUserVo = userService.selectUserById(userId);
        EqShareVo firstVo = new EqShareVo();
        firstVo.setSharedUserId(sysUserVo.getUserId());//为了方便前端操作 统一放在被分享者字段中
        firstVo.setSharedUserName(sysUserVo.getUserName());

        EqShareBo bo = new EqShareBo();
        bo.setShareUserId(userId);
        List<EqShareVo> eqShareVos = shareService.queryList(bo);
        eqShareVos.add(0,firstVo);

        return R.ok(eqShareVos);
    }

    /**
     * 分享(添加家庭成员)
     * @param bo
     * @return
     */
    @PostMapping("/share")
    public R<Void> share( @RequestBody EqShareBo bo) {
        if (bo.getSharedUserName() == null){
            return R.fail("被分享者用户名不能为空");
        }
        SysUserVo sysUserVo = userService.selectUserByUserName(bo.getSharedUserName());
        if (sysUserVo==null) throw new RuntimeException("被分享者用户名不存在");

        String currentUserName = LoginHelper.getUsername();
        if (currentUserName.equals(bo.getSharedUserName())) throw new RuntimeException("不能分享给自己");
        bo.setShareUserId(LoginHelper.getUserId());
        /*if (bo.getShareUserId() == null){
            bo.setShareUserId(LoginHelper.getUserId());
            bo.setShareUserName(currentUserName);
        }*/
        bo.setSharedUserId(sysUserVo.getUserId());
        List<EqShareVo> eqShareVos = shareService.queryList(bo);
        bo.setShareUserName(currentUserName);
        bo.setSharedUserName(sysUserVo.getUserName());
        if (CollUtil.isEmpty(eqShareVos)){
            return toAjax(shareService.insertByBo(bo));
        }else{
            EqShareVo eqShareVo = eqShareVos.get(0);
            String sharedEquipmentIds = eqShareVo.getSharedEquipmentIds();
            if (sharedEquipmentIds.contains(bo.getSharedEquipmentIds())) throw new RuntimeException("该设备已经分享到该成员");
            sharedEquipmentIds = sharedEquipmentIds + "," + bo.getSharedEquipmentIds();
            eqShareVo.setSharedEquipmentIds(sharedEquipmentIds);
            BeanUtil.copyProperties(eqShareVo,bo);
            return toAjax(shareService.updateByBo(bo));
        }
    }

    /**
     * 删除被分享的成员
     * 用于删除家庭成员
     * @param sharedId 被分享者用户id
     * @return
     */
    @DeleteMapping("/deleteFamily/{sharedId}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable String sharedId) {
        return toAjax(shareService.deleteBySharedId(sharedId));
    }

    /**
     * 删除家庭主体
     * 用于删除家庭主体
     * @param shareId 分享者id
     * @return
     */
    @DeleteMapping("/deleteMember/{shareId}")
    public R<Void> removeShare(@NotEmpty(message = "主键不能为空")
                          @PathVariable String shareId) {
        return toAjax(shareService.deleteByShareId(shareId));
    }

    /**
     * 查询指定用户下分布列表
     */
    @GetMapping("/areaList")
    public  R<List<EqAreaVo>> areaList(EqAreaBo bo){
        if (bo.getUserId() == null) bo.setUserId(LoginHelper.getUserId());
        return R.ok(eqAreaService.queryList(bo));
    }

    /**
     * 新增分布
     * @param bo
     * @return
     */
    @Log(title = "分布管理", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("areaAdd")
    public R<Void> areaAdd(@Validated(AddGroup.class) @RequestBody EqAreaBo bo) {
        return toAjax(eqAreaService.insertByBo(bo));
    }

    /**
     * 修改分布管理
     */
    @Log(title = "分布管理", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping("areaEdit")
    public R<Void> areaEdit(@Validated(EditGroup.class) @RequestBody EqAreaBo bo) {
        return toAjax(eqAreaService.updateByBo(bo));
    }

    /**
     * 删除分布
     * @param areaIds
     * @return
     */
    @Log(title = "分布管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/areaIdsDelete/{areaIds}")
    public R<Void> areaIdsDelete(@NotEmpty(message = "主键不能为空") @PathVariable Long[] areaIds) {
        if (areaIds.length>1) return R.fail("请选择一条数据进行删除");
        EqEquipmentBo eqEquipmentBo = new EqEquipmentBo();
        eqEquipmentBo.setAreaId(areaIds[0]);
        List<EqEquipmentVo> eqEquipmentVos = eqEquipmentService.queryList(eqEquipmentBo);
        if (!eqEquipmentVos.isEmpty()){
            List<EqEquipmentBo> bos = BeanUtil.copyToList(eqEquipmentVos, EqEquipmentBo.class);
            for (EqEquipmentBo bo : bos) {
                bo.setAreaId(null);
                eqEquipmentService.updateByBo(bo);
            }
        }
        return toAjax(eqAreaService.deleteWithValidByIds(List.of(areaIds), true));
    }

    /**
     * 首页查看设备列表
     */
    @PostMapping("/list")
    public TableDataInfo<EqEquipmentVo> list(EqAppHomeBo bo, PageQuery pageQuery){
        //当前用户为家庭主体 切换用户后需要传输用户id
        //zc todo 需要返回半开门设置
        Long currentUserId = LoginHelper.getUserId();
        boolean shared=true;
        List<Long> equipmentIdIds=null;
        if (bo.getUserId() == null) {
            bo.setUserId(currentUserId);
            shared=false;
        }
        equipmentIdIds =checkUserId(bo.getUserId(), currentUserId);
        // 下面返回的状态 会在设备状态变化时更新设备状态  状态更新由iot触发
        EqEquipmentBo eqEquipmentBo = new EqEquipmentBo();
        eqEquipmentBo.setUserId(bo.getUserId());
        eqEquipmentBo.setAreaId(bo.getAreaId());
        return eqEquipmentService.queryPageList(eqEquipmentBo, pageQuery,shared,equipmentIdIds); //在设备表中增加了分布id
    }

    public TableDataInfo<EqEquipmentVo> listForWebSocket(EqAppHomeBo bo, PageQuery pageQuery,LoginUser loginUser){
        //当前用户为家庭主体 切换用户后需要传输用户id
//        Long currentUserId = LoginHelper.getUserId();
        Long currentUserId = loginUser.getUserId();
        boolean shared=true;
        List<Long> equipmentIdIds=null;
        if (bo.getUserId() == null) {
            bo.setUserId(currentUserId);
            shared=false;
        }
        equipmentIdIds =checkUserId(bo.getUserId(), currentUserId);
        // 下面返回的状态 会在设备状态变化时更新设备状态  状态更新由iot触发
        EqEquipmentBo eqEquipmentBo = new EqEquipmentBo();
        eqEquipmentBo.setUserId(bo.getUserId());
        eqEquipmentBo.setAreaId(bo.getAreaId());
        return eqEquipmentService.queryPageList(eqEquipmentBo, pageQuery,shared,equipmentIdIds); //在设备表中增加了分布id
    }

    /**
     * 检查要查询的userId 是否为分享给当前用户的userId
     * 如果不是 则抛出异常
     * @param userId
     * @param currentUserId
     */
    private List<Long> checkUserId(Long userId, Long currentUserId) {
        if (!currentUserId.equals(userId)){
            EqShareBo eqShareBo = new EqShareBo();
            eqShareBo.setShareUserId(userId);
            eqShareBo.setSharedUserId(currentUserId);
            List<EqShareVo> eqShareVos = shareService.queryList(eqShareBo);
            if (CollectionUtils.isEmpty(eqShareVos)){
                throw new RuntimeException("您没有权限查看该设备");
            }else {
                String ids= eqShareVos.get(0).getSharedEquipmentIds();
                return Arrays.stream(ids.split(",")).map(Long::valueOf).collect(Collectors.toList());
            }
        }
        return null;
    }


    /**
     * 设备重排
     * @param bos
     * @return
     */
    @PutMapping("/orderList")
    public R<Void> list(@RequestBody List<EqAppHomeBo> bos){
        return toAjax(eqEquipmentService.updateByBos(bos));
    }

    /**
     * 修改设备信息
     */
    @Log(title = "设备信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping("/editEquipment")
    public R<Void> editEquipment(@RequestBody EqEquipmentBo bo) {
        return toAjax(eqEquipmentService.updateByBo(bo));
    }

    /**
     * 设备详情 (暂时无用)
     * 传参 设备id
     */
    /*@GetMapping("/info")
    public R<EqEquipmentVo> info(EqAppHomeBo bo){
        if (bo.getEquipmentId() == null) throw new ServiceException("设备ID不能为空");
        return R.ok(eqEquipmentService.queryById(bo.getEquipmentId()));
    }*/

    /**
     * 密码验证
     * @param bo
     * @return
     */
    @GetMapping("/checkPassword")
    public R<Boolean> checkPassword(EqAppHomeBo bo){
        //密码验证
        if (bo.getUserId()==null||bo.getPassword()== null) throw new ServiceException("用户ID或密码不能为空");
        SysUserVo sysUserVo = userService.selectUserById(bo.getUserId());
        if (sysUserVo == null) throw new ServiceException("用户不存在");
        return R.ok(BCrypt.checkpw(bo.getPassword(), sysUserVo.getPassword()));
    }

    private final ScheduledExecutorService scheduledExecutorService;

    /**
     * 发送websocket消息
     * @param msg
     * @return
     */
    @GetMapping("/sendWebSocketMsg")
    public R<Void> sendWebSocketMsg(String msg){
        Long userId = LoginHelper.getUserId();
        scheduledExecutorService.schedule(() -> {
            WebSocketMessageDto dto = new WebSocketMessageDto();
            dto.setMessage(msg);
            dto.setSessionKeys(List.of(userId));
            WebSocketUtils.publishMessage(dto);
        }, 3, TimeUnit.SECONDS);
        return R.ok();
    }


}

