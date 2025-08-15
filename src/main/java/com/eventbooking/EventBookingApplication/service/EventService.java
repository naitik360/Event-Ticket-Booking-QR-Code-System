package com.eventbooking.EventBookingApplication.service;
import com.eventbooking.EventBookingApplication.dto.CreateEventRequest;
import com.eventbooking.EventBookingApplication.dto.EventResponse;
import com.eventbooking.EventBookingApplication.exception.NotFoundException;
import com.eventbooking.EventBookingApplication.respository.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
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
@Service @RequiredArgsConstructor
public class EventService {
    private final EventRepository repo;

    public Event create(CreateEventRequest req) {
        Event e = Event.builder()
                .title(req.getTitle())
                .description(req.getDescription())
                .venue(req.getVenue())
                .startTime(req.getStartTime())
                .endTime(req.getEndTime())
                .capacity(req.getCapacity())
                .ticketsSold(0)
                .price(req.getPrice())
                .bannerUrl(req.getBannerUrl())
                .build();
        return repo.save(e);
    }

    public Page<EventResponse> list(String q, Pageable pageable) {
        Page<Event> page = (q == null || q.isBlank())
                ? repo.findAll(pageable)
                : repo.search(q, pageable);
        return page.map(e -> EventResponse.builder()
                .id(e.getId())
                .title(e.getTitle())
                .venue(e.getVenue())
                .startTime(e.getStartTime())
                .endTime(e.getEndTime())
                .capacity(e.getCapacity())
                .ticketsSold(e.getTicketsSold())
                .price(e.getPrice())
                .build());
    }

    public Event get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Event not found"));
    }

    public void incrementSold(Long eventId, int by) {
        Event e = get(eventId);
        e.setTicketsSold(e.getTicketsSold() + by);
        repo.save(e);
    }
}
