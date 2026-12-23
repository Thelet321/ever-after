package com.theeverafter.service;

import com.theeverafter.model.Guest;
import com.theeverafter.repository.GuestRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// Plain CRUD for Guest - RSVP validation and the JMS notification trigger are planned but not built yet.
@Service
public class GuestService {

    private final GuestRepository guestRepository;

    public GuestService(GuestRepository guestRepository) {
        this.guestRepository = guestRepository;
    }

    // Saves a new guest to the database.
    public Guest createGuest(Guest guest) {
        return guestRepository.save(guest);
    }

    // Finds one guest by id, or throws if it doesn't exist.
    public Guest getGuestById(Long id) {
        Optional<Guest> result = guestRepository.findById(id);
        if (result.isEmpty()) {
            throw new RuntimeException("Guest not found with id: " + id);
        }
        return result.get();
    }

    // Returns every guest in the database.
    public List<Guest> getAllGuests() {
        return guestRepository.findAll();
    }

    // Updates only the fields that were actually provided, leaving the rest of the guest untouched.
    public Guest updateGuest(Long id, Guest updatedGuest) {
        Guest existingGuest = getGuestById(id);
        if (updatedGuest.getFirstName() != null) {
            existingGuest.setFirstName(updatedGuest.getFirstName());
        }
        if (updatedGuest.getLastName() != null) {
            existingGuest.setLastName(updatedGuest.getLastName());
        }
        if (updatedGuest.getPhone() != null) {
            existingGuest.setPhone(updatedGuest.getPhone());
        }
        if (updatedGuest.getSide() != null) {
            existingGuest.setSide(updatedGuest.getSide());
        }
        if (updatedGuest.getRsvpStatus() != null) {
            existingGuest.setRsvpStatus(updatedGuest.getRsvpStatus());
        }
        if (updatedGuest.getPlusOnes() != null) {
            existingGuest.setPlusOnes(updatedGuest.getPlusOnes());
        }
        return guestRepository.save(existingGuest);
    }

    // Deletes a guest by id.
    public void deleteGuest(Long id) {
        guestRepository.deleteById(id);
    }
}
