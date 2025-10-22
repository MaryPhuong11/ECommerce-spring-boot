-- Database initialization script for Product Management System
-- Run this script after creating the database

-- Create database (uncomment if needed)
-- CREATE DATABASE product_management;
-- USE product_management;

-- Insert sample categories
INSERT INTO categories (name, description) VALUES
('Electronics', 'Electronic devices and gadgets'),
('Clothing', 'Fashion and apparel items'),
('Books', 'Books and educational materials'),
('Home & Garden', 'Home improvement and garden supplies'),
('Sports', 'Sports equipment and accessories'),
('Toys', 'Toys and games for children');

-- Insert sample products
INSERT INTO products (name, price, description, category_id, created_at) VALUES
('iPhone 15 Pro', 999.99, 'Latest Apple smartphone with advanced camera system', 1, NOW()),
('Samsung Galaxy S24', 899.99, 'Premium Android smartphone with AI features', 1, NOW()),
('MacBook Pro 16"', 2499.99, 'Professional laptop for developers and creators', 1, NOW()),
('Nike Air Max 270', 150.00, 'Comfortable running shoes with Air Max technology', 2, NOW()),
('Adidas Ultraboost 22', 180.00, 'High-performance running shoes', 2, NOW()),
('The Great Gatsby', 12.99, 'Classic American novel by F. Scott Fitzgerald', 3, NOW()),
('Clean Code', 45.99, 'A Handbook of Agile Software Craftsmanship', 3, NOW()),
('Garden Hose 50ft', 29.99, 'Heavy-duty garden hose for watering plants', 4, NOW()),
('LED Plant Grow Light', 89.99, 'Full spectrum LED light for indoor plants', 4, NOW()),
('Basketball', 24.99, 'Official size basketball for indoor and outdoor play', 5, NOW()),
('Yoga Mat', 35.00, 'Non-slip yoga mat for exercise and meditation', 5, NOW()),
('LEGO Creator Set', 79.99, 'Creative building blocks for kids and adults', 6, NOW()),
('Puzzle 1000 Pieces', 19.99, 'Challenging jigsaw puzzle for entertainment', 6, NOW());

-- Note: Users will be created automatically when they sign in with Google OAuth2
-- The application will handle user creation through the OAuth2SuccessHandler

-- Verify data
SELECT 'Categories:' as info;
SELECT * FROM categories;

SELECT 'Products:' as info;
SELECT p.id, p.name, p.price, c.name as category, p.description 
FROM products p 
JOIN categories c ON p.category_id = c.id 
ORDER BY p.created_at DESC;

SELECT 'Database initialization completed successfully!' as status;
