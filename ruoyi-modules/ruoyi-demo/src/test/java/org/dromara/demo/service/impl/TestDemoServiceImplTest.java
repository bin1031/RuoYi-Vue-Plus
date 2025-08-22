package org.dromara.demo.service.impl;

import jakarta.annotation.Resource;
import org.dromara.demo.BaseDbUnitTest;
import org.dromara.demo.domain.bo.TestDemoBo;
import org.dromara.demo.domain.vo.TestDemoVo;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 测试 TestDemoServiceImpl 的测试类
 */
@Import(
    value = {
        TestDemoServiceImpl.class
    }
)
@DisplayName("测试单表单元测试案例")
class TestDemoServiceImplTest extends BaseDbUnitTest {

    private @Resource TestDemoServiceImpl testDemoService;

    @Test
    @Order(1)
    @DisplayName("测试查询单个数据")
    void testQueryById() {
        TestDemoVo testDemoVo = testDemoService.queryById(1L);
        assertNotNull(testDemoVo, "查询结果不应为 null");
    }

    @Test
    @Order(1)
    @DisplayName("测试插入单个数据")
    @Transactional
    @Rollback
    void testInsertByBo() {
        TestDemoBo testDemoBo = new TestDemoBo();
        testDemoBo.setDeptId(101L);
        testDemoBo.setUserId(1L);
        testDemoBo.setOrderNum(1);
        testDemoBo.setTestKey("test_key" + System.currentTimeMillis());
        testDemoBo.setValue("test_value" + System.currentTimeMillis());
        testDemoBo.setVersion(1L);
        Boolean b = testDemoService.insertByBo(testDemoBo);
        assertTrue(b, "插入失败");
    }
}
