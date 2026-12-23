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
import java.math.BigDecimal;

@Entity
@Table(name = "ShoppingItems")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

// One line in the wedding shopping/budget list - a category, an estimated cost and (once bought) an
// actual cost. BudgetService reads these to total spending and check against the event's budget.
public class ShoppingItem {
    // shopping item id
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "event_id")
    private WeddingEvent event;

    private String category;
    private String name;
    private BigDecimal estimatedCost;
    private BigDecimal actualCost;
    private boolean purchased;
}
