package com.listes.bookme.event.service;


import com.listes.bookme.event.dto.EventEditRequest;
import com.listes.bookme.event.dto.EventRequest;
import com.listes.bookme.event.entity.Event;
import com.listes.bookme.event.repository.EventRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class EventService {
    private final EventRepository eventRepository;

    public List<Event> findAll() {
        return eventRepository.findAll();
    }

    public Event findById(Long aLong) {
        return eventRepository.findById(aLong).orElseThrow(() -> new RuntimeException("Event not found with id: " + aLong));
    }

    public void save(EventRequest quest) {
        Event event = new Event();
        event.setName(quest.getName());
        event.setAvailableSeats(quest.getAvailableSeats());
        event.setTotalSeats(quest.getTotalSeats());
        eventRepository.save(event);
    }

    public void edit(EventEditRequest quest) {
        Event event = new Event();
        event.setName(quest.getName());
        event.setAvailableSeats(quest.getAvailableSeats());
        event.setTotalSeats(quest.getTotalSeats());
        eventRepository.save(event);
    }


    public void delete(Long aLong) {
        Event event = eventRepository.findById(aLong).orElseThrow(() -> new RuntimeException("Event not found with id: " + aLong));
        eventRepository.delete(event);
    }
}
