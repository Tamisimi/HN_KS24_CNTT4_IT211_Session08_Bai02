package org.example.session08.repository;

import jakarta.transaction.Transactional;
import org.example.session08.entity.Flight;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.Optional;

public interface FlightRepository
        extends JpaRepository<Flight, Long> {

    Optional<Flight> findByFlightNumber(String flightNumber);

    @Modifying
    @Transactional
    @Query("""
        UPDATE Flight f
        SET f.availableSeats = f.availableSeats - 1
        WHERE f.flightNumber = :flightNumber
        AND f.availableSeats > 0
    """)
    int decreaseSeat(
            @Param("flightNumber") String flightNumber
    );

    @Query("""
        SELECT f.departureTime
        FROM Flight f
        JOIN Ticket t ON t.flightId = f.id
        WHERE t.id = :ticketId
    """)
    LocalDateTime getDepartureTimeByTicketId(
            @Param("ticketId") Long ticketId
    );
}