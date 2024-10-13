package org.dromara.system.saas.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.utils.StreamUtils;
import org.dromara.common.mybatis.helper.DataBaseHelper;
import org.dromara.system.saas.domain.Sys2Dept;
import org.dromara.system.saas.domain.Sys2RoleDept;
import org.dromara.system.saas.mapper.Sys2DeptMapper;
import org.dromara.system.saas.mapper.Sys2RoleDeptMapper;
import org.dromara.system.saas.service.ISys2DataScopeService;

import java.util.List;

/**
 * 数据权限 实现
 * <p>
 * 注意: 此Service内不允许调用标注`数据权限`注解的方法
 * 例如: deptMapper.selectList 此 selectList 方法标注了`数据权限`注解 会出现循环解析的问题
 *
 * @author Lion Li
 */
@RequiredArgsConstructor
//@Service("sdss") 目前数据权限注解没有用，所以不需要用
public class Sys2DataScopeServiceImpl implements ISys2DataScopeService {

    private final Sys2RoleDeptMapper roleDeptMapper;
    private final Sys2DeptMapper deptMapper;

    /**
     * 获取角色自定义权限
     *
     * @param roleId 角色Id
     * @return 部门Id组
     */
    @Override
    public String getRoleCustom(Long roleId) {
        if (ObjectUtil.isNull(roleId)) {
            return "-1";
        }
        List<Sys2RoleDept> list = roleDeptMapper.selectList(
            new LambdaQueryWrapper<Sys2RoleDept>()
                .select(Sys2RoleDept::getDeptId)
                .eq(Sys2RoleDept::getRoleId, roleId));
        if (CollUtil.isNotEmpty(list)) {
            return StreamUtils.join(list, rd -> Convert.toStr(rd.getDeptId()));
        }
        return "-1";
    }

    /**
     * 获取部门及以下权限
     *
     * @param deptId 部门Id
     * @return 部门Id组
     */
    @Override
    public String getDeptAndChild(Long deptId) {
        if (ObjectUtil.isNull(deptId)) {
            return "-1";
        }
        List<Sys2Dept> deptList = deptMapper.selectList(new LambdaQueryWrapper<Sys2Dept>()
            .select(Sys2Dept::getDeptId)
            .apply(DataBaseHelper.findInSet(deptId, "ancestors")));
        List<Long> ids = StreamUtils.toList(deptList, Sys2Dept::getDeptId);
        ids.add(deptId);
        if (CollUtil.isNotEmpty(ids)) {
            return StreamUtils.join(ids, Convert::toStr);
        }
        return "-1";
    }

}
