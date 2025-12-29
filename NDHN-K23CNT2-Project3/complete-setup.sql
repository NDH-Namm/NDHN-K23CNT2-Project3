-- File: complete-setup.sql
-- Chạy MỘT LẦN DUY NHẤT để setup toàn bộ

USE toystore_db;

-- ============================================
-- PHẦN 1: XÓA & CHÈN DỮ LIỆU MẪU
-- ============================================
SET FOREIGN_KEY_CHECKS = 0;

-- Xóa dữ liệu cũ
TRUNCATE TABLE wishlists;
TRUNCATE TABLE cart_items;
TRUNCATE TABLE shopping_carts;
TRUNCATE TABLE order_details;
TRUNCATE TABLE orders;
TRUNCATE TABLE reviews;
TRUNCATE TABLE product_images;
TRUNCATE TABLE products;
TRUNCATE TABLE categories;
TRUNCATE TABLE news;
TRUNCATE TABLE news_categories;
TRUNCATE TABLE banners;
TRUNCATE TABLE payment_methods;
TRUNCATE TABLE customers;

SET FOREIGN_KEY_CHECKS = 1;

-- Chèn categories
INSERT INTO categories (name, description, status) VALUES
('Đồ chơi điện tử', 'Robot, ô tô điều khiển, máy bay drone', TRUE),
('Đồ chơi giáo dục', 'Đồ chơi phát triển trí tuệ, kỹ năng', TRUE),
('Đồ chơi vận động', 'Xe đạp, xe scooter, đồ chơi thể thao', TRUE),
('Đồ chơi lắp ráp', 'Lego, xếp hình, mô hình lắp ráp', TRUE),
('Búp bê và thú nhồi bông', 'Búp bê, gấu bông, thú nhồi bông', TRUE),
('Đồ chơi sáng tạo', 'Bộ màu vẽ, đất nặn, đồ chơi nghệ thuật', TRUE),
('Đồ chơi âm nhạc', 'Đàn, trống, nhạc cụ cho trẻ em', TRUE),
('Đồ chơi cho bé sơ sinh', 'Đồ chơi an toàn cho trẻ sơ sinh', TRUE);

-- Chèn products
INSERT INTO products (name, description, price, discount_price, quantity, sku, brand, age_range, active, category_id) VALUES
('Robot thông minh AI', 'Robot điều khiển bằng giọng nói, tích hợp AI', 2500000.00, 1990000.00, 50, 'ROB001', 'SmartTech', '6-12 tuổi', TRUE, 1),
('Bộ xếp hình Lego City', 'Bộ xếp hình Lego 1000 mảnh chủ đề thành phố', 1500000.00, 1290000.00, 100, 'LEG001', 'Lego', '8+ tuổi', TRUE, 4),
('Bộ đồ chơi bác sĩ', 'Bộ đồ chơi mô phỏng nghề bác sĩ đầy đủ', 450000.00, NULL, 75, 'DOC001', 'KidEdu', '3-6 tuổi', TRUE, 2),
('Xe đạp trẻ em 3 bánh', 'Xe đạp 3 bánh an toàn cho bé từ 2-5 tuổi', 1200000.00, 999000.00, 30, 'BIK001', 'KidRide', '2-5 tuổi', TRUE, 3),
('Búp bê Barbie thời trang', 'Búp bê Barbie với 3 bộ trang phục có thể thay đổi', 550000.00, 450000.00, 60, 'BAR001', 'Barbie', '3+ tuổi', TRUE, 5),
('Bộ đất nặn sáng tạo', 'Bộ đất nặn Play-Doh 24 màu an toàn', 350000.00, 299000.00, 120, 'CLY001', 'Play-Doh', '3+ tuổi', TRUE, 6),
('Đàn piano điện tử trẻ em', 'Đàn piano điện tử mini 37 phím với 8 nhạc cụ', 890000.00, 750000.00, 40, 'MUS001', 'Melody', '4-10 tuổi', TRUE, 7),
('Đồ chơi treo nôi cho bé', 'Đồ chơi treo nôi với 4 con thú nhồi bông xoay', 420000.00, NULL, 80, 'BAB001', 'BabyCare', '0-12 tháng', TRUE, 8),
('Máy bay điều khiển Drone', 'Drone mini có camera HD 720p, điều khiển từ xa', 3200000.00, 2850000.00, 25, 'DRN001', 'SkyTech', '10+ tuổi', TRUE, 1),
('Bộ đồ chơi nhà bếp mini', 'Bộ đồ chơi nhà bếp đầy đủ với bếp, nồi, chảo', 680000.00, 550000.00, 55, 'KIT001', 'Little Chef', '3-8 tuổi', TRUE, 2);

-- Chèn customers (admin: admin123)
INSERT INTO customers (username, password, email, full_name, phone, address, is_active, role) VALUES
('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTV4yCq', 'admin@toystore.com', 'Quản trị viên', '0987654321', 'Hà Nội', TRUE, 'ADMIN'),
('user01', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTV4yCq', 'user01@email.com', 'Nguyễn Văn A', '0912345678', 'TP.HCM', TRUE, 'USER');

-- ============================================
-- PHẦN 2: UPDATE ĐƯỜNG DẪN ẢNH
-- ============================================
SET SQL_SAFE_UPDATES = 0;

-- Update categories images
UPDATE categories SET image_url = '/images/categories/electronics.jpg' WHERE id = 1;
UPDATE categories SET image_url = '/images/categories/educational.jpg' WHERE id = 2;
UPDATE categories SET image_url = '/images/categories/sports.jpg' WHERE id = 3;
UPDATE categories SET image_url = '/images/categories/building.jpg' WHERE id = 4;
UPDATE categories SET image_url = '/images/categories/dolls.jpg' WHERE id = 5;
UPDATE categories SET image_url = '/images/categories/creative.jpg' WHERE id = 6;
UPDATE categories SET image_url = '/images/categories/music.jpg' WHERE id = 7;
UPDATE categories SET image_url = '/images/categories/baby.jpg' WHERE id = 8;

-- Update products images
UPDATE products SET main_image = '/images/products/robot-ai.jpg' WHERE id = 1;
UPDATE products SET main_image = '/images/products/lego-city.jpg' WHERE id = 2;
UPDATE products SET main_image = '/images/products/doctor-set.jpg' WHERE id = 3;
UPDATE products SET main_image = '/images/products/kids-bike.jpg' WHERE id = 4;
UPDATE products SET main_image = '/images/products/barbie-fashion.jpg' WHERE id = 5;
UPDATE products SET main_image = '/images/products/play-doh.jpg' WHERE id = 6;
UPDATE products SET main_image = '/images/products/kids-piano.jpg' WHERE id = 7;
UPDATE products SET main_image = '/images/products/baby-mobile.jpg' WHERE id = 8;
UPDATE products SET main_image = '/images/products/drone.jpg' WHERE id = 9;
UPDATE products SET main_image = '/images/products/kitchen-set.jpg' WHERE id = 10;

SET SQL_SAFE_UPDATES = 1;

-- ============================================
-- PHẦN 3: KIỂM TRA KẾT QUẢ
-- ============================================
SELECT '=== SETUP HOÀN TẤT ===' AS '';
SELECT 'Dữ liệu mẫu đã được chèn và cập nhật ảnh!' AS Message;

SELECT 'Categories:' AS '';
SELECT id, name, image_url FROM categories;

SELECT 'Products:' AS '';
SELECT id, name, main_image FROM products;

SELECT '=== THỐNG KÊ ===' AS '';
SELECT
    'Categories' AS 'Bảng',
    COUNT(*) AS 'Tổng',
    COUNT(image_url) AS 'Có ảnh'
FROM categories
UNION ALL
SELECT
    'Products',
    COUNT(*),
    COUNT(main_image)
FROM products;
