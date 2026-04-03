package org.dromara.system.saas.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.common.mybatis.annotation.DataColumn;
import org.dromara.common.mybatis.annotation.DataPermission;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.saas.domain.SysSaasUser;
import org.dromara.system.saas.domain.vo.SysSaasUserExportVo;
import org.dromara.system.saas.domain.vo.SysSaasUserVo;

import java.util.List;

/**
 * 用户表 数据层
 *
 * @author Lion Li
 */
@Mapper
public interface SysSaasUserMapper extends BaseMapperPlus<SysSaasUser, SysSaasUserVo> {

    @DataPermission({
        @DataColumn(key = "deptName", value = "u.dept_id"),
        @DataColumn(key = "userName", value = "u.user_id")
    })
    Page<SysSaasUserVo> selectPageUserList(@Param("page") Page<SysSaasUser> page, @Param(Constants.WRAPPER) Wrapper<SysSaasUser> queryWrapper);

    @DataPermission({
        @DataColumn(key = "deptName", value = "dept_id"),
        @DataColumn(key = "userName", value = "user_id")
    })
    List<SysSaasUserVo> selectUserList(@Param(Constants.WRAPPER) Wrapper<SysSaasUser> queryWrapper);

    /**
     * 根据条件分页查询用户列表
     *
     * @param queryWrapper 查询条件
     * @return 用户信息集合信息
     */
    @DataPermission({
        @DataColumn(key = "deptName", value = "d.dept_id"),
        @DataColumn(key = "userName", value = "u.user_id")
    })
    List<SysSaasUserExportVo> selectUserExportList(@Param(Constants.WRAPPER) Wrapper<SysSaasUser> queryWrapper);

    /**
     * 根据条件分页查询已配用户角色列表
     *
     * @param queryWrapper 查询条件
     * @return 用户信息集合信息
     */
    @DataPermission({
        @DataColumn(key = "deptName", value = "d.dept_id"),
        @DataColumn(key = "userName", value = "u.user_id")
    })
    Page<SysSaasUserVo> selectAllocatedList(@Param("page") Page<SysSaasUser> page, @Param(Constants.WRAPPER) Wrapper<SysSaasUser> queryWrapper);

    /**
     * 根据条件分页查询未分配用户角色列表
     *
     * @param queryWrapper 查询条件
     * @return 用户信息集合信息
     */
    @DataPermission({
        @DataColumn(key = "deptName", value = "d.dept_id"),
        @DataColumn(key = "userName", value = "u.user_id")
    })
    Page<SysSaasUserVo> selectUnallocatedList(@Param("page") Page<SysSaasUser> page, @Param(Constants.WRAPPER) Wrapper<SysSaasUser> queryWrapper);

    @DataPermission({
        @DataColumn(key = "deptName", value = "dept_id"),
        @DataColumn(key = "userName", value = "user_id")
    })
    long countUserById(Long userId);

    @Override
    @DataPermission({
        @DataColumn(key = "deptName", value = "dept_id"),
        @DataColumn(key = "userName", value = "user_id")
    })
    int update(@Param(Constants.ENTITY) SysSaasUser user, @Param(Constants.WRAPPER) Wrapper<SysSaasUser> updateWrapper);

    @Override
    @DataPermission({
        @DataColumn(key = "deptName", value = "dept_id"),
        @DataColumn(key = "userName", value = "user_id")
    })
    int updateById(@Param(Constants.ENTITY) SysSaasUser user);

}
