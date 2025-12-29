-- File: update-images-final.sql
-- Chạy SAU KHI đã chèn dữ liệu mẫu

USE toystore_db;

-- Tắt safe update mode tạm thời
SET SQL_SAFE_UPDATES = 0;

-- ============================================
-- 1. UPDATE ẢNH CATEGORIES
-- ============================================
UPDATE categories SET image_url = '/images/categories/electronics.jpg' WHERE id = 1;
UPDATE categories SET image_url = '/images/categories/educational.jpg' WHERE id = 2;
UPDATE categories SET image_url = '/images/categories/sports.jpg' WHERE id = 3;
UPDATE categories SET image_url = '/images/categories/building.jpg' WHERE id = 4;
UPDATE categories SET image_url = '/images/categories/dolls.jpg' WHERE id = 5;
UPDATE categories SET image_url = '/images/categories/creative.jpg' WHERE id = 6;
UPDATE categories SET image_url = '/images/categories/music.jpg' WHERE id = 7;
UPDATE categories SET image_url = '/images/categories/baby.jpg' WHERE id = 8;

-- ============================================
-- 2. UPDATE ẢNH PRODUCTS
-- ============================================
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

-- ============================================
-- 3. UPDATE ẢNH NEWS
-- ============================================
UPDATE news SET thumbnail = '/images/news/top10-educational-toys.jpg' WHERE id = 1;
UPDATE news SET thumbnail = '/images/news/kids-day-sale.jpg' WHERE id = 2;
UPDATE news SET thumbnail = '/images/news/toy-cleaning-guide.jpg' WHERE id = 3;
UPDATE news SET thumbnail = '/images/news/robot-review.jpg' WHERE id = 4;

-- Bật lại safe update mode
SET SQL_SAFE_UPDATES = 1;

-- ============================================
-- 4. KIỂM TRA KẾT QUẢ
-- ============================================
SELECT '=== KẾT QUẢ UPDATE ===' AS '';

SELECT 'Categories với ảnh:' AS '';
SELECT id, name, image_url FROM categories WHERE image_url IS NOT NULL;

SELECT 'Products với ảnh:' AS '';
SELECT id, name, main_image FROM products WHERE main_image IS NOT NULL;

SELECT 'News với thumbnail:' AS '';
SELECT id, title, thumbnail FROM news WHERE thumbnail IS NOT NULL;

SELECT '=== TỔNG KẾT ===' AS '';
SELECT
    'Categories' AS Table_Name,
    COUNT(*) AS Total,
    COUNT(image_url) AS With_Image,
    CONCAT(ROUND(COUNT(image_url) * 100.0 / COUNT(*), 0), '%') AS Percentage
FROM categories
UNION ALL
SELECT
    'Products',
    COUNT(*),
    COUNT(main_image),
    CONCAT(ROUND(COUNT(main_image) * 100.0 / COUNT(*), 0), '%')
FROM products
UNION ALL
SELECT
    'News',
    COUNT(*),
    COUNT(thumbnail),
    CONCAT(ROUND(COUNT(thumbnail) * 100.0 / COUNT(*), 0), '%')
FROM news;