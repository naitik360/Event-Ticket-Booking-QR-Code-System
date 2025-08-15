package com.eventbooking.EventBookingApplication.respository;
import com.eventbooking.EventBookingApplication.entity.enums.TicketStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import com.eventbooking.EventBookingApplication.entity.Ticket;
import java.util.Optional;

public interface TicketRepository extends JpaRepository<Ticket,Long> {
    Optional<Ticket> findByCode(String code);
    long countByEvent_IdAndStatus(Long eventId, TicketStatus status);
}
