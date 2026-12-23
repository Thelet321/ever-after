package com.theeverafter.service;

import com.theeverafter.model.WeddingTable;
import com.theeverafter.repository.WeddingTableRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WeddingTableService {

    private final WeddingTableRepository weddingTableRepository;

    public WeddingTableService(WeddingTableRepository weddingTableRepository) {
        this.weddingTableRepository = weddingTableRepository;
    }

    public WeddingTable createWeddingTable(WeddingTable weddingTable) {
        return weddingTableRepository.save(weddingTable);
    }

    public WeddingTable getWeddingTableById(Long id) {
        Optional<WeddingTable> result = weddingTableRepository.findById(id);
        if (result.isEmpty()) {
            throw new RuntimeException("WeddingTable not found with id: " + id);
        }
        return result.get();
    }

    public List<WeddingTable> getAllWeddingTables() {
        return weddingTableRepository.findAll();
    }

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

    public void deleteWeddingTable(Long id) {
        weddingTableRepository.deleteById(id);
    }
}
