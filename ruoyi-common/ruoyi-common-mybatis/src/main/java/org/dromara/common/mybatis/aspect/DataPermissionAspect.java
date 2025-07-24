package org.dromara.common.mybatis.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.reflect.MethodSignature;
import org.dromara.common.mybatis.annotation.DataPermission;
import org.dromara.common.mybatis.helper.DataPermissionHelper;
import org.springframework.core.annotation.AnnotationUtils;

/**
 * 数据权限处理
 *
 * @author Lion Li
 */
@Slf4j
@Aspect
public class DataPermissionAspect {

    /**
     * 处理请求前执行
     */
    @Before(value = "@annotation(org.dromara.common.mybatis.annotation.DataPermission) || @within(org.dromara.common.mybatis.annotation.DataPermission)")
    public void doBefore(JoinPoint joinPoint) {
        DataPermission dataPermission = null;
        // 优先获取方法上的注解
        if (joinPoint.getSignature() instanceof MethodSignature signature) {
            dataPermission = AnnotationUtils.findAnnotation(signature.getMethod(), DataPermission.class);
//            log.info("数据权限处理器拦截方法: {}\t方法是否具有数据权限注解：{}", signature.getMethod().getName(),dataPermission != null);
        }

        // 如果方法上不存在，则获取类上的注解
        if (dataPermission == null) {
            dataPermission = AnnotationUtils.findAnnotation(joinPoint.getTarget().getClass(), DataPermission.class);
//            log.info("数据权限处理器拦截类: {}\t类是否具有数据权限注解：{}", joinPoint.getTarget().getClass().getCanonicalName(),dataPermission != null);
        }
//        log.info("数据权限注解：{}",dataPermission);
        // 因为处理条件是 @annotation(DataPermission) || @within(DataPermission) ，所以方法上的注解或者类上的注解必然会一个不为空，否则不会进入到此代理方法
        DataPermissionHelper.setPermission(dataPermission);
    }

    /**
     * 处理完请求后执行
     *
     * @param joinPoint 切点
     */
    @AfterReturning(pointcut = "@annotation(dataPermission)")
    public void doAfterReturning(JoinPoint joinPoint, DataPermission dataPermission) {
        DataPermissionHelper.removePermission();
    }

    /**
     * 拦截异常操作
     *
     * @param joinPoint 切点
     * @param e         异常
     */
    @AfterThrowing(value = "@annotation(dataPermission)", throwing = "e")
    public void doAfterThrowing(JoinPoint joinPoint, DataPermission dataPermission, Exception e) {
        DataPermissionHelper.removePermission();
    }

}
