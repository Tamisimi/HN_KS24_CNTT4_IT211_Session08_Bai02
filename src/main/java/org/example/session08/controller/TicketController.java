package org.example.session08.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.session08.dto.BookingRequestDTO;
import org.example.session08.service.TicketService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService;

    @PostMapping("/book")
    public String bookTicket(
            @Valid
            @RequestBody
            BookingRequestDTO request
    ) {

        ticketService.bookTicket(
                request.getFlightNumber(),
                request.getPassengerName()
        );

        return "Book ticket success";
    }

    @PostMapping("/cancel/{ticketId}")
    public String cancelTicket(
            @PathVariable Long ticketId
    ) {

        ticketService.cancelTicket(ticketId);

        return "Cancel ticket success";
    }
}