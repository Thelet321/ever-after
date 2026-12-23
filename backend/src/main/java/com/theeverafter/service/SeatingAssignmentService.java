package com.theeverafter.service;

import com.theeverafter.exception.BusinessException;
import com.theeverafter.model.SeatingAssignment;
import com.theeverafter.model.WeddingTable;
import com.theeverafter.repository.SeatingAssignmentRepository;
import com.theeverafter.repository.WeddingTableRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SeatingAssignmentService {

    private final SeatingAssignmentRepository seatingAssignmentRepository;
    private final WeddingTableRepository weddingTableRepository;

    public SeatingAssignmentService(SeatingAssignmentRepository seatingAssignmentRepository,
                                     WeddingTableRepository weddingTableRepository) {
        this.seatingAssignmentRepository = seatingAssignmentRepository;
        this.weddingTableRepository = weddingTableRepository;
    }

    public SeatingAssignment createSeatingAssignment(SeatingAssignment seatingAssignment) {
        Long tableId = seatingAssignment.getTable().getId();
        Integer seatNumber = seatingAssignment.getSeatNumber();
        Optional<WeddingTable> tableResult = weddingTableRepository.findById(tableId);
        if (tableResult.isEmpty()) {
            throw new RuntimeException("Table not found with id: " + tableId);
        }
        WeddingTable table = tableResult.get();
        Integer tableCapacity = table.getCapacity();
        Long seatsTaken = seatingAssignmentRepository.countByTableId(tableId);
        if (tableCapacity<=seatsTaken) {
            throw new BusinessException("table " + tableId + " is full");
        }
        if(seatingAssignmentRepository.existsByTableIdAndSeatNumber(tableId, seatNumber)){
            throw new BusinessException("sit " + seatNumber + " in table " + tableId + " is taken");
        }
        return seatingAssignmentRepository.save(seatingAssignment);
    }

    public SeatingAssignment getSeatingAssignmentById(Long id) {
        Optional<SeatingAssignment> result = seatingAssignmentRepository.findById(id);
        if (result.isEmpty()) {
            throw new RuntimeException("SeatingAssignment not found with id: " + id);
        }
        return result.get();
    }

    public List<SeatingAssignment> getAllSeatingAssignments() {
        return seatingAssignmentRepository.findAll();
    }

    public SeatingAssignment updateSeatingAssignment(Long id, SeatingAssignment updatedSeatingAssignment) {
        SeatingAssignment existingSeatingAssignment = getSeatingAssignmentById(id);
        if (updatedSeatingAssignment.getGuest() != null) {
            existingSeatingAssignment.setGuest(updatedSeatingAssignment.getGuest());
        }
        if (updatedSeatingAssignment.getTable() != null || updatedSeatingAssignment.getSeatNumber() != null) {
            if (updatedSeatingAssignment.getTable() == null || updatedSeatingAssignment.getSeatNumber() == null) {
                throw new BusinessException("Table and seat number must be provided together");
            }

            Long tableId = updatedSeatingAssignment.getTable().getId();
            Integer seatNumber = updatedSeatingAssignment.getSeatNumber();
            Optional<WeddingTable> tableResult = weddingTableRepository.findById(tableId);
            if (tableResult.isEmpty()) {
                throw new RuntimeException("Table not found with id: " + tableId);
            }
            WeddingTable table = tableResult.get();
            Integer tableCapacity = table.getCapacity();
            Long seatsTaken = seatingAssignmentRepository.countByTableIdAndIdNot(tableId, id);

            if (tableCapacity <= seatsTaken) {
                throw new BusinessException("Table " + tableId + " is full");
            }
            if (seatingAssignmentRepository.existsByTableIdAndSeatNumberAndIdNot(tableId, seatNumber, id)) {
                throw new BusinessException("Seat " + seatNumber + " in table " + tableId + " is taken");
            }

            existingSeatingAssignment.setTable(updatedSeatingAssignment.getTable());
            existingSeatingAssignment.setSeatNumber(seatNumber);
        }
        return seatingAssignmentRepository.save(existingSeatingAssignment);
    }

    public void deleteSeatingAssignment(Long id) {
        seatingAssignmentRepository.deleteById(id);
    }
}
