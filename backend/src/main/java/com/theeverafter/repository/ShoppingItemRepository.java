package com.theeverafter.repository;

import com.theeverafter.model.ShoppingItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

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
public interface ShoppingItemRepository extends JpaRepository<ShoppingItem, Long> {
    List<ShoppingItem> findByEventId(Long eventId);
}
