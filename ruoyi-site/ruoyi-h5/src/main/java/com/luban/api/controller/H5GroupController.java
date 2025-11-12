package com.luban.api.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.luban.api.entity.H5Group;
import com.luban.api.service.H5GroupService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * H5分组 前端控制器
 * </p>
 *
 * @author your-name
 */
@RestController
@RequestMapping("/h5-groups")
@Tag(name = "H5分组管理", description = "H5分组管理")
@Slf4j
public class H5GroupController {

    @Autowired
    private H5GroupService h5GroupService;

    /**
     * 查询所有H5分组
     *
     * @return H5分组列表
     */
    @Operation(summary = "查询所有H5分组")
    @GetMapping
    public List<H5Group> listAllH5Groups() {
        return h5GroupService.list();
    }

    /**
     * 分页查询H5分组
     *
     * @param pageNum  页码
     * @param pageSize 每页大小
     * @return H5分组分页数据
     */
    @Operation(summary = "分页查询H5分组")
    @GetMapping("/page")
    public IPage<H5Group> listH5GroupsByPage(@RequestParam(defaultValue = "1") Integer pageNum,
                                             @RequestParam(defaultValue = "10") Integer pageSize) {
        IPage<H5Group> page = new Page<>(pageNum, pageSize);
        return h5GroupService.page(page);
    }

    /**
     * 根据ID查询H5分组
     *
     * @param id H5分组ID
     * @return H5分组信息
     */
    @Operation(summary = "根据ID查询H5分组")
    @GetMapping("/{id}")
    public H5Group getH5GroupById(@PathVariable Long id) {
        return h5GroupService.getById(id);
    }

    /**
     * 根据父级ID查询子分组
     *
     * @param parentId 父级ID
     * @return 子分组列表
     */
    @Operation(summary = "根据父级ID查询子分组")
    @GetMapping("/children/{parentId}")
    public List<H5Group> getChildrenByParentId(@PathVariable Long parentId) {
        LambdaQueryWrapper<H5Group> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(H5Group::getParentId, parentId);
        return h5GroupService.list(queryWrapper);
    }

    /**
     * 创建H5分组
     *
     * @param h5Group H5分组信息
     * @return 创建结果
     */
    @Operation(summary = "创建H5分组")
    @PostMapping
    public boolean createH5Group(@RequestBody H5Group h5Group) {
        long currentTime = System.currentTimeMillis() / 1000;
        h5Group.setCreateTime(currentTime);
        h5Group.setUpdateTime(currentTime);
        return h5GroupService.save(h5Group);
    }

    /**
     * 更新H5分组
     *
     * @param id      H5分组ID
     * @param h5Group H5分组信息
     * @return 更新结果
     */
    @Operation(summary = "更新H5分组")
    @PutMapping("/{id}")
    public boolean updateH5Group(@PathVariable Long id, @RequestBody H5Group h5Group) {
        h5Group.setId(id);
        h5Group.setUpdateTime(System.currentTimeMillis() / 1000);
        return h5GroupService.updateById(h5Group);
    }

    /**
     * 删除H5分组
     *
     * @param id H5分组ID
     * @return 删除结果
     */
    @Operation(summary = "删除H5分组")
    @DeleteMapping("/{id}")
    public boolean deleteH5Group(@PathVariable Long id) {
        return h5GroupService.removeById(id);
    }
}