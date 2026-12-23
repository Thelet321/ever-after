package com.theeverafter.repository;

import com.theeverafter.model.SeatingAssignment;
import org.springframework.data.jpa.repository.JpaRepository;

// Repository for SeatingAssignment entities, plus the custom checks SeatingAssignmentService needs
// for capacity and seat-conflict validation.
public interface SeatingAssignmentRepository extends JpaRepository<SeatingAssignment, Long> {

    // "TableId" become table.id (SeatingAssignment.table is a WeddingTable which has an id)
    // Spring Data follows the relationship automatically, no SQL written by hand.
    Long countByTableId(Long tableId);

    boolean existsByTableIdAndSeatNumber(Long tableId, Integer seatNumber);

    // Same checks, but for an UPDATE: "AndIdNot" excludes the row being updated itself from the
    // search, so the row doesn't falsely collide with its own existing table/seat value and throw error. 
    Long countByTableIdAndIdNot(Long tableId, Long id);

    boolean existsByTableIdAndSeatNumberAndIdNot(Long tableId, Integer seatNumber, Long id);
}
