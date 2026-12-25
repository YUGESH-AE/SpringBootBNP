package com.example.springbootbnp.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class LoggingAspect {

    @Around("execution(* com.example.springbootbnp.service.BeanLifeCycle.executeAroundAOP(..))")
    public Object executeAround(ProceedingJoinPoint joinPoint)throws Throwable{

        log.info("AOP: Before method execution");

        Object result=joinPoint.proceed();

        log.info("AOP: after method execution");

        return result;
    }
}
