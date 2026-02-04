package com.example.EventManagement.repository;
import com.example.EventManagement.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface EventRepository extends JpaRepository<Event, Long> {
    // Basic CRUD methods are automatically provided
}