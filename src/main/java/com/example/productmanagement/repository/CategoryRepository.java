package com.example.productmanagement.repository;

import com.example.productmanagement.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Category Repository Interface
 * 
 * Provides data access methods for Category entity.
 * Extends JpaRepository for basic CRUD operations and custom query methods.
 */
@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    
    /**
     * Find category by name
     * @param name the category name to search for
     * @return Optional containing the category if found
     */
    Optional<Category> findByName(String name);
    
    /**
     * Check if category exists by name
     * @param name the category name to check
     * @return true if category exists, false otherwise
     */
    boolean existsByName(String name);
}
