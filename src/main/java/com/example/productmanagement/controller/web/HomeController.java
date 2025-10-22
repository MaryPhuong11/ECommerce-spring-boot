package com.example.productmanagement.controller.web;

import com.example.productmanagement.model.Product;
import com.example.productmanagement.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * Home Web Controller
 * 
 * Handles web page requests for the home page and product listing.
 * Provides Thymeleaf templates with product data.
 */
@Controller
@RequiredArgsConstructor
public class HomeController {
    
    private final ProductService productService;
    
    /**
     * Display home page with product list
     * @param model the model to add attributes
     * @param authentication the current authentication
     * @return the home page template
     */
    @GetMapping("/")
    public String home(Model model, Authentication authentication) {
        List<Product> products = productService.findAllOrderByCreatedAtDesc();
        model.addAttribute("products", products);
        model.addAttribute("isAuthenticated", authentication != null && authentication.isAuthenticated());
        if (authentication != null && authentication.isAuthenticated()) {
            model.addAttribute("username", authentication.getName());
        }
        return "index";
    }
    
    /**
     * Display login page
     * @return the login page template
     */
    @GetMapping("/login")
    public String login() {
        return "login";
    }
    
    /**
     * Search products by name
     * @param query the search query
     * @param model the model to add attributes
     * @param authentication the current authentication
     * @return the home page template with search results
     */
    @GetMapping("/search")
    public String searchProducts(@RequestParam String query, Model model, Authentication authentication) {
        List<Product> products = productService.searchByName(query);
        model.addAttribute("products", products);
        model.addAttribute("searchQuery", query);
        model.addAttribute("isAuthenticated", authentication != null && authentication.isAuthenticated());
        if (authentication != null && authentication.isAuthenticated()) {
            model.addAttribute("username", authentication.getName());
        }
        return "index";
    }
}
