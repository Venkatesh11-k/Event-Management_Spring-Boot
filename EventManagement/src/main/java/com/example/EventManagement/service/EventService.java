package com.example.EventManagement.service;
import com.example.EventManagement.model.Event;
import com.example.EventManagement.repository.EventRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import java.util.Optional;
@Service
public class EventService {
    @Autowired
    private EventRepository repository;

    public List<Event> getAllEvents() {
        return repository.findAll();
    }

    public Event saveEvent(Event event) {
        return repository.save(event);
    }

    public Event getEventById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Event not found"));
    }

    public void deleteEvent(Long id) {
        repository.deleteById(id);
    }
}
