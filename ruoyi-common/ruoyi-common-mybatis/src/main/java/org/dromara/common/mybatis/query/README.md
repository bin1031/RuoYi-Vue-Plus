## 多条件多表查询功能优化

- 解决的问题
在单表列表查询，多表联查列表查询，需要手动拼接条件，容易出错；这里引入工具类QueryUtil，通过Bo对象，自动拼接查询条件，减少手动拼接条件代码，提高开发效率。

```java
//项目内存在的代码片段
public List<SysDeptVo> selectDeptList(SysDeptBo dept) {
    LambdaQueryWrapper<SysDept> lqw = buildQueryWrapper(dept);
    return baseMapper.selectDeptList(lqw);
}
private LambdaQueryWrapper<SysDept> buildQueryWrapper(SysDeptBo bo) {
    LambdaQueryWrapper<SysDept> lqw = Wrappers.lambdaQuery();
    lqw.eq(SysDept::getDelFlag, SystemConstants.NORMAL);
    lqw.eq(ObjectUtil.isNotNull(bo.getDeptId()), SysDept::getDeptId, bo.getDeptId());
    lqw.eq(ObjectUtil.isNotNull(bo.getParentId()), SysDept::getParentId, bo.getParentId());
    lqw.like(StringUtils.isNotBlank(bo.getDeptName()), SysDept::getDeptName, bo.getDeptName());
    lqw.like(StringUtils.isNotBlank(bo.getDeptCategory()), SysDept::getDeptCategory, bo.getDeptCategory());
    lqw.eq(StringUtils.isNotBlank(bo.getStatus()), SysDept::getStatus, bo.getStatus());
    lqw.orderByAsc(SysDept::getAncestors);
    lqw.orderByAsc(SysDept::getParentId);
    lqw.orderByAsc(SysDept::getOrderNum);
    lqw.orderByAsc(SysDept::getDeptId);
    return lqw;
}
```
以上面这段代码为例，查询部门列表，buildQueryWrapper方法中使用了eq,like, orderByAsc等wapper中的条件方法，直接返回wrapper，无需再手动添加条件。
而在每个查询时都需要写这buildQueryWrapper方法，每次写条件拼接，易出错

这里改进为：扩展Bo, 为字段添加注解
```java
    @Data
    public class SysDeptBo extends BaseEntity {
        /**
         * 祖级列表
         */
        @QueryCriteria(exit = true, order = "asc")
        private String ancestors;
    
        /**
         * 父部门ID
         */
        @QueryCriteria(order = "asc")
        private Long parentId;
        /**
         * 显示顺序
         */
        @NotNull(message = "显示顺序不能为空")
        @QueryCriteria(exit = true, order = "asc")
        private Integer orderNum;
    
        /**
         * 部门id
         */
        @QueryCriteria(order = "asc")
        private Long deptId;
    
        /**
         * 部门名称
         */
        @NotBlank(message = "部门名称不能为空")
        @Size(min = 0, max = 30, message = "部门名称长度不能超过{max}个字符")
        @QueryCriteria(criteria = QueryUtil.like)
        private String deptName;
    
        /**
         * 部门类别编码
         */
        @Size(min = 0, max = 100, message = "部门类别编码长度不能超过{max}个字符")
        @QueryCriteria(criteria = QueryUtil.like)
        private String deptCategory;
    
        /**
         * 负责人
         */
        private Long leader;
    
        /**
         * 联系电话
         */
        @Size(min = 0, max = 11, message = "联系电话长度不能超过{max}个字符")
        private String phone;
    
        /**
         * 邮箱
         */
        @Email(message = "邮箱格式不正确")
        @Size(min = 0, max = 50, message = "邮箱长度不能超过{max}个字符")
        private String email;
    
        /**
         * 部门状态（0正常 1停用）
         */
        private String status;
        /**
         * 删除标志（0代表存在 2代表删除）
         */
        private String delFlag;
    }
    
    public List<SysDeptVo> selectDeptList(SysDeptBo dept) {
        dept.setDelFlag(SystemConstants.NORMAL);
        return baseMapper.selectDeptList(QueryUtil.toWrapper(dept));
    }
    //为什么Bo中字段顺序改了，因为排序有前后顺序
    //为什么需要添加dept.setDelFlag(SystemConstants.NORMAL);这行代码，因为删除标志是默认的，在查询时，需要添加该条件，否则会查出所有数据
```
以上两种写法结果等价
```
使用前提：
1.domain添加qo，或者使用已有的Bo，甚至就使用domain，
2.使用@QueryCriteria注解修饰Qo中的实例字段，如果字段不配置注解，则使用默认配置
3.使用mybatis-plus wrapper查询列表
```
```
原理和使用介绍：
1、通过@QueryCriteria注解的参数criteria，可配置条件，包含多种sql查询类型，如eq,like,gt,lt,in,isNull,between等，详情查看QueryUtil工具类注释
2、若字段不需要被加入sql条件中，注解参数exit设置为true
3、当qo中的实例字段的值为null时，该字段的查询条件将不被加入sql条件
4、当表中的字段如dept_id，在一个接口中出现场景<1>筛选dept_id为null <2>筛选dept_id=xxx，可在qo中加入两个实例字段，名字自定义，注解参数name都设为dept_id，即可同时满足场景<1>和场景<2>
5、通过注解参数order,可实现字段排序
6、当实例字段和注解参数name相同时，可省略注解参数name，多表联查可通过 @QueryCriteria(name = "table.fieldName")配置具有别名的字段
7、or条件不支持，需自行拼接wapper
```
### 根据自身的业务需求，可自定义规则，如：
- 前端不需要多余的参数，那么就可以扩展一个qo类，那么在前端的接口文档中就无需显示多余的参数，减少前后的沟通成本
- QueryUtil.toWrapper(查询对象)， 查询对象中的非static字段都会默认参与条件拼接，可以根据自己需要，考虑是否需要必须使用注解才参与
