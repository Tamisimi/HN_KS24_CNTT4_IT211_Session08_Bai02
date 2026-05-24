package org.example.session08.aspect;
import org.aspectj.lang.*;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SanitizationAspect {

    @Around("""
        execution(* org.example.session08.service.TicketService.bookTicket(..))
    """)
    public Object sanitizePassengerName(
            ProceedingJoinPoint joinPoint
    ) throws Throwable {

        Object[] args = joinPoint.getArgs();

        String flightNumber = (String) args[0];

        String passengerName = (String) args[1];

        passengerName = passengerName
                .trim()
                .replaceAll("\\s+", " ")
                .toUpperCase();

        args[1] = passengerName;

        return joinPoint.proceed(args);
    }
}