package org.example.session08.service;

import lombok.RequiredArgsConstructor;
import org.example.session08.entity.Flight;
import org.example.session08.entity.Ticket;
import org.example.session08.repository.FlightRepository;
import org.example.session08.repository.TicketRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TicketServiceImpl implements TicketService {

    private final FlightRepository flightRepository;

    private final TicketRepository ticketRepository;

    @Override
    public void bookTicket(
            String flightNumber,
            String passengerName
    ) {

        Flight flight = flightRepository
                .findByFlightNumber(flightNumber)
                .orElseThrow(() ->
                        new RuntimeException("Flight not found"));

        int updated =
                flightRepository.decreaseSeat(flightNumber);

        if (updated == 0) {
            throw new RuntimeException(
                    "No available seats"
            );
        }

        Ticket ticket = Ticket.builder()
                .passengerName(passengerName)
                .flightId(flight.getId())
                .status("BOOKED")
                .build();

        ticketRepository.save(ticket);
    }

    @Override
    public void cancelTicket(Long ticketId) {

        int updated =
                ticketRepository.cancelTicket(ticketId);

        if (updated == 0) {
            throw new RuntimeException(
                    "Ticket not found"
            );
        }
    }
}