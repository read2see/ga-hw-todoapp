package com.ga.todoapp.controller;

import com.ga.todoapp.model.Item;
import com.ga.todoapp.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api/categories")
public class ItemController {

    @Autowired
    private ItemService itemService;

    @PostMapping("/{categoryId}/items")
    public Item createItem(@PathVariable Long categoryId, @RequestBody Item item) {
        return itemService.createItem(categoryId, item);
    }

    @GetMapping("/{categoryId}/items")
    public List<Item> getItems(@PathVariable Long categoryId) {
        return itemService.getItemsByCategory(categoryId);
    }

    @GetMapping("/{categoryId}/items/{itemId}")
    public Item getItem(@PathVariable Long categoryId, @PathVariable Long itemId) {
        return itemService.getItem(categoryId, itemId);
    }

    @PutMapping("/{categoryId}/items/{itemId}")
    public Item updateItem(@PathVariable Long categoryId, @PathVariable Long itemId, @RequestBody Item item) {
        return itemService.updateItem(categoryId, itemId, item);
    }

    @DeleteMapping("/{categoryId}/items/{itemId}")
    public String deleteItem(@PathVariable Long categoryId, @PathVariable Long itemId) {
        return itemService.deleteItem(categoryId, itemId);
    }

}
