package com.theeverafter.controller;

import com.theeverafter.model.ShoppingItem;
import com.theeverafter.service.ShoppingItemService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// REST endpoints for ShoppingItem, under /api/shopping-items.
@RestController
@RequestMapping("/api/shopping-items")
public class ShoppingItemController {

    private final ShoppingItemService shoppingItemService;

    public ShoppingItemController(ShoppingItemService shoppingItemService) {
        this.shoppingItemService = shoppingItemService;
    }

    // POST /api/shopping-items - creates a new shopping item.
    @PostMapping
    public ShoppingItem createShoppingItem(@RequestBody ShoppingItem shoppingItem) {
        return shoppingItemService.createShoppingItem(shoppingItem);
    }

    // GET /api/shopping-items/{id} - returns one shopping item.
    @GetMapping("/{id}")
    public ShoppingItem getShoppingItemById(@PathVariable Long id) {
        return shoppingItemService.getShoppingItemById(id);
    }

    // GET /api/shopping-items - returns every shopping item.
    @GetMapping
    public List<ShoppingItem> getAllShoppingItems() {
        return shoppingItemService.getAllShoppingItems();
    }

    // PUT /api/shopping-items/{id} - updates a shopping item.
    @PutMapping("/{id}")
    public ShoppingItem updateShoppingItem(@PathVariable Long id, @RequestBody ShoppingItem shoppingItem) {
        return shoppingItemService.updateShoppingItem(id, shoppingItem);
    }

    // DELETE /api/shopping-items/{id} - deletes a shopping item.
    @DeleteMapping("/{id}")
    public void deleteShoppingItem(@PathVariable Long id) {
        shoppingItemService.deleteShoppingItem(id);
    }
}
