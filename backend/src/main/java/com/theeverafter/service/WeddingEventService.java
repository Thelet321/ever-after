package com.theeverafter.service;

import com.theeverafter.model.WeddingEvent;
import com.theeverafter.repository.WeddingEventRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// Plain CRUD for WeddingEvent - no extra rules here.
@Service
public class WeddingEventService {

    private final WeddingEventRepository weddingEventRepository;

    public WeddingEventService(WeddingEventRepository weddingEventRepository) {
        this.weddingEventRepository = weddingEventRepository;
    }

    // Saves a new wedding event to the database.
    public WeddingEvent createWeddingEvent(WeddingEvent weddingEvent) {
        return weddingEventRepository.save(weddingEvent);
    }

    // Finds one wedding event by id, or throws if it doesn't exist.
    public WeddingEvent getWeddingEventById(Long id) {
        Optional<WeddingEvent> result = weddingEventRepository.findById(id);
        if (result.isEmpty()) {
            throw new RuntimeException("WeddingEvent not found with id: " + id);
        }
        return result.get();
    }

    // Returns every wedding event in the database.
    public List<WeddingEvent> getAllWeddingEvents() {
        return weddingEventRepository.findAll();
    }

    // Updates only the fields that were actually provided, leaving the rest of the event untouched.
    public WeddingEvent updateWeddingEvent(Long id, WeddingEvent updatedWeddingEvent) {
        WeddingEvent existingWeddingEvent = getWeddingEventById(id);
        if (updatedWeddingEvent.getOwner() != null) {
            existingWeddingEvent.setOwner(updatedWeddingEvent.getOwner());
        }
        if (updatedWeddingEvent.getDate() != null) {
            existingWeddingEvent.setDate(updatedWeddingEvent.getDate());
        }
        if (updatedWeddingEvent.getVenue() != null) {
            existingWeddingEvent.setVenue(updatedWeddingEvent.getVenue());
        }
        if (updatedWeddingEvent.getInvitationText() != null) {
            existingWeddingEvent.setInvitationText(updatedWeddingEvent.getInvitationText());
        }
        if (updatedWeddingEvent.getBudgetTotal() != null) {
            existingWeddingEvent.setBudgetTotal(updatedWeddingEvent.getBudgetTotal());
        }
        return weddingEventRepository.save(existingWeddingEvent);
    }

    // Deletes a wedding event by id.
    public void deleteWeddingEvent(Long id) {
        weddingEventRepository.deleteById(id);
    }
}
