package com.eventbooking.EventBookingApplication.dto;
import lombok.*;
import java.time.Instant;

@Data @AllArgsConstructor
public class ApiError {
    private Instant timestamp = Instant.now();
    private String message;
    private String path;
}

