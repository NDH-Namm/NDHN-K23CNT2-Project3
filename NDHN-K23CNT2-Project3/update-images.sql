-- File: update-images.sql
-- Cập nhật đường dẫn ảnh cho ToyStore database
-- Chạy trong MySQL Workbench

USE toystore_db;

-- ============================================
-- 1. CẬP NHẬT ẢNH DANH MỤC (CATEGORIES)
-- ============================================
UPDATE categories
SET image_url = '/images/categories/electronics.jpg'
WHERE name = 'Đồ chơi điện tử';

UPDATE categories
SET image_url = '/images/categories/educational.jpg'
WHERE name = 'Đồ chơi giáo dục';

UPDATE categories
SET image_url = '/images/categories/sports.jpg'
WHERE name = 'Đồ chơi vận động';

UPDATE categories
SET image_url = '/images/categories/building.jpg'
WHERE name = 'Đồ chơi lắp ráp';

UPDATE categories
SET image_url = '/images/categories/dolls.jpg'
WHERE name = 'Búp bê và thú nhồi bông';

UPDATE categories
SET image_url = '/images/categories/creative.jpg'
WHERE name = 'Đồ chơi sáng tạo';

UPDATE categories
SET image_url = '/images/categories/music.jpg'
WHERE name = 'Đồ chơi âm nhạc';

UPDATE categories
SET image_url = '/images/categories/baby.jpg'
WHERE name = 'Đồ chơi cho bé sơ sinh';

-- ============================================
-- 2. CẬP NHẬT ẢNH SẢN PHẨM (PRODUCTS)
-- ============================================
-- Robot AI
UPDATE products
SET main_image = '/images/products/robot-ai.jpg'
WHERE name LIKE '%Robot%'
   OR name LIKE '%robot%'
   OR description LIKE '%Robot%';

-- Lego
UPDATE products
SET main_image = '/images/products/lego-city.jpg'
WHERE name LIKE '%Lego%'
   OR name LIKE '%lego%'
   OR name LIKE '%xếp hình%';

-- Bác sĩ
UPDATE products
SET main_image = '/images/products/doctor-set.jpg'
WHERE name LIKE '%bác sĩ%'
   OR description LIKE '%bác sĩ%'
   OR name LIKE '%Doctor%';

-- Xe đạp
UPDATE products
SET main_image = '/images/products/kids-bike.jpg'
WHERE name LIKE '%xe đạp%'
   OR name LIKE '%bánh%'
   OR description LIKE '%đạp%';

-- Barbie
UPDATE products
SET main_image = '/images/products/barbie-fashion.jpg'
WHERE name LIKE '%Barbie%'
   OR name LIKE '%búp bê%'
   OR description LIKE '%búp bê%';

-- Đất nặn
UPDATE products
SET main_image = '/images/products/play-doh.jpg'
WHERE name LIKE '%đất nặn%'
   OR name LIKE '%Play-Doh%'
   OR description LIKE '%nặn%';

-- Piano
UPDATE products
SET main_image = '/images/products/kids-piano.jpg'
WHERE name LIKE '%piano%'
   OR name LIKE '%đàn%'
   OR description LIKE '%nhạc%';

-- Đồ chơi treo nôi
UPDATE products
SET main_image = '/images/products/baby-mobile.jpg'
WHERE name LIKE '%nôi%'
   OR name LIKE '%treo%'
   OR description LIKE '%nôi%';

-- Drone
UPDATE products
SET main_image = '/images/products/drone.jpg'
WHERE name LIKE '%Drone%'
   OR name LIKE '%máy bay%'
   OR description LIKE '%điều khiển%';

-- Nhà bếp
UPDATE products
SET main_image = '/images/products/kitchen-set.jpg'
WHERE name LIKE '%nhà bếp%'
   OR name LIKE '%bếp%'
   OR description LIKE '%nấu ăn%';

-- ============================================
-- 3. CẬP NHẬT ẢNH TIN TỨC (NEWS)
-- ============================================
-- Top 10 đồ chơi giáo dục
UPDATE news
SET thumbnail = '/images/news/top10-educational-toys.jpg'
WHERE title LIKE '%Top 10%'
   OR title LIKE '%top 10%';

-- Khuyến mãi
UPDATE news
SET thumbnail = '/images/news/kids-day-sale.jpg'
WHERE title LIKE '%giảm giá%'
   OR title LIKE '%sale%'
   OR title LIKE '%khuyến mãi%';

-- Hướng dẫn
UPDATE news
SET thumbnail = '/images/news/toy-cleaning-guide.jpg'
WHERE title LIKE '%hướng dẫn%'
   OR title LIKE '%vệ sinh%'
   OR title LIKE '%bảo quản%';

-- Đánh giá
UPDATE news
SET thumbnail = '/images/news/robot-review.jpg'
WHERE title LIKE '%đánh giá%'
   OR title LIKE '%review%'
   OR title LIKE '%Robot%';

-- ============================================
-- 4. KIỂM TRA KẾT QUẢ
-- ============================================
SELECT '=== DANH MỤC (CATEGORIES) ===' AS '';
SELECT
    id AS 'ID',
    name AS 'Tên danh mục',
    CASE
        WHEN image_url IS NOT NULL THEN '✅ Có ảnh'
        ELSE '❌ Chưa có ảnh'
    END AS 'Trạng thái',
    image_url AS 'Đường dẫn ảnh'
FROM categories
ORDER BY id;

SELECT '=== SẢN PHẨM (PRODUCTS) ===' AS '';
SELECT
    id AS 'ID',
    name AS 'Tên sản phẩm',
    CASE
        WHEN main_image IS NOT NULL THEN '✅ Có ảnh'
        ELSE '❌ Chưa có ảnh'
    END AS 'Trạng thái',
    main_image AS 'Ảnh chính'
FROM products
ORDER BY id;

SELECT '=== TIN TỨC (NEWS) ===' AS '';
SELECT
    id AS 'ID',
    title AS 'Tiêu đề',
    CASE
        WHEN thumbnail IS NOT NULL THEN '✅ Có ảnh'
        ELSE '❌ Chưa có ảnh'
    END AS 'Trạng thái',
    thumbnail AS 'Ảnh thumbnail'
FROM news
ORDER BY id;

-- ============================================
-- 5. TỔNG KẾT
-- ============================================
SELECT '=== TỔNG KẾT CẬP NHẬT ===' AS '';

SELECT
    'Categories' AS 'Bảng',
    COUNT(*) AS 'Tổng số',
    COUNT(image_url) AS 'Đã có ảnh',
    COUNT(*) - COUNT(image_url) AS 'Chưa có ảnh'
FROM categories

UNION ALL

SELECT
    'Products',
    COUNT(*),
    COUNT(main_image),
    COUNT(*) - COUNT(main_image)
FROM products

UNION ALL

SELECT
    'News',
    COUNT(*),
    COUNT(thumbnail),
    COUNT(*) - COUNT(thumbnail)
FROM news;

SELECT '✅ CẬP NHẬT HOÀN TẤT!' AS '';