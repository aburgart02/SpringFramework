package com.lab.framework.task23;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ExceptionHandlingAspect {

    @AfterThrowing(
            pointcut = "execution(* com.lab.framework.task23.RiskyService.*(..))",
            throwing = "ex"
    )
    public void handleException(JoinPoint joinPoint, Throwable ex) {
        System.out.println(
                "AOP: Перехвачено исключение в методе: " + joinPoint.getSignature().getName() +
                        ". Исключение: " + ex.getMessage()
        );
    }
}