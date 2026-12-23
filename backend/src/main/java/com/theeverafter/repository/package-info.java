/**
 * The Repository layer - one interface per entity, each extending Spring Data's JpaRepository.
 *
 * Without this, saving/reading an entity from the database would mean writing raw JDBC by hand: open
 * a Connection, write the SQL string manually, execute it, map every returned row back into the fields
 * of a Java object column-by-column, handle SQLException, and close the Connection - repeated for every
 * table, for every operation (save/find/delete).
 *
 * JpaRepository eliminates all of that: at runtime, Spring generates a real implementation of each
 * interface here (never written by hand, but it exists), giving save(), findById(), findAll() and
 * deleteById() for free - no SQL needed. When a specific query is needed, a single line such as
 *     List<Guest> findByEventId(Long eventId);
 * is enough - Spring parses the method name itself and builds the SQL automatically.
 *
 * Each file in this package only carries a short comment of its own, noting what (if anything) is
 * specific to that one entity - the general explanation above applies to all of them and isn't repeated.
 */
package com.theeverafter.repository;
