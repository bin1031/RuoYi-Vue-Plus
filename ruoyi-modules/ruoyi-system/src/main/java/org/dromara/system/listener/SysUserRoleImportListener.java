package org.dromara.system.listener;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HtmlUtil;
import cn.idev.excel.context.AnalysisContext;
import cn.idev.excel.event.AnalysisEventListener;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.SpringUtils;
import org.dromara.common.core.utils.StreamUtils;
import org.dromara.common.core.utils.ValidatorUtils;
import org.dromara.common.excel.core.ExcelListener;
import org.dromara.common.excel.core.ExcelResult;
import org.dromara.system.domain.SysUserRole;
import org.dromara.system.domain.vo.SysRoleVo;
import org.dromara.system.domain.vo.SysUserRoleImportVo;
import org.dromara.system.domain.vo.SysUserVo;
import org.dromara.system.mapper.SysUserRoleMapper;
import org.dromara.system.service.ISysRoleService;
import org.dromara.system.service.ISysUserService;

import java.util.List;
import java.util.Map;

/**
 * 系统用户自定义导入
 *
 * @author Lion Li
 */
@Slf4j
public class SysUserRoleImportListener extends AnalysisEventListener<SysUserRoleImportVo> implements ExcelListener<SysUserRoleImportVo> {

    private final ISysUserService userService;
    private final ISysRoleService roleService;
    private final SysUserRoleMapper userRoleMapper;

    private final Boolean assign;
    private final Map<String, Long> roleKeyIdMap;

    private int successNum = 0;
    private int failureNum = 0;
    private final StringBuilder successMsg = new StringBuilder();
    private final StringBuilder failureMsg = new StringBuilder();

    public SysUserRoleImportListener(Boolean assign) {
        this.userService = SpringUtils.getBean(ISysUserService.class);
        this.roleService = SpringUtils.getBean(ISysRoleService.class);
        this.userRoleMapper = SpringUtils.getBean(SysUserRoleMapper.class);
        this.assign = assign;
        this.roleKeyIdMap = StreamUtils.toMap(roleService.selectRoleAll(), SysRoleVo::getRoleKey, SysRoleVo::getRoleId);
    }

    @Override
    public void invoke(SysUserRoleImportVo record, AnalysisContext context) {
        try {
            ValidatorUtils.validate(record);

            Long roleId = roleKeyIdMap.get(record.getRoleKey());
            if (ObjectUtil.isNull(roleId)) {
                failureNum++;
                failureMsg.append("<br/>").append(failureNum).append("、角色标识 [").append(record.getRoleKey()).append("] 不存在");
                return;
            } else {
                roleService.checkRoleDataScope(roleId);
            }

            SysUserVo sysUser = this.userService.selectUserByUserName(record.getUserName());
            if (ObjectUtil.isNull(sysUser)) {
                failureNum++;
                failureMsg.append("<br/>").append(failureNum).append("、账号 [").append(record.getUserName()).append("] 不存在");
                return;
            }
            Long userId = sysUser.getUserId();
            SysUserRole userRole = new SysUserRole();
            userRole.setRoleId(roleId);
            userRole.setUserId(userId);
            if (assign) {
                Long count = userRoleMapper.selectCount(new LambdaQueryWrapper<SysUserRole>()
                    .eq(SysUserRole::getRoleId, roleId)
                    .eq(SysUserRole::getUserId, userId)
                );
                if (count == 0) {
                    userRoleMapper.insert(userRole);
                    successMsg.append("<br/>").append(++successNum).append("、账号 [").append(record.getUserName()).append("] 分配角色成功");
                } else {
                    successMsg.append("<br/>").append(++successNum).append("、账号 [").append(record.getUserName()).append("] 已存在角色，无需重复分配");
                }
            } else {
                userRoleMapper.delete(new LambdaQueryWrapper<SysUserRole>()
                    .eq(SysUserRole::getRoleId, roleId)
                    .eq(SysUserRole::getUserId, userId)
                );
                successNum++;
                successMsg.append("<br/>").append(successNum).append("、账号 [").append(record.getUserName()).append("] 取消角色成功");
            }

        } catch (Exception e) {
            failureNum++;
            String msg = "<br/>" + failureNum + "、账号 " + HtmlUtil.cleanHtmlTag(ObjectUtil.defaultIfNull(record.getUserName(), "未知账号")) + " 操作失败：";
            String message = e.getMessage();
            if (e instanceof ConstraintViolationException cvException) {
                message = StreamUtils.join(cvException.getConstraintViolations(), ConstraintViolation::getMessage, ", ");
            }
            failureMsg.append(msg).append(message);
            log.error(msg, e);
        }
    }

    @Override
    public void doAfterAllAnalysed(AnalysisContext context) {

    }

    @Override
    public ExcelResult<SysUserRoleImportVo> getExcelResult() {
        return new ExcelResult<>() {

            @Override
            public String getAnalysis() {
                if (failureNum > 0) {
                    failureMsg.insert(0, "很抱歉，导入失败！共 " + failureNum + " 条数据格式不正确，错误如下：");
                    throw new ServiceException(failureMsg.toString());
                } else {
                    successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
                }
                return successMsg.toString();
            }

            @Override
            public List<SysUserRoleImportVo> getList() {
                return null;
            }

            @Override
            public List<String> getErrorList() {
                return null;
            }
        };
    }
}
