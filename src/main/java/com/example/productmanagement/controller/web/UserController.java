package com.example.productmanagement.controller.web;

import com.example.productmanagement.model.User;
import com.example.productmanagement.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * User Web Controller
 * 
 * Handles web page requests for user management operations.
 * Provides CRUD operations through Thymeleaf templates.
 */
@Controller
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    
    private final UserService userService;
    
    /**
     * Display user list page
     * @param model the model to add attributes
     * @return the users list template
     */
    @GetMapping
    public String listUsers(Model model) {
        List<User> users = userService.findAll();
        model.addAttribute("users", users);
        return "users/list";
    }
    
    /**
     * Display user form for editing existing user
     * @param id the user ID
     * @param model the model to add attributes
     * @return the user form template
     */
    @GetMapping("/edit/{id}")
    public String editUser(@PathVariable Long id, Model model) {
        User user = userService.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        model.addAttribute("user", user);
        return "users/form";
    }
    
    /**
     * Save user (update only)
     * @param user the user to save
     * @param redirectAttributes the redirect attributes
     * @return redirect to users list
     */
    @PostMapping("/save")
    public String saveUser(@ModelAttribute User user, RedirectAttributes redirectAttributes) {
        try {
            userService.save(user);
            redirectAttributes.addFlashAttribute("successMessage", "User updated successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error updating user: " + e.getMessage());
        }
        return "redirect:/users";
    }
    
    /**
     * Delete user
     * @param id the user ID to delete
     * @param redirectAttributes the redirect attributes
     * @return redirect to users list
     */
    @PostMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            userService.deleteById(id);
            redirectAttributes.addFlashAttribute("successMessage", "User deleted successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error deleting user: " + e.getMessage());
        }
        return "redirect:/users";
    }
    
    /**
     * View user details
     * @param id the user ID
     * @param model the model to add attributes
     * @return the user details template
     */
    @GetMapping("/view/{id}")
    public String viewUser(@PathVariable Long id, Model model) {
        User user = userService.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        model.addAttribute("user", user);
        return "users/view";
    }
}
