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
@Table(name = "DesignIdeas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
// A decor/design note for the event (e.g. flowers, lighting) - category, title and free-text notes.
public class DesignIdea {

    // design idea id
    @Id
    // mysqlautomatically generate the id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // connect to wedding event
    @ManyToOne
    @JoinColumn(name = "event_id")
    private WeddingEvent event;

    private String category;
    private String title;
    private String notes;
}
