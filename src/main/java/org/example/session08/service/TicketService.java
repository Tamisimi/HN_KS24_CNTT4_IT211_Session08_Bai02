package org.example.session08.service;

public interface TicketService {

    void bookTicket(
            String flightNumber,
            String passengerName
    );

    void cancelTicket(Long ticketId);
}