package com.theeverafter.controller;

import com.theeverafter.model.SeatingAssignment;
import com.theeverafter.service.SeatingAssignmentService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// REST endpoints for SeatingAssignment, under /api/seating-assignments.
@RestController
@RequestMapping("/api/seating-assignments")
public class SeatingAssignmentController {

    private final SeatingAssignmentService seatingAssignmentService;

    public SeatingAssignmentController(SeatingAssignmentService seatingAssignmentService) {
        this.seatingAssignmentService = seatingAssignmentService;
    }

    // POST /api/seating-assignments - seats a guest at a table (runs the capacity/conflict checks).
    @PostMapping
    public SeatingAssignment createSeatingAssignment(@RequestBody SeatingAssignment seatingAssignment) {
        return seatingAssignmentService.createSeatingAssignment(seatingAssignment);
    }

    // GET /api/seating-assignments/{id} - returns one seating assignment.
    @GetMapping("/{id}")
    public SeatingAssignment getSeatingAssignmentById(@PathVariable Long id) {
        return seatingAssignmentService.getSeatingAssignmentById(id);
    }

    // GET /api/seating-assignments - returns every seating assignment.
    @GetMapping
    public List<SeatingAssignment> getAllSeatingAssignments() {
        return seatingAssignmentService.getAllSeatingAssignments();
    }

    // PUT /api/seating-assignments/{id} - updates a seating assignment.
    @PutMapping("/{id}")
    public SeatingAssignment updateSeatingAssignment(@PathVariable Long id, @RequestBody SeatingAssignment seatingAssignment) {
        return seatingAssignmentService.updateSeatingAssignment(id, seatingAssignment);
    }

    // DELETE /api/seating-assignments/{id} - deletes a seating assignment.
    @DeleteMapping("/{id}")
    public void deleteSeatingAssignment(@PathVariable Long id) {
        seatingAssignmentService.deleteSeatingAssignment(id);
    }
}
