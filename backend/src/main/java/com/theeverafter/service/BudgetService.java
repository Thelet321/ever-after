package com.theeverafter.service;

import com.theeverafter.model.ShoppingItem;
import com.theeverafter.repository.ShoppingItemRepository;
import com.theeverafter.repository.WeddingEventRepository;
import org.springframework.stereotype.Service;
import com.theeverafter.model.WeddingEvent;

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
        WeddingEvent wed  = weddingEventRepository.findById(eventId) 
        .orElseThrow(() -> new RuntimeException("Event not found with id: " + eventId));

        BigDecimal totalBudg = wed.getBudgetTotal();
        BigDecimal totalSpent = getTotalSpent(eventId);
        if(totalSpent.compareTo(totalBudg ) > 0){
            return true;
        }
        return false;
    }
}
