package com.example.checkin.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ServiceLogAspect {
    private static final Logger log = LoggerFactory.getLogger(ServiceLogAspect.class);

    @Pointcut("execution(* com.example.checkin.service.*.*(..))")
    public void serviceMethod() {}

    @Around("serviceMethod()")
    public Object logTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        Object result = joinPoint.proceed(); //执行 Service 方法
        long end = System.currentTimeMillis();
        long cost = end - start;

        log.info("{} 方法执行耗时：{}ms", joinPoint.getSignature().toShortString(), cost);
        return result;
    }
}