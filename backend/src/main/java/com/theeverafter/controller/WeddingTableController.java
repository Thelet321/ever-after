package com.theeverafter.controller;

import com.theeverafter.model.WeddingTable;
import com.theeverafter.service.WeddingTableService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// REST endpoints for WeddingTable, under /api/tables.
@RestController
@RequestMapping("/api/tables")
public class WeddingTableController {

    private final WeddingTableService weddingTableService;

    public WeddingTableController(WeddingTableService weddingTableService) {
        this.weddingTableService = weddingTableService;
    }

    // POST /api/tables - creates a new table.
    @PostMapping
    public WeddingTable createWeddingTable(@RequestBody WeddingTable weddingTable) {
        return weddingTableService.createWeddingTable(weddingTable);
    }

    // GET /api/tables/{id} - returns one table.
    @GetMapping("/{id}")
    public WeddingTable getWeddingTableById(@PathVariable Long id) {
        return weddingTableService.getWeddingTableById(id);
    }

    // GET /api/tables - returns every table.
    @GetMapping
    public List<WeddingTable> getAllWeddingTables() {
        return weddingTableService.getAllWeddingTables();
    }

    // PUT /api/tables/{id} - updates a table.
    @PutMapping("/{id}")
    public WeddingTable updateWeddingTable(@PathVariable Long id, @RequestBody WeddingTable weddingTable) {
        return weddingTableService.updateWeddingTable(id, weddingTable);
    }

    // DELETE /api/tables/{id} - deletes a table.
    @DeleteMapping("/{id}")
    public void deleteWeddingTable(@PathVariable Long id) {
        weddingTableService.deleteWeddingTable(id);
    }
}
