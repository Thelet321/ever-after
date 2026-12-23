package com.theeverafter.service;

import com.theeverafter.model.ShoppingItem;
import com.theeverafter.repository.ShoppingItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// Plain CRUD for ShoppingItem - no extra rules here (the actual budget math lives in BudgetService).
@Service
public class ShoppingItemService {

    private final ShoppingItemRepository shoppingItemRepository;

    public ShoppingItemService(ShoppingItemRepository shoppingItemRepository) {
        this.shoppingItemRepository = shoppingItemRepository;
    }

    // Saves a new shopping item to the database.
    public ShoppingItem createShoppingItem(ShoppingItem shoppingItem) {
        return shoppingItemRepository.save(shoppingItem);
    }

    // Finds one shopping item by id, or throws if it doesn't exist.
    public ShoppingItem getShoppingItemById(Long id) {
        Optional<ShoppingItem> result = shoppingItemRepository.findById(id);
        if (result.isEmpty()) {
            throw new RuntimeException("ShoppingItem not found with id: " + id);
        }
        return result.get();
    }

    // Returns every shopping item in the database.
    public List<ShoppingItem> getAllShoppingItems() {
        return shoppingItemRepository.findAll();
    }

    // Updates every field of an existing shopping item.
    public ShoppingItem updateShoppingItem(Long id, ShoppingItem updatedShoppingItem) {
        ShoppingItem existingShoppingItem = getShoppingItemById(id);
        existingShoppingItem.setEvent(updatedShoppingItem.getEvent());
        existingShoppingItem.setCategory(updatedShoppingItem.getCategory());
        existingShoppingItem.setName(updatedShoppingItem.getName());
        existingShoppingItem.setEstimatedCost(updatedShoppingItem.getEstimatedCost());
        existingShoppingItem.setActualCost(updatedShoppingItem.getActualCost());
        existingShoppingItem.setPurchased(updatedShoppingItem.isPurchased());
        return shoppingItemRepository.save(existingShoppingItem);
    }

    // Deletes a shopping item by id.
    public void deleteShoppingItem(Long id) {
        shoppingItemRepository.deleteById(id);
    }
}
