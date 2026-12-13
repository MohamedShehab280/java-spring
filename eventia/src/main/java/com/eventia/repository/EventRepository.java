package com.eventia.repository;

import com.eventia.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long> {

    boolean existsByTitleIgnoreCase(String title);
}
