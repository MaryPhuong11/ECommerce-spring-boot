package com.example.productmanagement.service;

import com.example.productmanagement.model.User;
import com.example.productmanagement.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * User Service Class
 * 
 * Provides business logic for user management operations.
 * Implements UserDetailsService for Spring Security integration.
 */
@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {
    
    private final UserRepository userRepository;
    
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));
    }
    
    /**
     * Find user by email
     * @param email the email to search for
     * @return Optional containing the user if found
     */
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }
    
    /**
     * Find user by OAuth2 provider and ID
     * @param provider the OAuth2 provider
     * @param oauth2Id the OAuth2 user ID
     * @return Optional containing the user if found
     */
    public Optional<User> findByOauth2ProviderAndOauth2Id(String provider, String oauth2Id) {
        return userRepository.findByOauth2ProviderAndOauth2Id(provider, oauth2Id);
    }
    
    /**
     * Save or update user
     * @param user the user to save
     * @return the saved user
     */
    public User save(User user) {
        return userRepository.save(user);
    }
    
    /**
     * Get all users
     * @return list of all users
     */
    public List<User> findAll() {
        return userRepository.findAll();
    }
    
    /**
     * Find user by ID
     * @param id the user ID
     * @return Optional containing the user if found
     */
    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }
    
    /**
     * Delete user by ID
     * @param id the user ID to delete
     */
    public void deleteById(Long id) {
        userRepository.deleteById(id);
    }
    
    /**
     * Check if user exists by email
     * @param email the email to check
     * @return true if user exists, false otherwise
     */
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }
}
