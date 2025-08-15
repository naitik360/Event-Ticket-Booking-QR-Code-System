package com.eventbooking.EventBookingApplication.dto;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class PurchaseRequest {
    @NotBlank private String name;
    @NotBlank @Email private String email;
    private String phone;

    @NotNull private Long eventId;
    @Min(1) private int quantity;
}
