package com.eventbooking.EventBookingApplication.respository;
import com.eventbooking.EventBookingApplication.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order,Long> {}
