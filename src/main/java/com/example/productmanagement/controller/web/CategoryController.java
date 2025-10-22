package com.example.productmanagement.controller.web;

import com.example.productmanagement.model.Category;
import com.example.productmanagement.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * Category Web Controller
 * 
 * Handles web page requests for category management operations.
 * Provides CRUD operations through Thymeleaf templates.
 */
@Controller
@RequestMapping("/categories")
@RequiredArgsConstructor
public class CategoryController {
    
    private final CategoryService categoryService;
    
    /**
     * Display category list page
     * @param model the model to add attributes
     * @return the categories list template
     */
    @GetMapping
    public String listCategories(Model model) {
        List<Category> categories = categoryService.findAll();
        model.addAttribute("categories", categories);
        return "categories/list";
    }
    
    /**
     * Display category form for creating new category
     * @param model the model to add attributes
     * @return the category form template
     */
    @GetMapping("/new")
    public String showCategoryForm(Model model) {
        model.addAttribute("category", new Category());
        return "categories/form";
    }
    
    /**
     * Display category form for editing existing category
     * @param id the category ID
     * @param model the model to add attributes
     * @return the category form template
     */
    @GetMapping("/edit/{id}")
    public String editCategory(@PathVariable Long id, Model model) {
        Category category = categoryService.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + id));
        model.addAttribute("category", category);
        return "categories/form";
    }
    
    /**
     * Save category (create or update)
     * @param category the category to save
     * @param redirectAttributes the redirect attributes
     * @return redirect to categories list
     */
    @PostMapping("/save")
    public String saveCategory(@ModelAttribute Category category, RedirectAttributes redirectAttributes) {
        try {
            categoryService.save(category);
            redirectAttributes.addFlashAttribute("successMessage", "Category saved successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error saving category: " + e.getMessage());
        }
        return "redirect:/categories";
    }
    
    /**
     * Delete category
     * @param id the category ID to delete
     * @param redirectAttributes the redirect attributes
     * @return redirect to categories list
     */
    @PostMapping("/delete/{id}")
    public String deleteCategory(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            categoryService.deleteById(id);
            redirectAttributes.addFlashAttribute("successMessage", "Category deleted successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error deleting category: " + e.getMessage());
        }
        return "redirect:/categories";
    }
}
