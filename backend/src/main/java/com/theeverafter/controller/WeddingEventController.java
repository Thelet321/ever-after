package com.theeverafter.controller;

import com.theeverafter.model.WeddingEvent;
import com.theeverafter.service.WeddingEventService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// REST endpoints for WeddingEvent, under /api/wedding-events.
@RestController
@RequestMapping("/api/wedding-events")
public class WeddingEventController {

    private final WeddingEventService weddingEventService;

    public WeddingEventController(WeddingEventService weddingEventService) {
        this.weddingEventService = weddingEventService;
    }

    // POST /api/wedding-events - creates a new wedding event.
    @PostMapping
    public WeddingEvent createWeddingEvent(@RequestBody WeddingEvent weddingEvent) {
        return weddingEventService.createWeddingEvent(weddingEvent);
    }

    // GET /api/wedding-events/{id} - returns one wedding event.
    @GetMapping("/{id}")
    public WeddingEvent getWeddingEventById(@PathVariable Long id) {
        return weddingEventService.getWeddingEventById(id);
    }

    // GET /api/wedding-events - returns every wedding event.
    @GetMapping
    public List<WeddingEvent> getAllWeddingEvents() {
        return weddingEventService.getAllWeddingEvents();
    }

    // PUT /api/wedding-events/{id} - updates a wedding event.
    @PutMapping("/{id}")
    public WeddingEvent updateWeddingEvent(@PathVariable Long id, @RequestBody WeddingEvent weddingEvent) {
        return weddingEventService.updateWeddingEvent(id, weddingEvent);
    }

    // DELETE /api/wedding-events/{id} - deletes a wedding event.
    @DeleteMapping("/{id}")
    public void deleteWeddingEvent(@PathVariable Long id) {
        weddingEventService.deleteWeddingEvent(id);
    }
}
