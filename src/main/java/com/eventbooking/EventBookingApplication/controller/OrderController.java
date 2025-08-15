package com.eventbooking.EventBookingApplication.controller;
import com.eventbooking.EventBookingApplication.dto.PurchaseRequest;
import com.eventbooking.EventBookingApplication.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:3000","http://localhost:5173","http://localhost:3001"})
public class OrderController {
    private final OrderService service;

    @PostMapping("/purchase")
    public Map<String,Object> purchase(@Valid @RequestBody PurchaseRequest req) {
        return service.purchase(req);
    }
}
