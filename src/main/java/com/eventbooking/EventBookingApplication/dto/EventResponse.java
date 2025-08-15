package com.eventbooking.EventBookingApplication.dto;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data @AllArgsConstructor @NoArgsConstructor @Builder
public class EventResponse {
    private Long id;
    private String title;
    private String venue;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private int capacity;
    private int ticketsSold;
    private BigDecimal price;
}
