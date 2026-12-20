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

@Entity
@Table(name = "SeatingAssignments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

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
}
