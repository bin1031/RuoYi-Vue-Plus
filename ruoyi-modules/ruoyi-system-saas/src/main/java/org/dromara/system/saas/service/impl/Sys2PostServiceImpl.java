package org.dromara.system.saas.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.constant.UserConstants;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StreamUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.helper.DataBaseHelper;
import org.dromara.system.saas.domain.Sys2Dept;
import org.dromara.system.saas.domain.Sys2Post;
import org.dromara.system.saas.domain.Sys2UserPost;
import org.dromara.system.saas.domain.bo.Sys2PostBo;
import org.dromara.system.saas.domain.vo.Sys2PostVo;
import org.dromara.system.saas.mapper.Sys2DeptMapper;
import org.dromara.system.saas.mapper.Sys2PostMapper;
import org.dromara.system.saas.mapper.Sys2UserPostMapper;
import org.dromara.system.saas.service.ISys2PostService;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 岗位信息 服务层处理
 *
 * @author Lion Li
 */
@RequiredArgsConstructor
@Service
public class Sys2PostServiceImpl implements ISys2PostService {

    private final Sys2PostMapper baseMapper;
    private final Sys2DeptMapper deptMapper;
    private final Sys2UserPostMapper userPostMapper;

    @Override
    public TableDataInfo<Sys2PostVo> selectPagePostList(Sys2PostBo post, PageQuery pageQuery) {
        Page<Sys2PostVo> page = baseMapper.selectPagePostList(pageQuery.build(), buildQueryWrapper(post));
        return TableDataInfo.build(page);
    }

    /**
     * 查询岗位信息集合
     *
     * @param post 岗位信息
     * @return 岗位信息集合
     */
    @Override
    public List<Sys2PostVo> selectPostList(Sys2PostBo post) {
        return baseMapper.selectVoList(buildQueryWrapper(post));
    }

    /**
     * 根据查询条件构建查询包装器
     *
     * @param bo 查询条件对象
     * @return 构建好的查询包装器
     */
    private LambdaQueryWrapper<Sys2Post> buildQueryWrapper(Sys2PostBo bo) {
        LambdaQueryWrapper<Sys2Post> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(StringUtils.isNotBlank(bo.getPostCode()), Sys2Post::getPostCode, bo.getPostCode())
            .like(StringUtils.isNotBlank(bo.getPostCategory()), Sys2Post::getPostCategory, bo.getPostCategory())
            .like(StringUtils.isNotBlank(bo.getPostName()), Sys2Post::getPostName, bo.getPostName())
            .eq(StringUtils.isNotBlank(bo.getStatus()), Sys2Post::getStatus, bo.getStatus())
            .orderByAsc(Sys2Post::getPostSort);
        if (ObjectUtil.isNotNull(bo.getDeptId())) {
            //优先单部门搜索
            wrapper.eq(Sys2Post::getDeptId, bo.getDeptId());
        } else if (ObjectUtil.isNotNull(bo.getBelongDeptId())) {
            //部门树搜索
            wrapper.and(x -> {
                List<Long> deptIds = deptMapper.selectList(new LambdaQueryWrapper<Sys2Dept>()
                        .select(Sys2Dept::getDeptId)
                        .apply(DataBaseHelper.findInSet(bo.getBelongDeptId(), "ancestors")))
                    .stream()
                    .map(Sys2Dept::getDeptId)
                    .collect(Collectors.toList());
                deptIds.add(bo.getBelongDeptId());
                x.in(Sys2Post::getDeptId, deptIds);
            });
        }
        return wrapper;
    }

    /**
     * 查询所有岗位
     *
     * @return 岗位列表
     */
    @Override
    public List<Sys2PostVo> selectPostAll() {
        return baseMapper.selectVoList(new QueryWrapper<>());
    }

    /**
     * 通过岗位ID查询岗位信息
     *
     * @param postId 岗位ID
     * @return 角色对象信息
     */
    @Override
    public Sys2PostVo selectPostById(Long postId) {
        return baseMapper.selectVoById(postId);
    }

    /**
     * 根据用户ID获取岗位选择框列表
     *
     * @param userId 用户ID
     * @return 选中岗位ID列表
     */
    @Override
    public List<Long> selectPostListByUserId(Long userId) {
        List<Sys2PostVo> list = baseMapper.selectPostsByUserId(userId);
        return StreamUtils.toList(list, Sys2PostVo::getPostId);
    }

    /**
     * 通过岗位ID串查询岗位
     *
     * @param postIds 岗位id串
     * @return 岗位列表信息
     */
    @Override
    public List<Sys2PostVo> selectPostByIds(List<Long> postIds) {
        return baseMapper.selectVoList(new LambdaQueryWrapper<Sys2Post>()
            .select(Sys2Post::getPostId, Sys2Post::getPostName, Sys2Post::getPostCode)
            .eq(Sys2Post::getStatus, UserConstants.POST_NORMAL)
            .in(CollUtil.isNotEmpty(postIds), Sys2Post::getPostId, postIds));
    }

    /**
     * 校验岗位名称是否唯一
     *
     * @param post 岗位信息
     * @return 结果
     */
    @Override
    public boolean checkPostNameUnique(Sys2PostBo post) {
        boolean exist = baseMapper.exists(new LambdaQueryWrapper<Sys2Post>()
            .eq(Sys2Post::getPostName, post.getPostName())
            .ne(ObjectUtil.isNotNull(post.getPostId()), Sys2Post::getPostId, post.getPostId()));
        return !exist;
    }

    /**
     * 校验岗位编码是否唯一
     *
     * @param post 岗位信息
     * @return 结果
     */
    @Override
    public boolean checkPostCodeUnique(Sys2PostBo post) {
        boolean exist = baseMapper.exists(new LambdaQueryWrapper<Sys2Post>()
            .eq(Sys2Post::getPostCode, post.getPostCode())
            .ne(ObjectUtil.isNotNull(post.getPostId()), Sys2Post::getPostId, post.getPostId()));
        return !exist;
    }

    /**
     * 通过岗位ID查询岗位使用数量
     *
     * @param postId 岗位ID
     * @return 结果
     */
    @Override
    public long countUserPostById(Long postId) {
        return userPostMapper.selectCount(new LambdaQueryWrapper<Sys2UserPost>().eq(Sys2UserPost::getPostId, postId));
    }

    /**
     * 通过部门ID查询岗位使用数量
     *
     * @param deptId 部门id
     * @return 结果
     */
    @Override
    public long countPostByDeptId(Long deptId) {
        return baseMapper.selectCount(new LambdaQueryWrapper<Sys2Post>().eq(Sys2Post::getDeptId, deptId));
    }

    /**
     * 删除岗位信息
     *
     * @param postId 岗位ID
     * @return 结果
     */
    @Override
    public int deletePostById(Long postId) {
        return baseMapper.deleteById(postId);
    }

    /**
     * 批量删除岗位信息
     *
     * @param postIds 需要删除的岗位ID
     * @return 结果
     */
    @Override
    public int deletePostByIds(Long[] postIds) {
        for (Long postId : postIds) {
            Sys2Post post = baseMapper.selectById(postId);
            if (countUserPostById(postId) > 0) {
                throw new ServiceException(String.format("%1$s已分配，不能删除!", post.getPostName()));
            }
        }
        return baseMapper.deleteByIds(Arrays.asList(postIds));
    }

    /**
     * 新增保存岗位信息
     *
     * @param bo 岗位信息
     * @return 结果
     */
    @Override
    public int insertPost(Sys2PostBo bo) {
        Sys2Post post = MapstructUtils.convert(bo, Sys2Post.class);
        return baseMapper.insert(post);
    }

    /**
     * 修改保存岗位信息
     *
     * @param bo 岗位信息
     * @return 结果
     */
    @Override
    public int updatePost(Sys2PostBo bo) {
        Sys2Post post = MapstructUtils.convert(bo, Sys2Post.class);
        return baseMapper.updateById(post);
    }
}
