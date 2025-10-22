package com.example.productmanagement.repository;

import com.example.productmanagement.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Product Repository Interface
 * 
 * Provides data access methods for Product entity.
 * Extends JpaRepository for basic CRUD operations and custom query methods.
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    
    /**
     * Find products by category
     * @param categoryId the category ID to filter by
     * @return list of products in the specified category
     */
    List<Product> findByCategoryId(Long categoryId);
    
    /**
     * Find products by name containing the given string (case-insensitive)
     * @param name the name pattern to search for
     * @return list of products matching the name pattern
     */
    List<Product> findByNameContainingIgnoreCase(String name);
    
    /**
     * Find products by price range
     * @param minPrice minimum price
     * @param maxPrice maximum price
     * @return list of products within the price range
     */
    @Query("SELECT p FROM Product p WHERE p.price BETWEEN :minPrice AND :maxPrice")
    List<Product> findByPriceRange(@Param("minPrice") java.math.BigDecimal minPrice, 
                                   @Param("maxPrice") java.math.BigDecimal maxPrice);
    
    /**
     * Find all products ordered by creation date (newest first)
     * @return list of products ordered by creation date descending
     */
    List<Product> findAllByOrderByCreatedAtDesc();
}
