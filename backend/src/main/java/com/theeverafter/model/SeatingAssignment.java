package com.theeverafter.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Version;

@Entity
@Table(name = "SeatingAssignments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

// Assigns one guest (or one of their plus ones) to one seat at one table.
public class SeatingAssignment {
    // seating assignment id
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // connect to guest
    // one guest can have more than one seating assignments if it have plus ones
    @ManyToOne
    // mysql will automatically generate the id 
    @JoinColumn(name = "guest_id")
    private Guest guest;

    // connect to wedding table
    // one table has many seating assignments which each have one guest (meaning one table have many guests)  
    @ManyToOne
    @JoinColumn(name = "table_id")
    private WeddingTable table;

    private Integer seatNumber;

    // Optimistic locking: Hibernate stamps every UPDATE with "WHERE id=? AND version=?" and bumps
    // this number by 1 each time. If two people load the same row, then both try to save their own
    // change, the second save's WHERE clause no longer matches (the version already moved on) - zero
    // rows get updated, and Hibernate throws OptimisticLockException instead of silently overwriting
    // the first person's change. This matters here because two people (e.g. the couple, on two
    // different laptops) could try to assign a seat around the same table at the same moment.
    @Version
    private Integer version;
}
