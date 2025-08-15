package com.eventbooking.EventBookingApplication.entity;

import com.eventbooking.EventBookingApplication.entity.enums.TicketStatus;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Ticket {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable=false)
    private String code; // Unique ticket code (UUID-like)

    @Enumerated(EnumType.STRING)
    private TicketStatus status;

    @ManyToOne(optional=false) private Event event;
    @ManyToOne(optional=false) private User owner;

    @ManyToOne(optional=false) private Order orderRef;
}
