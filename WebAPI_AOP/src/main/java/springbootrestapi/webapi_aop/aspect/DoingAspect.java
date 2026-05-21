package springbootrestapi.webapi_aop.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(1)
public class DoingAspect {
    @Before("execution(* springbootrestapi.webapi_aop.service.*.*(..))")
    public void beforeProcess(JoinPoint joinPoint){
        System.out.println("Cài đặt các lệnh để xử lý trước khi thực thi hàm "+joinPoint.getSignature().getName());
        System.out.println("Ví dụ: Xác thực người dùng, validate dữ liêu...");
    }

    @Around("execution(* springbootrestapi.webapi_aop.service.*.*(..))")
    public Object aroundProccess(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        Long startTime = System.currentTimeMillis();
        Object object = proceedingJoinPoint.proceed();
        Long endTime = System.currentTimeMillis();
        Long totalTime = endTime - startTime;
        System.out.println("Hàm "+proceedingJoinPoint.getSignature().getName()+" xử lý hết "+totalTime+" ms");
        return object;
    }

    @After("execution(* springbootrestapi.webapi_aop.service.*.*(..))")
    public void afterProcess(JoinPoint joinPoint){
        System.out.println("Ghi log thực hiện đối với hàm "+joinPoint.getSignature().getName());
        System.out.println("Log ghi người thực hiện - ngày thực hiện - hành động thực hiện....");
    }
}
