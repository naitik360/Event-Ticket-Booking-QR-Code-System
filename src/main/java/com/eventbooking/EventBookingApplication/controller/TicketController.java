package com.eventbooking.EventBookingApplication.controller;
import com.eventbooking.EventBookingApplication.service.QrCodeService;
import com.eventbooking.EventBookingApplication.service.TicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:3000","http://localhost:5173","http://localhost:3001"})
public class TicketController {
    private final TicketService ticketService;
    private final QrCodeService qrCodeService;

    @GetMapping("/{code}/qr")
    public ResponseEntity<byte[]> qr(@PathVariable String code) {
        byte[] png = qrCodeService.generatePng(code, 256);
        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_PNG)
                .body(png);
    }

    @PostMapping("/{code}/check-in")
    public String checkIn(@PathVariable String code) {
        return ticketService.checkIn(code);
    }
}
