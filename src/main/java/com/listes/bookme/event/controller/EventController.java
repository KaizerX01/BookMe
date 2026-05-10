package com.listes.bookme.event.controller;


import com.listes.bookme.event.dto.EventEditRequest;
import com.listes.bookme.event.dto.EventRequest;
import com.listes.bookme.event.entity.Event;
import com.listes.bookme.event.service.EventService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
@RequiredArgsConstructor
public class EventController {

    private final EventService eventService;

    @GetMapping
    public ResponseEntity<List<Event>> getAllEvents() {
        List<Event> events = eventService.findAll();
        return ResponseEntity.ok().body(events);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Event> getEventById(@PathVariable int id) {
        Event event = eventService.findById(((long) id));
        return ResponseEntity.ok().body(event);
    }

    @PostMapping
    public ResponseEntity<?> addEvent(@Valid @RequestBody EventRequest event){
        eventService.save(event);
        return ResponseEntity.ok().body("Event added successfully");
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateEvent(@PathVariable int id, @Valid @RequestBody EventEditRequest event){
        eventService.edit(event);
        return ResponseEntity.ok().body("Event updated successfully");
    }

    //deleting by id
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEvent(@PathVariable int id){
        eventService.delete(((long) id));
        return ResponseEntity.noContent().build();
    }


}
