package com.theeverafter.service;

import com.theeverafter.model.ShoppingItem;
import com.theeverafter.repository.ShoppingItemRepository;
import com.theeverafter.repository.WeddingEventRepository;
import org.springframework.stereotype.Service;
import com.theeverafter.model.WeddingEvent;

import java.math.BigDecimal;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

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
            total = total.add(getEffectiveCost(item));
        }
        return total;
    }

    public boolean isOverBudget(Long eventId) {
        Optional<WeddingEvent> result = weddingEventRepository.findById(eventId);
        if (result.isEmpty()) {
            throw new RuntimeException("Event not found with id: " + eventId);
        }
        WeddingEvent wed = result.get();

        BigDecimal totalBudg = wed.getBudgetTotal();
        BigDecimal totalSpent = getTotalSpent(eventId);
        if(totalSpent.compareTo(totalBudg ) > 0){
            return true;
        }
        return false;
    }

    public Map<String, BigDecimal> getCategoryBreakdown(Long eventId) {
        List<ShoppingItem> items = shoppingItemRepository.findByEventId(eventId);
        Map<String, BigDecimal> breakdown = new HashMap<>();
        for (ShoppingItem item : items) {
            String category = item.getCategory();
            BigDecimal cost = getEffectiveCost(item);
            BigDecimal currentTotal = breakdown.getOrDefault(category, BigDecimal.ZERO);
            breakdown.put(category, currentTotal.add(cost));
        }
        return breakdown;
    }

    private BigDecimal getEffectiveCost(ShoppingItem item) {
        BigDecimal cost = item.getActualCost() != null ? item.getActualCost() : item.getEstimatedCost();
        return cost != null ? cost : BigDecimal.ZERO;
    }
}
