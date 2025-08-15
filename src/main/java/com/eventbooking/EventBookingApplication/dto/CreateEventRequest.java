package com.eventbooking.EventBookingApplication.dto;
import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class CreateEventRequest {
    @NotBlank private String title;
    private String description;
    @NotBlank private String venue;
    @NotNull private LocalDateTime startTime;
    @NotNull private LocalDateTime endTime;
    @Min(1) private int capacity;
    @NotNull private BigDecimal price;
    private String bannerUrl;
}
