package org.example.session08.repository;

import jakarta.transaction.Transactional;
import org.example.session08.entity.Ticket;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

public interface TicketRepository
        extends JpaRepository<Ticket, Long> {

    @Modifying
    @Transactional
    @Query("""
        UPDATE Ticket t
        SET t.status = 'CANCELED'
        WHERE t.id = :ticketId
    """)
    int cancelTicket(
            @Param("ticketId") Long ticketId
    );
}