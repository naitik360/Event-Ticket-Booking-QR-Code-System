package com.eventbooking.EventBookingApplication.service;
import com.eventbooking.EventBookingApplication.dto.PurchaseRequest;
import com.eventbooking.EventBookingApplication.entity.Event;
import com.eventbooking.EventBookingApplication.entity.Order;
import com.eventbooking.EventBookingApplication.entity.Ticket;
import com.eventbooking.EventBookingApplication.entity.User;
import com.eventbooking.EventBookingApplication.entity.enums.OrderStatus;
import com.eventbooking.EventBookingApplication.entity.enums.TicketStatus;
import com.eventbooking.EventBookingApplication.exception.BadRequestException;
import com.eventbooking.EventBookingApplication.respository.OrderRepository;
import com.eventbooking.EventBookingApplication.respository.TicketRepository;
import com.eventbooking.EventBookingApplication.respository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

@Service @RequiredArgsConstructor
public class OrderService {
    private final UserRepository userRepo;
    private final EventService eventService;
    private final OrderRepository orderRepo;
    private final TicketRepository ticketRepo;

    @Transactional
    public Map<String,Object> purchase(PurchaseRequest req) {
        Event event = eventService.get(req.getEventId());

        if (event.getTicketsSold() + req.getQuantity() > event.getCapacity()) {
            throw new BadRequestException("Not enough capacity");
        }

        User user = userRepo.findByEmail(req.getEmail())
                .orElseGet(() -> userRepo.save(
                        User.builder().name(req.getName()).email(req.getEmail()).phone(req.getPhone()).build()
                ));

        BigDecimal total = event.getPrice().multiply(BigDecimal.valueOf(req.getQuantity()));

        Order order = Order.builder()
                .user(user).event(event)
                .quantity(req.getQuantity())
                .totalAmount(total)
                .status(OrderStatus.PAID) // simulate success payment
                .createdAt(LocalDateTime.now())
                .build();
        orderRepo.save(order);

        List<Ticket> tickets = new ArrayList<>();
        for (int i=0;i<req.getQuantity();i++) {
            tickets.add(Ticket.builder()
                    .code(UUID.randomUUID().toString())
                    .status(TicketStatus.ACTIVE)
                    .event(event)
                    .owner(user)
                    .orderRef(order)
                    .build());
        }
        ticketRepo.saveAll(tickets);
        eventService.incrementSold(event.getId(), req.getQuantity());

        return Map.of(
                "orderId", order.getId(),
                "status", order.getStatus().name(),
                "tickets", tickets.stream().map(Ticket::getCode).toList()
        );
    }
}
