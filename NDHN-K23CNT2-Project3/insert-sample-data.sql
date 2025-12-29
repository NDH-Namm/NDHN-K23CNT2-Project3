-- File: insert-sample-data.sql
-- CHÈN DỮ LIỆU MẪU CHO TOYSTORE
-- Chạy TRƯỚC khi update ảnh

USE toystore_db;

-- ============================================
-- 1. XÓA DỮ LIỆU CŨ (NẾU CÓ)
-- ============================================
SET FOREIGN_KEY_CHECKS = 0;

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

-- ============================================
-- 2. CHÈN DỮ LIỆU MẪU
-- ============================================

-- 2.1 Danh mục sản phẩm
INSERT INTO categories (name, description, status) VALUES
('Đồ chơi điện tử', 'Robot, ô tô điều khiển, máy bay drone', TRUE),
('Đồ chơi giáo dục', 'Đồ chơi phát triển trí tuệ, kỹ năng', TRUE),
('Đồ chơi vận động', 'Xe đạp, xe scooter, đồ chơi thể thao', TRUE),
('Đồ chơi lắp ráp', 'Lego, xếp hình, mô hình lắp ráp', TRUE),
('Búp bê và thú nhồi bông', 'Búp bê, gấu bông, thú nhồi bông', TRUE),
('Đồ chơi sáng tạo', 'Bộ màu vẽ, đất nặn, đồ chơi nghệ thuật', TRUE),
('Đồ chơi âm nhạc', 'Đàn, trống, nhạc cụ cho trẻ em', TRUE),
('Đồ chơi cho bé sơ sinh', 'Đồ chơi an toàn cho trẻ sơ sinh', TRUE);

-- 2.2 Phương thức thanh toán
INSERT INTO payment_methods (name, description, enabled) VALUES
('COD', 'Thanh toán khi nhận hàng', TRUE),
('Chuyển khoản ngân hàng', 'Chuyển khoản qua ngân hàng', TRUE),
('VNPay', 'Thanh toán qua VNPay', TRUE),
('Momo', 'Thanh toán qua ví MoMo', TRUE);

-- 2.3 Khách hàng (password: admin123 cho tất cả)
INSERT INTO customers (username, password, email, full_name, phone, address, is_active, role) VALUES
('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTV4yCq', 'admin@toystore.com', 'Quản trị viên', '0987654321', 'Hà Nội', TRUE, 'ADMIN'),
('user01', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTV4yCq', 'user01@email.com', 'Nguyễn Văn A', '0912345678', 'TP.HCM', TRUE, 'USER'),
('user02', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTV4yCq', 'user02@email.com', 'Trần Thị B', '0923456789', 'Đà Nẵng', TRUE, 'USER');

-- 2.4 Sản phẩm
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

-- 2.5 Tin tức
INSERT INTO news_categories (name, description) VALUES
('Tin tức', 'Các tin tức mới nhất về đồ chơi'),
('Khuyến mãi', 'Chương trình khuyến mãi, giảm giá'),
('Hướng dẫn', 'Hướng dẫn sử dụng và bảo quản'),
('Đánh giá', 'Đánh giá sản phẩm từ chuyên gia');

INSERT INTO news (title, content, published, view_count, category_id) VALUES
('Top 10 đồ chơi giáo dục tốt nhất năm 2024', 'Trong bài viết này, chúng tôi sẽ giới thiệu 10 món đồ chơi giáo dục hàng đầu...', TRUE, 125, 1),
('Chương trình giảm giá 30% nhân ngày Quốc tế thiếu nhi', 'Nhân dịp ngày Quốc tế thiếu nhi 1/6, ToyStore triển khai chương trình giảm giá 30%...', TRUE, 89, 2),
('Hướng dẫn vệ sinh và bảo quản đồ chơi cho bé', 'Đồ chơi tiếp xúc trực tiếp với trẻ em nên cần được vệ sinh thường xuyên...', TRUE, 67, 3),
('Đánh giá chi tiết Robot thông minh AI', 'Robot AI là sản phẩm mới nhất với nhiều tính năng ấn tượng...', TRUE, 42, 4);

-- 2.6 Banner
INSERT INTO banners (title, image_url, link, description, position, active, display_order) VALUES
('Giảm giá lên đến 50%', '/images/banners/sale-50.jpg', '/products?category=1', 'Ưu đãi đặc biệt cho đồ chơi điện tử', 'TOP', TRUE, 1),
('Đồ chơi mới 2024', '/images/banners/new-2024.jpg', '/products/new', 'Khám phá bộ sưu tập đồ chơi mới nhất', 'MIDDLE', TRUE, 2),
('Miễn phí vận chuyển', '/images/banners/free-shipping.jpg', '/shipping-info', 'Miễn phí vận chuyển cho đơn hàng từ 500K', 'BOTTOM', TRUE, 3);

-- 2.7 Đánh giá
INSERT INTO reviews (rating, comment, product_id, customer_id) VALUES
(5, 'Sản phẩm rất tốt, con tôi thích mê. Robot hoạt động mượt, âm thanh rõ ràng.', 1, 2),
(4, 'Bộ Lego rất đẹp, nhiều chi tiết. Tuy nhiên giá hơi cao so với mặt bằng chung.', 2, 2),
(5, 'Bé nhà mình rất thích bộ đồ chơi bác sĩ này. Chất liệu nhựa tốt, không có cạnh sắc.', 3, 3);

-- ============================================
-- 3. KIỂM TRA DỮ LIỆU ĐÃ CHÈN
-- ============================================
SELECT '=== KIỂM TRA DỮ LIỆU ===' AS '';

SELECT 'Categories:' AS '';
SELECT id, name FROM categories;

SELECT 'Products:' AS '';
SELECT id, name, price, category_id FROM products;

SELECT 'Customers:' AS '';
SELECT id, username, email, role FROM customers;

SELECT 'News:' AS '';
SELECT id, title, category_id FROM news;

SELECT '=== TỔNG SỐ BẢN GHI ===' AS '';
SELECT 'Categories' AS Table_Name, COUNT(*) AS Record_Count FROM categories
UNION ALL
SELECT 'Products', COUNT(*) FROM products
UNION ALL
SELECT 'Customers', COUNT(*) FROM customers
UNION ALL
SELECT 'News', COUNT(*) FROM news
UNION ALL
SELECT 'Reviews', COUNT(*) FROM reviews;