package com.eventbooking.EventBookingApplication.service;
import com.eventbooking.EventBookingApplication.entity.Ticket;
import com.eventbooking.EventBookingApplication.entity.enums.TicketStatus;
import com.eventbooking.EventBookingApplication.exception.NotFoundException;
import com.eventbooking.EventBookingApplication.respository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service @RequiredArgsConstructor
public class TicketService {
    private final TicketRepository ticketRepo;

    public Ticket getByCode(String code) {
        return ticketRepo.findByCode(code)
                .orElseThrow(() -> new NotFoundException("Invalid ticket code"));
    }

    @Transactional
    public String checkIn(String code) {
        Ticket t = getByCode(code);
        if (t.getStatus() == TicketStatus.USED) return "Already used";
        if (t.getStatus() == TicketStatus.CANCELLED) return "Ticket cancelled";
        t.setStatus(TicketStatus.USED);
        ticketRepo.save(t);
        return "Valid – check-in successful";
    }
}
