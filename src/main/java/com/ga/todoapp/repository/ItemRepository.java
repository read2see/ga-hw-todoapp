package com.ga.todoapp.repository;

import com.ga.todoapp.model.Category;
import com.ga.todoapp.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ItemRepository extends JpaRepository<Item, Long> {

    Category findByName(String name);
    List<Item> findByCategoryId(Long categoryId);
}
