package tn.esprit.backend.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
@Order(2)
public class PerformanceAspect {

    private static final long SEUIL_MS = 1000;

    @Around("execution(* tn.esprit.backend.service..*(..))")
    public Object mesurerTemps(ProceedingJoinPoint joinPoint) throws Throwable {
        long debut = System.currentTimeMillis();
        try {
            return joinPoint.proceed();
        } finally {
            long duree = System.currentTimeMillis() - debut;
            String methode = joinPoint.getSignature().toShortString();
            if (duree > SEUIL_MS) {
                log.warn("[PERFORMANCE] Methode LENTE : {} a pris {} ms (> {} ms)", methode, duree, SEUIL_MS);
            } else {
                log.info("[PERFORMANCE] {} executee en {} ms", methode, duree);
            }
        }
    }
}
