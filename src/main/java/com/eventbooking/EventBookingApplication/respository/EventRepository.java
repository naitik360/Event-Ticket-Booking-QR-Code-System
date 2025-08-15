package com.eventbooking.EventBookingApplication.respository;
import com.eventbooking.EventBookingApplication.entity.Event;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;

public interface EventRepository extends JpaRepository<Event,Long> {

    @Query("select e from Event e where lower(e.title) like lower(concat('%',:q,'%'))")
    Page<Event> search(@Param("q") String q, Pageable pageable);

    Page<Event> findByStartTimeAfter(LocalDateTime after, Pageable pageable);
}
