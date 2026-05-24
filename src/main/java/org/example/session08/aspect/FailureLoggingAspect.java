package org.example.session08.aspect;

import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.example.session08.entity.ErrorLog;
import org.example.session08.repository.ErrorLogRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class FailureLoggingAspect {

    private final ErrorLogRepository errorLogRepository;

    @AfterThrowing(
            pointcut = """
                execution(* org.example.session08.service.*.*(..))
            """,
            throwing = "ex"
    )
    public void logError(
            JoinPoint joinPoint,
            Exception ex
    ) {

        ErrorLog log = ErrorLog.builder()
                .timestamp(LocalDateTime.now())
                .methodName(
                        joinPoint.getSignature().getName()
                )
                .exceptionMessage(ex.getMessage())
                .build();

        errorLogRepository.save(log);
    }
}