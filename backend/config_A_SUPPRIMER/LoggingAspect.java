package tn.esprit.backend.config;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import tools.jackson.databind.json.JsonMapper;

@Slf4j
@Aspect
@Component
@Order(1)
@AllArgsConstructor
public class LoggingAspect {

    private final JsonMapper jsonMapper;

    @Before("execution(* tn.esprit.backend.service..*(..))")
    public void logAvant(JoinPoint joinPoint) {
        log.info("[AVANT] Methode appelee : {} | Parametres : {}",
                joinPoint.getSignature().toShortString(),
                formater(joinPoint.getArgs()));
    }

    @After("execution(* tn.esprit.backend.service..*(..))")
    public void logApres(JoinPoint joinPoint) {
        log.info("[APRES] Fin de la methode : {}", joinPoint.getSignature().toShortString());
    }

    // Affiche les valeurs des objets en JSON (les entites n'ont pas de toString)
    private String formater(Object[] args) {
        try {
            return jsonMapper.writeValueAsString(args);
        } catch (Exception e) {
            return java.util.Arrays.toString(args);
        }
    }
}
