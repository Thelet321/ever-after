package com.theeverafter.repository;

import com.theeverafter.model.SeatingAssignment;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Without this interface, saving/reading an entity from the database would require writing raw JDBC
 * by hand: open a Connection, write the SQL string manually, execute it, map every returned row back
 * into the fields of a Java object column-by-column, handle SQLException, and close the Connection -
 * repeated for every one of the 9 tables, for every operation (save/find/delete).
 *
 * JpaRepository eliminates all of that: at runtime, Spring generates a real implementation of this
 * interface (never written by hand, but it exists), giving you save(), findById(), findAll() and
 * deleteById() for free - no SQL needed. Later, when a specific query is needed, a single line such as
 *     List<Guest> findByEventId(Long eventId);
 * is enough - Spring parses the method name itself and builds the SQL automatically.
 */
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
