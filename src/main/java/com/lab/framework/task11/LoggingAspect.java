package com.lab.framework.task11;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    @Around("execution(* com.lab.framework.task11.MonitoredService.doWork(..))")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long endTime = System.currentTimeMillis();
        System.out.println(
                "AOP: Метод " + joinPoint.getSignature().getName() +
                        " выполнен за " + (endTime - startTime) + " мс"
        );
        return result;
    }
}