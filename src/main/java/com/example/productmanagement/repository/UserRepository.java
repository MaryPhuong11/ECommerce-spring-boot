package com.example.productmanagement.repository;

import com.example.productmanagement.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * User Repository Interface
 * 
 * Provides data access methods for User entity.
 * Extends JpaRepository for basic CRUD operations and custom query methods.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    /**
     * Find user by email address
     * @param email the email to search for
     * @return Optional containing the user if found
     */
    Optional<User> findByEmail(String email);
    
    /**
     * Find user by OAuth2 provider and OAuth2 ID
     * @param provider the OAuth2 provider (e.g., "google")
     * @param oauth2Id the OAuth2 user ID
     * @return Optional containing the user if found
     */
    Optional<User> findByOauth2ProviderAndOauth2Id(String provider, String oauth2Id);
    
    /**
     * Check if user exists by email
     * @param email the email to check
     * @return true if user exists, false otherwise
     */
    boolean existsByEmail(String email);
}
