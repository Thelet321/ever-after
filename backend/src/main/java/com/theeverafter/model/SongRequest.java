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

@Entity
@Table(name = "SongRequests")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
// A song a guest asked to be played - title, artist and an approve/reject status.
public class SongRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "event_id")
    private WeddingEvent event;

    @ManyToOne
    @JoinColumn(name = "guest_id")
    private Guest guest;

    private String title;
    private String artist;
    private String status;
}
