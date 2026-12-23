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
import java.math.BigDecimal;

@Entity
@Table(name = "Vendors")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
// A supplier booked for the wedding (photographer, caterer, etc.) - category, contact, status and price.
public class Vendor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "event_id")
    private WeddingEvent event;

    private String category;
    private String name;
    private String phone;
    private String status;
    private BigDecimal price;
}
