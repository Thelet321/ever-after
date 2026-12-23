package com.theeverafter.service;

import com.theeverafter.model.ShoppingItem;
import com.theeverafter.repository.ShoppingItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ShoppingItemService {

    private final ShoppingItemRepository shoppingItemRepository;

    public ShoppingItemService(ShoppingItemRepository shoppingItemRepository) {
        this.shoppingItemRepository = shoppingItemRepository;
    }

    public ShoppingItem createShoppingItem(ShoppingItem shoppingItem) {
        return shoppingItemRepository.save(shoppingItem);
    }

    public ShoppingItem getShoppingItemById(Long id) {
        Optional<ShoppingItem> result = shoppingItemRepository.findById(id);
        if (result.isEmpty()) {
            throw new RuntimeException("ShoppingItem not found with id: " + id);
        }
        return result.get();
    }

    public List<ShoppingItem> getAllShoppingItems() {
        return shoppingItemRepository.findAll();
    }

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

    public void deleteShoppingItem(Long id) {
        shoppingItemRepository.deleteById(id);
    }
}
