package com.theeverafter.service;

import com.theeverafter.model.WeddingTable;
import com.theeverafter.repository.WeddingTableRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// Plain CRUD for WeddingTable - no extra rules here (capacity/seat checks live in SeatingAssignmentService).
@Service
public class WeddingTableService {

    private final WeddingTableRepository weddingTableRepository;

    public WeddingTableService(WeddingTableRepository weddingTableRepository) {
        this.weddingTableRepository = weddingTableRepository;
    }

    // Saves a new table to the database.
    public WeddingTable createWeddingTable(WeddingTable weddingTable) {
        return weddingTableRepository.save(weddingTable);
    }

    // Finds one table by id, or throws if it doesn't exist.
    public WeddingTable getWeddingTableById(Long id) {
        Optional<WeddingTable> result = weddingTableRepository.findById(id);
        if (result.isEmpty()) {
            throw new RuntimeException("WeddingTable not found with id: " + id);
        }
        return result.get();
    }

    // Returns every table in the database.
    public List<WeddingTable> getAllWeddingTables() {
        return weddingTableRepository.findAll();
    }

    // Updates only the fields that were actually provided, leaving the rest of the table untouched.
    public WeddingTable updateWeddingTable(Long id, WeddingTable updatedWeddingTable) {
        WeddingTable existingWeddingTable = getWeddingTableById(id);
        if (updatedWeddingTable.getEvent() != null) {
            existingWeddingTable.setEvent(updatedWeddingTable.getEvent());
        }
        if (updatedWeddingTable.getName() != null) {
            existingWeddingTable.setName(updatedWeddingTable.getName());
        }
        if (updatedWeddingTable.getCapacity() != null) {
            existingWeddingTable.setCapacity(updatedWeddingTable.getCapacity());
        }
        return weddingTableRepository.save(existingWeddingTable);
    }

    // Deletes a table by id.
    public void deleteWeddingTable(Long id) {
        weddingTableRepository.deleteById(id);
    }
}
