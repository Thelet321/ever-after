package com.theeverafter.repository;

import com.theeverafter.model.ShoppingItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// Repository for ShoppingItem entities.
public interface ShoppingItemRepository extends JpaRepository<ShoppingItem, Long> {

    // Finds every shopping item that belongs to one wedding event (used by BudgetService).
    List<ShoppingItem> findByEventId(Long eventId);
}
