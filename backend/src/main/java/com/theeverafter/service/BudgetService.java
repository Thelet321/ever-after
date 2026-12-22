package com.theeverafter.service;

import com.theeverafter.model.ShoppingItem;
import com.theeverafter.repository.ShoppingItemRepository;
import com.theeverafter.repository.WeddingEventRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class BudgetService {

    private final WeddingEventRepository weddingEventRepository;
    private final ShoppingItemRepository shoppingItemRepository;

    public BudgetService(WeddingEventRepository weddingEventRepository, ShoppingItemRepository shoppingItemRepository) {
        this.weddingEventRepository = weddingEventRepository;
        this.shoppingItemRepository = shoppingItemRepository;
    }

    public BigDecimal getTotalSpent(Long eventId) {
        List<ShoppingItem> items = shoppingItemRepository.findByEventId(eventId);
        BigDecimal total = BigDecimal.ZERO;
        for (ShoppingItem item : items) {
            BigDecimal cost = item.getActualCost() != null ? item.getActualCost() : item.getEstimatedCost();
            if (cost != null) {
                total = total.add(cost);
            }
        }
        return total;
    }

    public boolean isOverBudget(Long eventId) {
        // TODO:
        //   - load the WeddingEvent itself via weddingEventRepository.findById(eventId) (it already
        //     exists - look at how getSeatingAssignmentById/getGuestById throw if missing)
        //   - get its getBudgetTotal()
        //   - get the total spent so far via getTotalSpent(eventId) (the method right above - you can
        //     call another method of the same class directly, no repository needed for that part)
        //   - BigDecimal has no "<", ">", "==" - compare with .compareTo(...) instead:
        //     totalSpent.compareTo(budgetTotal) returns a negative number if totalSpent is smaller,
        //     0 if equal, positive if bigger
        //   - return true if totalSpent is greater than budgetTotal
        return false;
    }
}
