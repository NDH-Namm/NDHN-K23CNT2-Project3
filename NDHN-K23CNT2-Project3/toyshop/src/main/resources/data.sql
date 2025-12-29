-- Sử dụng database
USE toystore_db;

-- Tắt kiểm tra khóa ngoại tạm thời để insert dữ liệu
SET FOREIGN_KEY_CHECKS = 0;

-- 1. Thêm dữ liệu danh mục sản phẩm
INSERT INTO categories (name, description, image_url, status, created_at, updated_at) VALUES
('Đồ chơi điện tử', 'Robot, ô tô điều khiển, máy bay drone và các đồ chơi công nghệ cao', '/images/categories/electronics.jpg', TRUE, NOW(), NOW()),
('Đồ chơi giáo dục', 'Đồ chơi phát triển trí tuệ, kỹ năng cho trẻ em', '/images/categories/educational.jpg', TRUE, NOW(), NOW()),
('Đồ chơi vận động', 'Xe đạp, xe scooter, bể bơi và đồ chơi thể thao', '/images/categories/sports.jpg', TRUE, NOW(), NOW()),
('Đồ chơi lắp ráp', 'Lego, mô hình lắp ráp, xếp hình sáng tạo', '/images/categories/building.jpg', TRUE, NOW(), NOW()),
('Búp bê và thú nhồi bông', 'Búp bê, gấu bông, thú nhồi bông các loại', '/images/categories/dolls.jpg', TRUE, NOW(), NOW()),
('Đồ chơi sáng tạo', 'Bộ màu vẽ, đất nặn, đồ chơi nghệ thuật', '/images/categories/creative.jpg', TRUE, NOW(), NOW()),
('Đồ chơi âm nhạc', 'Đàn, trống, nhạc cụ cho trẻ em', '/images/categories/music.jpg', TRUE, NOW(), NOW()),
('Đồ chơi cho bé sơ sinh', 'Đồ chơi an toàn cho trẻ sơ sinh và trẻ nhỏ', '/images/categories/baby.jpg', TRUE, NOW(), NOW());

-- 2. Thêm phương thức thanh toán
INSERT INTO payment_methods (name, description, enabled, created_at) VALUES
('COD', 'Thanh toán khi nhận hàng (Cash on Delivery)', TRUE, NOW()),
('Chuyển khoản ngân hàng', 'Chuyển khoản qua Internet Banking hoặc ATM', TRUE, NOW()),
('VNPay', 'Thanh toán qua cổng VNPay', TRUE, NOW()),
('Momo', 'Thanh toán qua ví điện tử MoMo', TRUE, NOW()),
('ZaloPay', 'Thanh toán qua ví ZaloPay', TRUE, NOW());

-- 3. Thêm tài khoản admin (mật khẩu: admin123)
INSERT INTO customers (username, password, email, full_name, phone, address, is_active, role, created_at, updated_at) VALUES
('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTV4yCq', 'admin@toystore.com', 'Quản trị viên hệ thống', '0987654321', '123 Đường ABC, Quận 1, TP.HCM', TRUE, 'ADMIN', NOW(), NOW()),
('staff01', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTV4yCq', 'staff@toystore.com', 'Nhân viên kho', '0978123456', '456 Đường XYZ, Quận 2, TP.HCM', TRUE, 'STAFF', NOW(), NOW()),
('customer01', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTV4yCq', 'customer@email.com', 'Nguyễn Văn A', '0912345678', '789 Đường DEF, Quận 3, TP.HCM', TRUE, 'USER', NOW(), NOW());

-- 4. Thêm sản phẩm mẫu
INSERT INTO products (name, description, price, discount_price, quantity, sku, brand, age_range, main_image, active, category_id, created_at, updated_at) VALUES
('Robot thông minh AI RobotX', 'Robot điều khiển bằng giọng nói, tích hợp AI, có thể nhảy múa, kể chuyện và dạy tiếng Anh cho trẻ em. Sản phẩm được làm từ nhựa ABS an toàn, pin sạc Li-ion 2000mAh.', 2500000, 1990000, 50, 'ROB001', 'SmartTech', '6-12 tuổi', '/images/products/robot-ai.jpg', TRUE, 1, NOW(), NOW()),
('Bộ xếp hình Lego City 1000 mảnh', 'Bộ xếp hình Lego chủ đề thành phố hiện đại với 1000 mảnh, bao gồm tòa nhà, xe cộ và nhân vật. Phát triển tư duy sáng tạo và kỹ năng giải quyết vấn đề cho trẻ.', 1500000, 1290000, 100, 'LEG001', 'Lego', '8+ tuổi', '/images/products/lego-city.jpg', TRUE, 4, NOW(), NOW()),
('Bộ đồ chơi bác sĩ y tế', 'Bộ đồ chơi mô phỏng nghề bác sĩ đầy đủ với ống nghe, nhiệt kế, kim tiêm đồ chơi. Giúp trẻ làm quen với nghề nghiệp và giảm sợ hãi khi đi khám bệnh.', 450000, NULL, 75, 'DOC001', 'KidEdu', '3-6 tuổi', '/images/products/doctor-set.jpg', TRUE, 2, NOW(), NOW()),
('Xe đạp trẻ em 3 bánh Royal', 'Xe đạp 3 bánh an toàn cho bé, có giỏ phía trước, chuông, yên ngồi êm ái. Khung thép chắc chắn, bánh xe cao su đặc an toàn, phù hợp cho bé từ 2-5 tuổi.', 1200000, 999000, 30, 'BIK001', 'KidRide', '2-5 tuổi', '/images/products/kids-bike.jpg', TRUE, 3, NOW(), NOW()),
('Búp bê Barbie thời trang 2024', 'Búp bê Barbie với 3 bộ trang phục có thể thay đổi, tóc có thể chải được. Đi kèm phụ kiện: túi xách, giày, vòng cổ. Cao 30cm, chất liệu nhựa an toàn.', 550000, 450000, 60, 'BAR001', 'Barbie', '3+ tuổi', '/images/products/barbie-fashion.jpg', TRUE, 5, NOW(), NOW()),
('Bộ đất nặn sáng tạo 24 màu', 'Bộ đất nặn Play-Doh 24 màu an toàn, không độc hại, kèm khuôn tạo hình động vật, hoa quả. Kích thích sáng tạo và phát triển vận động tinh cho trẻ.', 350000, 299000, 120, 'CLY001', 'Play-Doh', '3+ tuổi', '/images/products/play-doh.jpg', TRUE, 6, NOW(), NOW()),
('Đàn piano điện tử trẻ em', 'Đàn piano điện tử mini 37 phím với 8 nhạc cụ mô phỏng, 12 giai điệu demo, microphone. Pin AA, loa tích hợp, phù hợp cho bé làm quen với âm nhạc.', 890000, 750000, 40, 'MUS001', 'Melody', '4-10 tuổi', '/images/products/kids-piano.jpg', TRUE, 7, NOW(), NOW()),
('Đồ chơi treo nôi cho bé sơ sinh', 'Đồ chơi treo nôi với 4 con thú nhồi bông xoay, nhạc êm dịu, đèn LED nhấp nháy. Chất liệu vải cotton mềm mại, an toàn cho trẻ sơ sinh.', 420000, NULL, 80, 'BAB001', 'BabyCare', '0-12 tháng', '/images/products/baby-mobile.jpg', TRUE, 8, NOW(), NOW()),
('Máy bay điều khiển từ xa Drone', 'Drone mini có camera HD 720p, điều khiển từ xa 2.4GHz, thời gian bay 10 phút, phạm vi điều khiển 100m. Phù hợp cho trẻ từ 10 tuổi trở lên.', 3200000, 2850000, 25, 'DRN001', 'SkyTech', '10+ tuổi', '/images/products/drone.jpg', TRUE, 1, NOW(), NOW()),
('Bộ đồ chơi nhà bếp mini', 'Bộ đồ chơi nhà bếp đầy đủ với bếp, nồi, chảo, dao, thực phẩm đồ chơi. Chất liệu nhựa ABS cao cấp, không chứa BPA, kích thước phù hợp cho trẻ mẫu giáo.', 680000, 550000, 55, 'KIT001', 'Little Chef', '3-8 tuổi', '/images/products/kitchen-set.jpg', TRUE, 2, NOW(), NOW());

-- 5. Thêm hình ảnh sản phẩm
INSERT INTO product_images (image_url, is_primary, product_id, created_at) VALUES
('/images/products/robot-ai-1.jpg', TRUE, 1, NOW()),
('/images/products/robot-ai-2.jpg', FALSE, 1, NOW()),
('/images/products/robot-ai-3.jpg', FALSE, 1, NOW()),
('/images/products/lego-city-1.jpg', TRUE, 2, NOW()),
('/images/products/lego-city-2.jpg', FALSE, 2, NOW()),
('/images/products/doctor-set-1.jpg', TRUE, 3, NOW()),
('/images/products/kids-bike-1.jpg', TRUE, 4, NOW()),
('/images/products/kids-bike-2.jpg', FALSE, 4, NOW()),
('/images/products/barbie-1.jpg', TRUE, 5, NOW()),
('/images/products/barbie-2.jpg', FALSE, 5, NOW());

-- 6. Thêm danh mục tin tức
INSERT INTO news_categories (name, description, created_at) VALUES
('Tin tức', 'Các tin tức mới nhất về đồ chơi', NOW()),
('Khuyến mãi', 'Chương trình khuyến mãi, giảm giá', NOW()),
('Hướng dẫn', 'Hướng dẫn sử dụng và bảo quản đồ chơi', NOW()),
('Đánh giá', 'Đánh giá sản phẩm từ chuyên gia', NOW());

-- 7. Thêm tin tức mẫu
INSERT INTO news (title, content, thumbnail, seo_title, seo_description, seo_keywords, published, view_count, category_id, created_at, updated_at) VALUES
('Top 10 đồ chơi giáo dục tốt nhất năm 2024', 'Trong bài viết này, chúng tôi sẽ giới thiệu 10 món đồ chơi giáo dục hàng đầu giúp phát triển trí tuệ cho trẻ em. Các sản phẩm được lựa chọn dựa trên tiêu chí an toàn, giáo dục và độ bền...', '/images/news/top10-educational-toys.jpg', 'Top 10 đồ chơi giáo dục 2024 | ToyStore', 'Khám phá 10 món đồ chơi giáo dục tốt nhất năm 2024 giúp trẻ phát triển toàn diện', 'đồ chơi giáo dục, đồ chơi thông minh, phát triển trí tuệ', TRUE, 125, 1, NOW(), NOW()),
('Chương trình giảm giá 30% nhân ngày Quốc tế thiếu nhi', 'Nhân dịp ngày Quốc tế thiếu nhi 1/6, ToyStore triển khai chương trình giảm giá 30% cho tất cả các sản phẩm đồ chơi. Thời gian áp dụng từ 25/5 đến 5/6/2024...', '/images/news/kids-day-sale.jpg', 'Giảm giá 30% ngày Quốc tế thiếu nhi | ToyStore', 'Cơ hội mua đồ chơi với giá ưu đãi 30% nhân ngày Quốc tế thiếu nhi 1/6', 'giảm giá, khuyến mãi, quốc tế thiếu nhi', TRUE, 89, 2, NOW(), NOW()),
('Hướng dẫn vệ sinh và bảo quản đồ chơi cho bé', 'Đồ chơi tiếp xúc trực tiếp với trẻ em nên cần được vệ sinh thường xuyên. Bài viết này sẽ hướng dẫn chi tiết cách vệ sinh các loại đồ chơi bằng nhựa, vải và gỗ...', '/images/news/toy-cleaning-guide.jpg', 'Hướng dẫn vệ sinh đồ chơi cho bé | ToyStore', 'Cách vệ sinh và bảo quản đồ chơi an toàn, đảm bảo sức khỏe cho trẻ', 'vệ sinh đồ chơi, bảo quản đồ chơi, an toàn cho bé', TRUE, 67, 3, NOW(), NOW()),
('Đánh giá chi tiết Robot thông minh AI RobotX', 'Robot AI RobotX là sản phẩm mới nhất của SmartTech với nhiều tính năng ấn tượng. Trong bài đánh giá này, chúng tôi sẽ phân tích ưu nhược điểm của sản phẩm...', '/images/news/robot-review.jpg', 'Đánh giá Robot AI RobotX | ToyStore', 'Đánh giá chi tiết Robot thông minh AI RobotX - đồ chơi công nghệ cao cho trẻ', 'đánh giá robot, đồ chơi công nghệ, robot AI', TRUE, 42, 4, NOW(), NOW());

-- 8. Thêm banner quảng cáo
INSERT INTO banners (title, image_url, link, description, position, active, display_order, start_date, end_date, created_at, updated_at) VALUES
('Giảm giá lên đến 50%', '/images/banners/sale-50.jpg', '/products?category=1', 'Ưu đãi đặc biệt cho đồ chơi điện tử', 'TOP', TRUE, 1, '2024-01-01', '2024-12-31', NOW(), NOW()),
('Đồ chơi mới 2024', '/images/banners/new-2024.jpg', '/products/new', 'Khám phá bộ sưu tập đồ chơi mới nhất', 'MIDDLE', TRUE, 2, '2024-01-01', '2024-12-31', NOW(), NOW()),
('Miễn phí vận chuyển', '/images/banners/free-shipping.jpg', '/shipping-info', 'Miễn phí vận chuyển cho đơn hàng từ 500K', 'BOTTOM', TRUE, 3, '2024-01-01', '2024-12-31', NOW(), NOW());

-- 9. Thêm đánh giá sản phẩm
INSERT INTO reviews (rating, comment, product_id, customer_id, created_at) VALUES
(5, 'Sản phẩm rất tốt, con tôi thích mê. Robot hoạt động mượt, âm thanh rõ ràng, pin trâu.', 1, 3, NOW()),
(4, 'Bộ Lego rất đẹp, nhiều chi tiết. Tuy nhiên giá hơi cao so với mặt bằng chung.', 2, 3, NOW()),
(5, 'Bé nhà mình rất thích bộ đồ chơi bác sĩ này. Chất liệu nhựa tốt, không có cạnh sắc.', 3, 3, NOW());

-- 10. Thêm đơn hàng mẫu
INSERT INTO orders (order_code, order_date, total_amount, shipping_address, shipping_phone, shipping_name, notes, status, customer_id, payment_method_id) VALUES
('ORD20240615001', NOW(), 1990000, '789 Đường DEF, Quận 3, TP.HCM', '0912345678', 'Nguyễn Văn A', 'Giao hàng giờ hành chính', 'DELIVERED', 3, 1),
('ORD20240615002', NOW(), 2740000, '123 Đường GHI, Quận 5, TP.HCM', '0923456789', 'Trần Thị B', 'Để hàng trước cổng', 'PROCESSING', 3, 2);

-- 11. Thêm chi tiết đơn hàng
INSERT INTO order_details (quantity, unit_price, sub_total, order_id, product_id) VALUES
(1, 1990000, 1990000, 1, 1),
(1, 1290000, 1290000, 2, 2),
(1, 450000, 450000, 2, 5),
(2, 299000, 598000, 2, 6);

-- 12. Thêm danh sách yêu thích
INSERT INTO wishlists (customer_id, product_id, created_at) VALUES
(3, 1, NOW()),
(3, 4, NOW()),
(3, 7, NOW());

-- Bật lại kiểm tra khóa ngoại
SET FOREIGN_KEY_CHECKS = 1;

-- Hiển thị thông báo hoàn thành
SELECT 'Database initialization completed successfully!' AS message;