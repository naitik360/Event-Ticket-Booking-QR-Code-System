package com.eventbooking.EventBookingApplication.controller;
import com.eventbooking.EventBookingApplication.dto.CreateEventRequest;
import com.eventbooking.EventBookingApplication.dto.EventResponse;
import com.eventbooking.EventBookingApplication.entity.Event;
import com.eventbooking.EventBookingApplication.service.EventService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/events")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:3000","http://localhost:5173","http://localhost:3001"})
public class EventController {
    private final EventService service;

    @PostMapping
    public Event create(@Valid @RequestBody CreateEventRequest req) {
        return service.create(req);
    }

    @GetMapping
    public Page<EventResponse> list(
            @RequestParam(required=false) String q,
            @RequestParam(defaultValue="0") int page,
            @RequestParam(defaultValue="10") int size,
            @RequestParam(defaultValue="startTime,asc") String sort
    ) {
        String[] s = sort.split(",");
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.fromString(s[1]), s[0]));
        return service.list(q, pageable);
    }

    @GetMapping("/{id}")
    public Event get(@PathVariable Long id) {
        return service.get(id);
    }
}
