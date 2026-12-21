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

@RestController
@RequestMapping("/api/seating-assignments")
public class SeatingAssignmentController {

    private final SeatingAssignmentService seatingAssignmentService;

    public SeatingAssignmentController(SeatingAssignmentService seatingAssignmentService) {
        this.seatingAssignmentService = seatingAssignmentService;
    }

    @PostMapping
    public SeatingAssignment createSeatingAssignment(@RequestBody SeatingAssignment seatingAssignment) {
        return seatingAssignmentService.createSeatingAssignment(seatingAssignment);
    }

    @GetMapping("/{id}")
    public SeatingAssignment getSeatingAssignmentById(@PathVariable Long id) {
        return seatingAssignmentService.getSeatingAssignmentById(id);
    }

    @GetMapping
    public List<SeatingAssignment> getAllSeatingAssignments() {
        return seatingAssignmentService.getAllSeatingAssignments();
    }

    @PutMapping("/{id}")
    public SeatingAssignment updateSeatingAssignment(@PathVariable Long id, @RequestBody SeatingAssignment seatingAssignment) {
        return seatingAssignmentService.updateSeatingAssignment(id, seatingAssignment);
    }

    @DeleteMapping("/{id}")
    public void deleteSeatingAssignment(@PathVariable Long id) {
        seatingAssignmentService.deleteSeatingAssignment(id);
    }
}
