package com.example.productmanagement.controller.web;

import com.example.productmanagement.model.Category;
import com.example.productmanagement.model.Product;
import com.example.productmanagement.service.CategoryService;
import com.example.productmanagement.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * Product Web Controller
 * 
 * Handles web page requests for product management operations.
 * Provides CRUD operations through Thymeleaf templates.
 */
@Controller
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {
    
    private final ProductService productService;
    private final CategoryService categoryService;
    
    /**
     * Display product list page
     * @param model the model to add attributes
     * @return the products list template
     */
    @GetMapping
    public String listProducts(Model model) {
        List<Product> products = productService.findAllOrderByCreatedAtDesc();
        List<Category> categories = categoryService.findAll();
        model.addAttribute("products", products);
        model.addAttribute("categories", categories);
        return "products/list";
    }
    
    /**
     * Display product form for creating new product
     * @param model the model to add attributes
     * @return the product form template
     */
    @GetMapping("/new")
    public String showProductForm(Model model) {
        List<Category> categories = categoryService.findAll();
        model.addAttribute("product", new Product());
        model.addAttribute("categories", categories);
        return "products/form";
    }
    
    /**
     * Display product form for editing existing product
     * @param id the product ID
     * @param model the model to add attributes
     * @return the product form template
     */
    @GetMapping("/edit/{id}")
    public String editProduct(@PathVariable Long id, Model model) {
        Product product = productService.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
        List<Category> categories = categoryService.findAll();
        model.addAttribute("product", product);
        model.addAttribute("categories", categories);
        return "products/form";
    }
    
    /**
     * Save product (create or update)
     * @param product the product to save
     * @param redirectAttributes the redirect attributes
     * @return redirect to products list
     */
    @PostMapping("/save")
    public String saveProduct(@ModelAttribute Product product, RedirectAttributes redirectAttributes) {
        try {
            productService.save(product);
            redirectAttributes.addFlashAttribute("successMessage", "Product saved successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error saving product: " + e.getMessage());
        }
        return "redirect:/products";
    }
    
    /**
     * Delete product
     * @param id the product ID to delete
     * @param redirectAttributes the redirect attributes
     * @return redirect to products list
     */
    @PostMapping("/delete/{id}")
    public String deleteProduct(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            productService.deleteById(id);
            redirectAttributes.addFlashAttribute("successMessage", "Product deleted successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error deleting product: " + e.getMessage());
        }
        return "redirect:/products";
    }
    
    /**
     * View product details
     * @param id the product ID
     * @param model the model to add attributes
     * @return the product details template
     */
    @GetMapping("/view/{id}")
    public String viewProduct(@PathVariable Long id, Model model) {
        Product product = productService.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
        model.addAttribute("product", product);
        return "products/view";
    }
}
