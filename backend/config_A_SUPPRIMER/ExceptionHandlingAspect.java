package tn.esprit.backend.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
@Order(3)
public class ExceptionHandlingAspect {

    @AfterThrowing(pointcut = "execution(* tn.esprit.backend.service..*(..))", throwing = "ex")
    public void gererException(JoinPoint joinPoint, Throwable ex) {
        log.error("[EXCEPTION] Methode : {} | Type : {} | Message : {}",
                joinPoint.getSignature().toShortString(),
                ex.getClass().getSimpleName(),
                ex.getMessage());
    }
}
