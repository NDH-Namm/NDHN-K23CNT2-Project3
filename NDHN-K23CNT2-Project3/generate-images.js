// File: generate-images.js
// Chạy: node generate-images.js

const fs = require('fs');
const path = require('path');
const { createCanvas } = require('canvas');

console.log('🎨 Bắt đầu tạo ảnh placeholder cho ToyStore...');

// Kiểm tra canvas đã cài đúng chưa
try {
    const canvas = createCanvas(100, 100);
    console.log('✓ Canvas đã sẵn sàng');
} catch (error) {
    console.error('❌ Lỗi canvas:', error.message);
    console.log('Hãy cài đặt lại: npm install canvas');
    process.exit(1);
}

// Tạo thư mục nếu chưa tồn tại
const baseDir = 'src/main/resources/static/images';
const directories = [
    `${baseDir}/banners`,
    `${baseDir}/categories`,
    `${baseDir}/products`,
    `${baseDir}/news`,
    `${baseDir}/icons`
];

directories.forEach(dir => {
    if (!fs.existsSync(dir)) {
        fs.mkdirSync(dir, { recursive: true });
        console.log(`✓ Đã tạo thư mục: ${dir}`);
    } else {
        console.log(`✓ Thư mục đã tồn tại: ${dir}`);
    }
});

// ============================
// 1. TẠO ẢNH BANNERS (1200x400)
// ============================
console.log('\n📢 Đang tạo banners (1200x400)...');

const createBanner = (filename, title, subtitle = '', width = 1200, height = 400) => {
    const canvas = createCanvas(width, height);
    const ctx = canvas.getContext('2d');

    // Gradient background
    const gradient = ctx.createLinearGradient(0, 0, width, height);
    gradient.addColorStop(0, '#667eea');
    gradient.addColorStop(1, '#764ba2');
    ctx.fillStyle = gradient;
    ctx.fillRect(0, 0, width, height);

    // Add decorative circles
    ctx.fillStyle = 'rgba(255, 255, 255, 0.1)';
    ctx.beginPath();
    ctx.arc(width * 0.8, height * 0.2, 60, 0, Math.PI * 2);
    ctx.fill();

    ctx.beginPath();
    ctx.arc(width * 0.2, height * 0.8, 40, 0, Math.PI * 2);
    ctx.fill();

    // Add main title
    ctx.fillStyle = 'white';
    ctx.font = 'bold 48px Arial';
    ctx.textAlign = 'center';
    ctx.textBaseline = 'middle';
    ctx.fillText(title, width / 2, height / 2 - 20);

    // Add subtitle if exists
    if (subtitle) {
        ctx.font = '24px Arial';
        ctx.fillText(subtitle, width / 2, height / 2 + 40);
    }

    // Add toy icon
    ctx.font = '40px Arial';
    ctx.fillText('🎮', width - 100, 80);
    ctx.fillText('🧸', 100, height - 80);

    // Save as JPEG
    const buffer = canvas.toBuffer('image/jpeg', { quality: 0.9 });
    const filepath = `${baseDir}/banners/${filename}`;
    fs.writeFileSync(filepath, buffer);
    console.log(`   ✓ ${filename}`);
};

createBanner('hero-bg.jpg', 'ToyStore', 'Đồ chơi chất lượng cao cho bé');
createBanner('sale-50.jpg', 'GIẢM GIÁ 50%', 'Áp dụng cho tất cả đồ chơi điện tử');
createBanner('new-2024.jpg', 'SẢN PHẨM MỚI 2024', 'Khám phá bộ sưu tập mới nhất');
createBanner('free-shipping.jpg', 'MIỄN PHÍ VẬN CHUYỂN', 'Cho đơn hàng từ 500.000đ');

// ============================
// 2. TẠO ẢNH CATEGORIES (300x200)
// ============================
console.log('\n📁 Đang tạo ảnh categories (300x200)...');

const createCategoryImage = (filename, categoryName, icon, width = 300, height = 200) => {
    const canvas = createCanvas(width, height);
    const ctx = canvas.getContext('2d');

    // Color palette for categories
    const colors = [
        { bg: '#667eea', text: '#ffffff' }, // Electronics - Blue
        { bg: '#48bb78', text: '#ffffff' }, // Educational - Green
        { bg: '#ed8936', text: '#ffffff' }, // Sports - Orange
        { bg: '#4299e1', text: '#ffffff' }, // Building - Light Blue
        { bg: '#9f7aea', text: '#ffffff' }, // Dolls - Purple
        { bg: '#f56565', text: '#ffffff' }, // Creative - Red
        { bg: '#38b2ac', text: '#ffffff' }, // Music - Teal
        { bg: '#ed64a6', text: '#ffffff' }  // Baby - Pink
    ];

    // Select color based on category
    let colorIndex = 0;
    if (categoryName.includes('điện')) colorIndex = 0;
    else if (categoryName.includes('giáo')) colorIndex = 1;
    else if (categoryName.includes('vận')) colorIndex = 2;
    else if (categoryName.includes('lắp')) colorIndex = 3;
    else if (categoryName.includes('búp')) colorIndex = 4;
    else if (categoryName.includes('sáng')) colorIndex = 5;
    else if (categoryName.includes('âm')) colorIndex = 6;
    else colorIndex = 7;

    const color = colors[colorIndex];

    // Background with gradient
    const gradient = ctx.createLinearGradient(0, 0, width, height);
    gradient.addColorStop(0, color.bg);
    gradient.addColorStop(1, darkenColor(color.bg, 20));
    ctx.fillStyle = gradient;
    ctx.fillRect(0, 0, width, height);

    // Add pattern
    ctx.fillStyle = 'rgba(255, 255, 255, 0.1)';
    for (let i = 0; i < 5; i++) {
        ctx.beginPath();
        ctx.arc(
            Math.random() * width,
            Math.random() * height,
            Math.random() * 20 + 10,
            0,
            Math.PI * 2
        );
        ctx.fill();
    }

    // Icon
    ctx.font = 'bold 64px Arial';
    ctx.fillStyle = color.text;
    ctx.textAlign = 'center';
    ctx.textBaseline = 'middle';
    ctx.fillText(icon, width / 2, height / 2 - 20);

    // Category name
    ctx.font = 'bold 18px Arial';
    ctx.fillText(categoryName, width / 2, height / 2 + 40);

    // Product count badge
    const count = Math.floor(Math.random() * 50) + 20;
    ctx.fillStyle = 'rgba(255, 255, 255, 0.2)';
    ctx.fillRect(width - 70, 15, 55, 25);

    ctx.font = 'bold 14px Arial';
    ctx.fillStyle = color.text;
    ctx.fillText(`${count} sản phẩm`, width - 42, 32);

    // Save image
    const buffer = canvas.toBuffer('image/jpeg', { quality: 0.9 });
    const filepath = `${baseDir}/categories/${filename}`;
    fs.writeFileSync(filepath, buffer);
    console.log(`   ✓ ${filename} (${categoryName})`);
};

createCategoryImage('electronics.jpg', 'Đồ chơi điện tử', '🤖');
createCategoryImage('educational.jpg', 'Đồ chơi giáo dục', '🎓');
createCategoryImage('sports.jpg', 'Đồ chơi vận động', '🚴');
createCategoryImage('building.jpg', 'Đồ chơi lắp ráp', '🧱');
createCategoryImage('dolls.jpg', 'Búp bê & Thú bông', '👸');
createCategoryImage('creative.jpg', 'Đồ chơi sáng tạo', '🎨');
createCategoryImage('music.jpg', 'Đồ chơi âm nhạc', '🎵');
createCategoryImage('baby.jpg', 'Đồ chơi bé sơ sinh', '👶');

// ============================
// 3. TẠO ẢNH PRODUCTS (400x300)
// ============================
console.log('\n📦 Đang tạo ảnh products (400x300)...');

const createProductImage = (filename, productName, price, oldPrice = null, width = 400, height = 300) => {
    const canvas = createCanvas(width, height);
    const ctx = canvas.getContext('2d');

    // White background with shadow effect
    ctx.fillStyle = '#ffffff';
    ctx.fillRect(0, 0, width, height);

    // Border
    ctx.strokeStyle = '#e2e8f0';
    ctx.lineWidth = 2;
    ctx.strokeRect(10, 10, width - 20, height - 20);

    // Product representation
    const productIcons = {
        'robot': { icon: '🤖', color: '#667eea' },
        'lego': { icon: '🧱', color: '#ed8936' },
        'bác sĩ': { icon: '👨‍⚕️', color: '#4299e1' },
        'xe đạp': { icon: '🚲', color: '#48bb78' },
        'barbie': { icon: '👸', color: '#9f7aea' },
        'đất nặn': { icon: '🎨', color: '#f56565' },
        'piano': { icon: '🎹', color: '#38b2ac' },
        'nôi': { icon: '👶', color: '#ed64a6' },
        'drone': { icon: '🚁', color: '#4fd1c7' },
        'nhà bếp': { icon: '🍳', color: '#ed8936' }
    };

    let productIcon = '🎁';
    let productColor = '#667eea';

    for (const [key, value] of Object.entries(productIcons)) {
        if (productName.toLowerCase().includes(key)) {
            productIcon = value.icon;
            productColor = value.color;
            break;
        }
    }

    // Draw icon with background circle
    const centerX = width / 2;
    const centerY = height / 2 - 20;

    ctx.fillStyle = lightenColor(productColor, 90);
    ctx.beginPath();
    ctx.arc(centerX, centerY, 80, 0, Math.PI * 2);
    ctx.fill();

    ctx.font = 'bold 72px Arial';
    ctx.textAlign = 'center';
    ctx.textBaseline = 'middle';
    ctx.fillText(productIcon, centerX, centerY);

    // Product name
    ctx.fillStyle = '#2d3748';
    ctx.font = 'bold 18px Arial';

    // Wrap text if too long
    const words = productName.split(' ');
    let lines = [];
    let currentLine = words[0];

    for (let i = 1; i < words.length; i++) {
        const word = words[i];
        const width = ctx.measureText(currentLine + ' ' + word).width;
        if (width < 350) {
            currentLine += ' ' + word;
        } else {
            lines.push(currentLine);
            currentLine = word;
        }
    }
    lines.push(currentLine);

    // Draw product name lines
    const lineHeight = 22;
    const startY = height / 2 + 70;

    lines.forEach((line, index) => {
        ctx.fillText(line, centerX, startY + (index * lineHeight));
    });

    // Price
    ctx.fillStyle = productColor;
    ctx.font = 'bold 24px Arial';
    ctx.fillText(formatPrice(price), centerX, startY + (lines.length * lineHeight) + 20);

    // Old price (strikethrough) if exists
    if (oldPrice) {
        ctx.fillStyle = '#a0aec0';
        ctx.font = '18px Arial';
        ctx.fillText(formatPrice(oldPrice), centerX, startY + (lines.length * lineHeight) + 50);

        // Draw strikethrough line
        const textWidth = ctx.measureText(formatPrice(oldPrice)).width;
        ctx.beginPath();
        ctx.moveTo(centerX - textWidth / 2, startY + (lines.length * lineHeight) + 45);
        ctx.lineTo(centerX + textWidth / 2, startY + (lines.length * lineHeight) + 45);
        ctx.strokeStyle = '#a0aec0';
        ctx.lineWidth = 2;
        ctx.stroke();
    }

    // Save image
    const buffer = canvas.toBuffer('image/jpeg', { quality: 0.95 });
    const filepath = `${baseDir}/products/${filename}`;
    fs.writeFileSync(filepath, buffer);
    console.log(`   ✓ ${filename} (${productName})`);
};

createProductImage('robot-ai.jpg', 'Robot AI Thông Minh', 1990000, 2500000);
createProductImage('lego-city.jpg', 'Lego Thành Phố 1000 Mảnh', 1290000, 1500000);
createProductImage('doctor-set.jpg', 'Bộ Đồ Chơi Bác Sĩ', 350000);
createProductImage('kids-bike.jpg', 'Xe Đạp Trẻ Em 3 Bánh', 999000, 1200000);
createProductImage('barbie-fashion.jpg', 'Búp Bê Barbie Thời Trang', 450000, 550000);
createProductImage('play-doh.jpg', 'Bộ Đất Nặn Sáng Tạo', 299000, 350000);
createProductImage('kids-piano.jpg', 'Đàn Piano Điện Tử Trẻ Em', 750000, 890000);
createProductImage('baby-mobile.jpg', 'Đồ Chơi Treo Nôi Cho Bé', 420000);
createProductImage('drone.jpg', 'Máy Bay Điều Khiển Drone', 2850000, 3200000);
createProductImage('kitchen-set.jpg', 'Bộ Đồ Chơi Nhà Bếp Mini', 550000, 680000);

// ============================
// 4. TẠO ẢNH NEWS (600x400)
// ============================
console.log('\n📰 Đang tạo ảnh news (600x400)...');

const createNewsImage = (filename, title, category, width = 600, height = 400) => {
    const canvas = createCanvas(width, height);
    const ctx = canvas.getContext('2d');

    // Background gradient based on category
    let gradientStart, gradientEnd;
    switch(category) {
        case 'news':
            gradientStart = '#4299e1';
            gradientEnd = '#3182ce';
            break;
        case 'sale':
            gradientStart = '#48bb78';
            gradientEnd = '#38a169';
            break;
        case 'guide':
            gradientStart = '#ed8936';
            gradientEnd = '#dd6b20';
            break;
        case 'review':
            gradientStart = '#9f7aea';
            gradientEnd = '#805ad5';
            break;
        default:
            gradientStart = '#667eea';
            gradientEnd = '#764ba2';
    }

    const gradient = ctx.createLinearGradient(0, 0, width, height);
    gradient.addColorStop(0, gradientStart);
    gradient.addColorStop(1, gradientEnd);
    ctx.fillStyle = gradient;
    ctx.fillRect(0, 0, width, height);

    // Add noise/texture
    ctx.fillStyle = 'rgba(255, 255, 255, 0.05)';
    for (let i = 0; i < 100; i++) {
        ctx.fillRect(
            Math.random() * width,
            Math.random() * height,
            2, 2
        );
    }

    // News icon
    const icons = {
        'news': '📰',
        'sale': '💰',
        'guide': '📝',
        'review': '⭐'
    };

    ctx.font = 'bold 80px Arial';
    ctx.fillStyle = 'rgba(255, 255, 255, 0.9)';
    ctx.textAlign = 'center';
    ctx.textBaseline = 'middle';
    ctx.fillText(icons[category] || '📰', width / 2, height / 2 - 40);

    // Title with word wrap
    ctx.fillStyle = 'white';
    ctx.font = 'bold 28px Arial';

    const words = title.split(' ');
    let lines = [];
    let currentLine = words[0];

    for (let i = 1; i < words.length; i++) {
        const word = words[i];
        const textWidth = ctx.measureText(currentLine + ' ' + word).width;
        if (textWidth < width - 100) {
            currentLine += ' ' + word;
        } else {
            lines.push(currentLine);
            currentLine = word;
        }
    }
    lines.push(currentLine);

    // Draw title lines
    const lineHeight = 35;
    const startY = height / 2 + 30;

    lines.forEach((line, index) => {
        ctx.fillText(line, width / 2, startY + (index * lineHeight));
    });

    // Category badge
    const categoryText = category.toUpperCase();
    const textWidth = ctx.measureText(categoryText).width;

    ctx.fillStyle = 'rgba(255, 255, 255, 0.2)';
    ctx.fillRect(30, 30, textWidth + 40, 40);

    ctx.fillStyle = 'white';
    ctx.font = 'bold 16px Arial';
    ctx.fillText(categoryText, 50, 55);

    // Date
    const date = new Date().toLocaleDateString('vi-VN');
    ctx.font = '14px Arial';
    ctx.fillStyle = 'rgba(255, 255, 255, 0.8)';
    ctx.textAlign = 'right';
    ctx.fillText(date, width - 30, height - 30);

    // Save image
    const buffer = canvas.toBuffer('image/jpeg', { quality: 0.9 });
    const filepath = `${baseDir}/news/${filename}`;
    fs.writeFileSync(filepath, buffer);
    console.log(`   ✓ ${filename} (${title})`);
};

createNewsImage('top10-educational-toys.jpg', 'Top 10 Đồ Chơi Giáo Dục 2024', 'news');
createNewsImage('kids-day-sale.jpg', 'Giảm Giá 30% Ngày Quốc Tế Thiếu Nhi', 'sale');
createNewsImage('toy-cleaning-guide.jpg', 'Hướng Dẫn Vệ Sinh Đồ Chơi Cho Bé', 'guide');
createNewsImage('robot-review.jpg', 'Đánh Giá Robot AI Thông Minh', 'review');

// ============================
// 5. TẠO SVG ICONS
// ============================
console.log('\n🖼️ Đang tạo SVG icons...');

const createSVGIcons = () => {
    const icons = {
        'cart.svg': `<?xml version="1.0" encoding="UTF-8"?>
<svg width="24" height="24" viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
    <path d="M9 22C9.55228 22 10 21.5523 10 21C10 20.4477 9.55228 20 9 20C8.44772 20 8 20.4477 8 21C8 21.5523 8.44772 22 9 22Z" stroke="#667eea" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
    <path d="M20 22C20.5523 22 21 21.5523 21 21C21 20.4477 20.5523 20 20 20C19.4477 20 19 20.4477 19 21C19 21.5523 19.4477 22 20 22Z" stroke="#667eea" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
    <path d="M1 1H5L7.68 14.39C7.77144 14.8504 8.02191 15.264 8.38755 15.5583C8.75318 15.8526 9.2107 16.009 9.68 16H19.4C19.8693 16.009 20.3268 15.8526 20.6925 15.5583C21.0581 15.264 21.3086 14.8504 21.4 14.39L23 6H6" stroke="#667eea" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
</svg>`,

        'user.svg': `<?xml version="1.0" encoding="UTF-8"?>
<svg width="24" height="24" viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
    <path d="M20 21V19C20 17.9391 19.5786 16.9217 18.8284 16.1716C18.0783 15.4214 17.0609 15 16 15H8C6.93913 15 5.92172 15.4214 5.17157 16.1716C4.42143 16.9217 4 17.9391 4 19V21" stroke="#667eea" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
    <path d="M12 11C14.2091 11 16 9.20914 16 7C16 4.79086 14.2091 3 12 3C9.79086 3 8 4.79086 8 7C8 9.20914 9.79086 11 12 11Z" stroke="#667eea" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
</svg>`,

        'search.svg': `<?xml version="1.0" encoding="UTF-8"?>
<svg width="24" height="24" viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
    <circle cx="11" cy="11" r="8" stroke="#667eea" stroke-width="2"/>
    <path d="M21 21L16.65 16.65" stroke="#667eea" stroke-width="2" stroke-linecap="round"/>
</svg>`,

        'logo.svg': `<?xml version="1.0" encoding="UTF-8"?>
<svg width="100" height="100" viewBox="0 0 100 100" xmlns="http://www.w3.org/2000/svg">
    <defs>
        <linearGradient id="gradient" x1="0%" y1="0%" x2="100%" y2="100%">
            <stop offset="0%" style="stop-color:#667eea;stop-opacity:1" />
            <stop offset="100%" style="stop-color:#764ba2;stop-opacity:1" />
        </linearGradient>
    </defs>
    <circle cx="50" cy="50" r="45" fill="url(#gradient)"/>
    <path d="M35 40L50 60L65 40" stroke="white" stroke-width="8" fill="none" stroke-linecap="round"/>
    <circle cx="35" cy="35" r="8" fill="white"/>
    <circle cx="65" cy="35" r="8" fill="white"/>
    <text x="50" y="85" text-anchor="middle" fill="white" font-family="Arial" font-size="14" font-weight="bold">ToyStore</text>
</svg>`
    };

    Object.entries(icons).forEach(([filename, content]) => {
        const filepath = `${baseDir}/icons/${filename}`;
        fs.writeFileSync(filepath, content);
        console.log(`   ✓ ${filename}`);
    });
};

createSVGIcons();

// ============================
// HELPER FUNCTIONS
// ============================
function darkenColor(color, percent) {
    const num = parseInt(color.replace("#", ""), 16);
    const amt = Math.round(2.55 * percent);
    const R = (num >> 16) - amt;
    const G = (num >> 8 & 0x00FF) - amt;
    const B = (num & 0x0000FF) - amt;
    return "#" + (
        0x1000000 +
        (R < 255 ? R < 1 ? 0 : R : 255) * 0x10000 +
        (G < 255 ? G < 1 ? 0 : G : 255) * 0x100 +
        (B < 255 ? B < 1 ? 0 : B : 255)
    ).toString(16).slice(1);
}

function lightenColor(color, percent) {
    const num = parseInt(color.replace("#", ""), 16);
    const amt = Math.round(2.55 * percent);
    const R = (num >> 16) + amt;
    const G = (num >> 8 & 0x00FF) + amt;
    const B = (num & 0x0000FF) + amt;
    return "#" + (
        0x1000000 +
        (R > 255 ? 255 : R) * 0x10000 +
        (G > 255 ? 255 : G) * 0x100 +
        (B > 255 ? 255 : B)
    ).toString(16).slice(1);
}

function formatPrice(price) {
    return new Intl.NumberFormat('vi-VN', {
        style: 'currency',
        currency: 'VND'
    }).format(price);
}

// ============================
// SUMMARY
// ============================
console.log('\n' + '='.repeat(50));
console.log('✅ TẠO ẢNH HOÀN TẤT!');
console.log('='.repeat(50));

// Count files
const countFiles = (dir) => {
    try {
        return fs.readdirSync(dir).length;
    } catch {
        return 0;
    }
};

console.log(`📁 Tổng số ảnh đã tạo:`);
console.log(`   📢 Banners: ${countFiles(`${baseDir}/banners`)} ảnh`);
console.log(`   📁 Categories: ${countFiles(`${baseDir}/categories`)} ảnh`);
console.log(`   📦 Products: ${countFiles(`${baseDir}/products`)} ảnh`);
console.log(`   📰 News: ${countFiles(`${baseDir}/news`)} ảnh`);
console.log(`   🖼️ Icons: ${countFiles(`${baseDir}/icons`)} ảnh`);

console.log('\n📂 Đường dẫn ảnh:');
console.log(`   ${path.resolve(baseDir)}`);
console.log('\n⚠️  Lưu ý: Cần cập nhật database với đường dẫn ảnh mới!');
console.log('='.repeat(50));