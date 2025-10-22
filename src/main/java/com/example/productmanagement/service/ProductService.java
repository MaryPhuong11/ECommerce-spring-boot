package com.example.productmanagement.service;

import com.example.productmanagement.model.Product;
import com.example.productmanagement.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Product Service Class
 * 
 * Provides business logic for product management operations.
 * Handles CRUD operations and business rules for products.
 */
@Service
@RequiredArgsConstructor
public class ProductService {
    
    private final ProductRepository productRepository;
    private final CategoryService categoryService;
    
    /**
     * Get all products
     * @return list of all products
     */
    public List<Product> findAll() {
        return productRepository.findAll();
    }
    
    /**
     * Get all products ordered by creation date (newest first)
     * @return list of products ordered by creation date descending
     */
    public List<Product> findAllOrderByCreatedAtDesc() {
        return productRepository.findAllByOrderByCreatedAtDesc();
    }
    
    /**
     * Find product by ID
     * @param id the product ID
     * @return Optional containing the product if found
     */
    public Optional<Product> findById(Long id) {
        return productRepository.findById(id);
    }
    
    /**
     * Find products by category
     * @param categoryId the category ID
     * @return list of products in the specified category
     */
    public List<Product> findByCategoryId(Long categoryId) {
        return productRepository.findByCategoryId(categoryId);
    }
    
    /**
     * Search products by name
     * @param name the name pattern to search for
     * @return list of products matching the name pattern
     */
    public List<Product> searchByName(String name) {
        return productRepository.findByNameContainingIgnoreCase(name);
    }
    
    /**
     * Find products by price range
     * @param minPrice minimum price
     * @param maxPrice maximum price
     * @return list of products within the price range
     */
    public List<Product> findByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        return productRepository.findByPriceRange(minPrice, maxPrice);
    }
    
    /**
     * Save or update product
     * @param product the product to save
     * @return the saved product
     */
    public Product save(Product product) {
        return productRepository.save(product);
    }
    
    /**
     * Delete product by ID
     * @param id the product ID to delete
     */
    public void deleteById(Long id) {
        productRepository.deleteById(id);
    }
    
    /**
     * Create a new product
     * @param name the product name
     * @param price the product price
     * @param description the product description
     * @param categoryId the category ID
     * @return the created product
     */
    public Product createProduct(String name, BigDecimal price, String description, Long categoryId) {
        var category = categoryService.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + categoryId));
        
        var product = new Product(name, price, description, category);
        return productRepository.save(product);
    }
}
