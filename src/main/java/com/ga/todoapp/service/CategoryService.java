package com.ga.todoapp.service;

import com.ga.todoapp.model.Category;
import com.ga.todoapp.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CategoryService {

    private CategoryRepository categoryRepository;

    @Autowired
    public void setCategoryRepository(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public Category createCategory(Category categoryObject) {
        Category category = categoryRepository.findByName(categoryObject.getName());

        if (category != null) {
            throw new IllegalStateException("Category with name " + categoryObject.getName() + " already exists");
        } else  {
            category = categoryRepository.save(categoryObject);
            return category;
        }
    }
    
    public Category getCategory(Long id) {

        return categoryRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Category with id " + id + " not found")
        );

    }

    public List<Category> getCategories() {
        return categoryRepository.findAll();
    }

    public Category updateCategory(Long id,Category categoryObject) {
        Category category = categoryRepository.findById(id).
                orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Category with id " + id + " not found")
                );

        category.setDescription(categoryObject.getDescription());
        category.setName(categoryObject.getName());
        return categoryRepository.save(category);
    }

    public String deleteCategory(Long id) {
        Category category = categoryRepository.findById(id).
                orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Category with id " + id + " not found")
                );
        categoryRepository.delete(category);
        return "Category with id " + id + " has been deleted";
    }


}
