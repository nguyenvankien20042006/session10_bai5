package com.example.bai5.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@Aspect
public class SystemMonitorAspect {
    @AfterThrowing(
            pointcut = "execution(* com.example.bai5.service.*.*(..))",
            throwing = "ex"
    )
    public void monitor(JoinPoint joinPoint, Exception ex) {
        String requestId = MDC.get("requestId");
        log.error("[{}] - [{}] - Error: {}",
                requestId,
                joinPoint.getSignature().getName(),
                ex.getMessage()
        );
    }
}
