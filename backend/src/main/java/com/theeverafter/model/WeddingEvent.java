package com.theeverafter.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;
import java.math.BigDecimal;

@Entity
@Table(name = "WeddingEvent")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
// The wedding itself - date, venue, invitation text and total budget. Everything else (guests,
// tables, vendors...) belongs to one WeddingEvent.
public class WeddingEvent {
    // event id
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // connect to user
    @ManyToOne
    // mysql will automatically generate the id 
    @JoinColumn(name = "owner_user_id")
    private User owner;

    private LocalDate date;

    private String venue;

    private String invitationText;

    private BigDecimal budgetTotal ;
}
