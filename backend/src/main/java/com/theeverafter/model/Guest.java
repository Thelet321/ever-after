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
@Table(name = "Guests")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Guest {
    // guest id
    @Id
    // mysql will automatically generate the id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    // connect to wedding event
    @ManyToOne
    @JoinColumn(name = "event_id")
    private WeddingEvent event;

    private String firstName;
    private String lastName;
    private String phone;
    private String side;
    private String rsvpStatus;
    private Integer plusOnes;

}
