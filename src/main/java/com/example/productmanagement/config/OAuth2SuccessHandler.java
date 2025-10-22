package com.example.productmanagement.config;

import com.example.productmanagement.model.User;
import com.example.productmanagement.service.UserService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.time.LocalDateTime;

/**
 * OAuth2 Success Handler
 * 
 * Handles successful OAuth2 authentication and creates/updates user records.
 * Redirects to the product management page after successful authentication.
 */
@Component
@RequiredArgsConstructor
public class OAuth2SuccessHandler extends SimpleUrlAuthenticationSuccessHandler {
    
    private final UserService userService;
    
    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, 
                                      HttpServletResponse response, 
                                      Authentication authentication) throws IOException, ServletException {
        
        OAuth2User oauth2User = (OAuth2User) authentication.getPrincipal();
        
        // Extract user information from OAuth2 user
        String email = oauth2User.getAttribute("email");
        String name = oauth2User.getAttribute("name");
        String oauth2Id = oauth2User.getAttribute("sub");
        
        if (email != null && name != null && oauth2Id != null) {
            // Check if user already exists
            var existingUser = userService.findByOauth2ProviderAndOauth2Id("google", oauth2Id);
            
            if (existingUser.isPresent()) {
                // Update existing user
                User user = existingUser.get();
                user.setName(name);
                user.setEmail(email);
                userService.save(user);
            } else {
                // Create new user
                User newUser = new User();
                newUser.setName(name);
                newUser.setEmail(email);
                newUser.setOauth2Provider("google");
                newUser.setOauth2Id(oauth2Id);
                newUser.setRole(User.Role.USER);
                newUser.setCreatedAt(LocalDateTime.now());
                userService.save(newUser);
            }
        }
        
        // Redirect to products page
        setDefaultTargetUrl("/products");
        super.onAuthenticationSuccess(request, response, authentication);
    }
}
