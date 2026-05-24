package org.example.session08.aspect;

import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.*;
import org.example.session08.repository.FlightRepository;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class BusinessRuleAspect {

    private final FlightRepository flightRepository;

    @Before("""
        execution(* org.example.session08.service.TicketService.cancelTicket(..))
        && args(ticketId)
    """)
    public void checkCancelRule(Long ticketId) {

        LocalDateTime departureTime =
                flightRepository
                        .getDepartureTimeByTicketId(ticketId);

        if (departureTime == null) {
            throw new RuntimeException(
                    "Flight not found"
            );
        }

        long hours =
                Duration.between(
                        LocalDateTime.now(),
                        departureTime
                ).toHours();

        if (hours < 24) {
            throw new RuntimeException(
                    "Cannot cancel ticket within 24 hours before departure"
            );
        }
    }
}