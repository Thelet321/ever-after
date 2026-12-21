package com.theeverafter.service;

import com.theeverafter.model.SeatingAssignment;
import com.theeverafter.repository.SeatingAssignmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SeatingAssignmentService {

    private final SeatingAssignmentRepository seatingAssignmentRepository;

    public SeatingAssignmentService(SeatingAssignmentRepository seatingAssignmentRepository) {
        this.seatingAssignmentRepository = seatingAssignmentRepository;
    }

    public SeatingAssignment createSeatingAssignment(SeatingAssignment seatingAssignment) {
        return seatingAssignmentRepository.save(seatingAssignment);
    }

    public SeatingAssignment getSeatingAssignmentById(Long id) {
        return seatingAssignmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("SeatingAssignment not found with id: " + id));
    }

    public List<SeatingAssignment> getAllSeatingAssignments() {
        return seatingAssignmentRepository.findAll();
    }

    public SeatingAssignment updateSeatingAssignment(Long id, SeatingAssignment updatedSeatingAssignment) {
        SeatingAssignment existingSeatingAssignment = getSeatingAssignmentById(id);
        if (updatedSeatingAssignment.getGuest() != null) {
            existingSeatingAssignment.setGuest(updatedSeatingAssignment.getGuest());
        }
        if (updatedSeatingAssignment.getTable() != null) {
            existingSeatingAssignment.setTable(updatedSeatingAssignment.getTable());
        }
        if (updatedSeatingAssignment.getSeatNumber() != null) {
            existingSeatingAssignment.setSeatNumber(updatedSeatingAssignment.getSeatNumber());
        }
        return seatingAssignmentRepository.save(existingSeatingAssignment);
    }

    public void deleteSeatingAssignment(Long id) {
        seatingAssignmentRepository.deleteById(id);
    }
}
