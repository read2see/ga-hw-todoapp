package com.ga.todoapp.service;

import com.ga.todoapp.model.Category;
import com.ga.todoapp.model.Item;
import com.ga.todoapp.repository.CategoryRepository;
import com.ga.todoapp.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ItemService {

    private ItemRepository itemRepository;
    private CategoryRepository categoryRepository;

    @Autowired
    public void setItemRepository(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    @Autowired
    public void setCategoryRepository(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<Item> getItemsByCategory(Long categoryId) {
        validateCategory(categoryId);
        return itemRepository.findByCategoryId(categoryId);
    }

    public Item createItem(Long categoryId, Item itemObject) {
        Category category = validateCategory(categoryId);
        itemObject.setCategory(category);
        return itemRepository.save(itemObject);
    }

    public Item getItem(Long categoryId, Long itemId) {
        validateCategory(categoryId);

        Item item = itemRepository.findById(itemId)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND,
                                "Item with id " + itemId + " not found"));

        if (!item.getCategory().getId().equals(categoryId)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Item does not belong to this category");
        }

        return item;
    }

    public Item updateItem(Long categoryId, Long itemId, Item itemObject) {
        Item item = getItem(categoryId, itemId);

        item.setName(itemObject.getName());
        item.setDescription(itemObject.getDescription());
        item.setDueDate(itemObject.getDueDate());

        return itemRepository.save(item);
    }

    public String deleteItem(Long categoryId, Long itemId) {
        Item item = getItem(categoryId, itemId);
        itemRepository.delete(item);
        return "Item with id " + itemId + " has been deleted";
    }

    private Category validateCategory(Long categoryId) {
        return categoryRepository.findById(categoryId)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND,
                                "Category with id " + categoryId + " not found"));
    }
}
