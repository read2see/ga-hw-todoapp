package com.ga.todoapp.controller;

import com.ga.todoapp.model.Category;
import com.ga.todoapp.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path ="/api")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    public void setCategoryService(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping("/categories")
    public Category createCategory(@RequestBody Category category) {

        return categoryService.createCategory(category);
    }

    @GetMapping("/categories/{id}")
    public Category getCategory(@PathVariable Long id) {

        Category category = categoryService.getCategory(id);

        if (category == null) {
            throw new IllegalStateException("category not found");
        } else {
            return category;
        }
    }

    @GetMapping("/categories")
    public List<Category> getCategories() {

        return categoryService.getCategories();
    }

    @PutMapping("/categories/{id}")
    public Category updateCategory(@PathVariable Long id, @RequestBody Category category) {
        return categoryService.updateCategory(id, category);
    }

    @DeleteMapping("/categories/{id}")
    public String deleteCategory(@PathVariable Long id) {

        return categoryService.deleteCategory(id);
    }



}
