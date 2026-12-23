package com.theeverafter.service;

import com.theeverafter.model.WeddingEvent;
import com.theeverafter.repository.WeddingEventRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WeddingEventService {

    private final WeddingEventRepository weddingEventRepository;

    public WeddingEventService(WeddingEventRepository weddingEventRepository) {
        this.weddingEventRepository = weddingEventRepository;
    }

    public WeddingEvent createWeddingEvent(WeddingEvent weddingEvent) {
        return weddingEventRepository.save(weddingEvent);
    }

    public WeddingEvent getWeddingEventById(Long id) {
        Optional<WeddingEvent> result = weddingEventRepository.findById(id);
        if (result.isEmpty()) {
            throw new RuntimeException("WeddingEvent not found with id: " + id);
        }
        return result.get();
    }

    public List<WeddingEvent> getAllWeddingEvents() {
        return weddingEventRepository.findAll();
    }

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

    public void deleteWeddingEvent(Long id) {
        weddingEventRepository.deleteById(id);
    }
}
