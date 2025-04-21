package org.dromara.test;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import jakarta.annotation.Resource;
import org.dromara.common.mybatis.wrapper.AutoQueryWrapper;
import org.dromara.demo.domain.TestDemo;
import org.dromara.demo.mapper.TestDemoMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * 单元测试案例
 *
 * @author Lion Li
 */
@SpringBootTest // 此注解只能在 springboot 主包下使用 需包含 main 方法与 yml 配置文件
@DisplayName("条件构造器测试")
public class MyBatisPlusTest {

    @Resource
    TestDemoMapper testDemoMapper;

    /**
     * 没有TableName注解的类或@TableField(exist = false)的注解不能使用LambdaQueryWrapper
     */
    @Test
    public void test01() {
        try {
            testDemoMapper.selectOne(new LambdaQueryWrapper<TestDemo>()
                .like(TestDemo::getNickName, "狮子")
            );
        } catch (Exception e) {
            System.out.println("can not find lambda cache for this property [nickName] of entity [org.dromara.demo" +
                ".domain.TestDemo]");
        }
    }


    @Test
    public void test02() {
        AutoQueryWrapper<TestDemo> wrapper = new AutoQueryWrapper<TestDemo>()
            .like(TestDemo::getNickName, "狮子")
            .eq(TestDemo::getValue, "")// 自动判空
            .singleResult();// 保证结果只有一个

        // 如果子查询条件需要参数，可以这样设置，不需要再额外传递一个param
        wrapper.setParam(TestDemo::getUserName, "admin");

        System.out.println(testDemoMapper.queryOne(wrapper));

    }

}
