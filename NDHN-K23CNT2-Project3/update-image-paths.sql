-- File: update-image-paths.sql
-- Chạy trong MySQL Workbench sau khi đã tạo ảnh

USE toystore_db;

-- 1. Cập nhật ảnh categories
UPDATE categories SET image_url = '/images/categories/electronics.jpg' WHERE name = 'Đồ chơi điện tử';
UPDATE categories SET image_url = '/images/categories/educational.jpg' WHERE name = 'Đồ chơi giáo dục';
UPDATE categories SET image_url = '/images/categories/sports.jpg' WHERE name = 'Đồ chơi vận động';
UPDATE categories SET image_url = '/images/categories/building.jpg' WHERE name = 'Đồ chơi lắp ráp';
UPDATE categories SET image_url = '/images/categories/dolls.jpg' WHERE name = 'Búp bê và thú nhồi bông';
UPDATE categories SET image_url = '/images/categories/creative.jpg' WHERE name = 'Đồ chơi sáng tạo';
UPDATE categories SET image_url = '/images/categories/music.jpg' WHERE name = 'Đồ chơi âm nhạc';
UPDATE categories SET image_url = '/images/categories/baby.jpg' WHERE name = 'Đồ chơi cho bé sơ sinh';

-- 2. Cập nhật ảnh products
UPDATE products SET main_image = '/images/products/robot-ai.jpg' WHERE name LIKE '%Robot%' OR name LIKE '%robot%';
UPDATE products SET main_image = '/images/products/lego-city.jpg' WHERE name LIKE '%Lego%' OR name LIKE '%lego%';
UPDATE products SET main_image = '/images/products/doctor-set.jpg' WHERE name LIKE '%bác sĩ%' OR description LIKE '%bác sĩ%';
UPDATE products SET main_image = '/images/products/kids-bike.jpg' WHERE name LIKE '%xe đạp%' OR name LIKE '%bánh%';
UPDATE products SET main_image = '/images/products/barbie-fashion.jpg' WHERE name LIKE '%Barbie%' OR name LIKE '%búp bê%';
UPDATE products SET main_image = '/images/products/play-doh.jpg' WHERE name LIKE '%đất nặn%' OR name LIKE '%Play-Doh%';
UPDATE products SET main_image = '/images/products/kids-piano.jpg' WHERE name LIKE '%piano%' OR name LIKE '%đàn%';
UPDATE products SET main_image = '/images/products/baby-mobile.jpg' WHERE name LIKE '%nôi%' OR name LIKE '%treo%';
UPDATE products SET main_image = '/images/products/drone.jpg' WHERE name LIKE '%Drone%' OR name LIKE '%máy bay%';
UPDATE products SET main_image = '/images/products/kitchen-set.jpg' WHERE name LIKE '%nhà bếp%' OR name LIKE '%bếp%';

-- 3. Cập nhật ảnh news
UPDATE news SET thumbnail = '/images/news/top10-educational-toys.jpg' WHERE title LIKE '%Top 10%';
UPDATE news SET thumbnail = '/images/news/kids-day-sale.jpg' WHERE title LIKE '%giảm giá%' OR title LIKE '%sale%';
UPDATE news SET thumbnail = '/images/news/toy-cleaning-guide.jpg' WHERE title LIKE '%hướng dẫn%' OR title LIKE '%vệ sinh%';
UPDATE news SET thumbnail = '/images/news/robot-review.jpg' WHERE title LIKE '%đánh giá%' OR title LIKE '%review%';

-- 4. Kiểm tra kết quả
SELECT 'Categories:' AS Table_Name;
SELECT id, name, image_url FROM categories;

SELECT 'Products:' AS Table_Name;
SELECT id, name, main_image FROM products;

SELECT 'News:' AS Table_Name;
SELECT id, title, thumbnail FROM news;

-- 5. Đếm số bản ghi đã update
SELECT
    'SUMMARY' AS Info,
    COUNT(CASE WHEN image_url IS NOT NULL THEN 1 END) AS Categories_Updated,
    COUNT(CASE WHEN main_image IS NOT NULL THEN 1 END) AS Products_Updated,
    COUNT(CASE WHEN thumbnail IS NOT NULL THEN 1 END) AS News_Updated
FROM (
    SELECT image_url, NULL as main_image, NULL as thumbnail FROM categories
    UNION ALL
    SELECT NULL, main_image, NULL FROM products
    UNION ALL
    SELECT NULL, NULL, thumbnail FROM news
) AS combined;