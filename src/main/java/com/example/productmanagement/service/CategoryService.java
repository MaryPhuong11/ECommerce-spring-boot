package com.example.productmanagement.service;

import com.example.productmanagement.model.Category;
import com.example.productmanagement.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Category Service Class
 * 
 * Provides business logic for category management operations.
 * Handles CRUD operations and business rules for categories.
 */
@Service
@RequiredArgsConstructor
public class CategoryService {
    
    private final CategoryRepository categoryRepository;
    
    /**
     * Get all categories
     * @return list of all categories
     */
    public List<Category> findAll() {
        return categoryRepository.findAll();
    }
    
    /**
     * Find category by ID
     * @param id the category ID
     * @return Optional containing the category if found
     */
    public Optional<Category> findById(Long id) {
        return categoryRepository.findById(id);
    }
    
    /**
     * Find category by name
     * @param name the category name
     * @return Optional containing the category if found
     */
    public Optional<Category> findByName(String name) {
        return categoryRepository.findByName(name);
    }
    
    /**
     * Save or update category
     * @param category the category to save
     * @return the saved category
     */
    public Category save(Category category) {
        return categoryRepository.save(category);
    }
    
    /**
     * Delete category by ID
     * @param id the category ID to delete
     */
    public void deleteById(Long id) {
        categoryRepository.deleteById(id);
    }
    
    /**
     * Check if category exists by name
     * @param name the category name to check
     * @return true if category exists, false otherwise
     */
    public boolean existsByName(String name) {
        return categoryRepository.existsByName(name);
    }
    
    /**
     * Create a new category if it doesn't exist
     * @param name the category name
     * @param description the category description
     * @return the created or existing category
     */
    public Category createIfNotExists(String name, String description) {
        return categoryRepository.findByName(name)
                .orElseGet(() -> categoryRepository.save(new Category(name, description)));
    }
}
