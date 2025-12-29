// ============================================
// TOYSTORE MAIN JAVASCRIPT
// ============================================

document.addEventListener('DOMContentLoaded', function() {
    // Mobile Navigation Toggle
    const mobileMenuBtn = document.querySelector('.mobile-menu-btn');
    const mainNav = document.querySelector('.main-nav');

    if (mobileMenuBtn) {
        mobileMenuBtn.addEventListener('click', function() {
            mainNav.classList.toggle('active');
            this.classList.toggle('active');
        });
    }

    // Search Functionality
    const searchForm = document.querySelector('.search-box');
    if (searchForm) {
        searchForm.addEventListener('submit', function(e) {
            e.preventDefault();
            const searchInput = this.querySelector('input');
            const searchTerm = searchInput.value.trim();

            if (searchTerm) {
                // In real app, this would redirect to search results
                window.location.href = `/products?search=${encodeURIComponent(searchTerm)}`;
            }
        });
    }

    // Add to Cart Animation
    const addToCartButtons = document.querySelectorAll('.btn-add-cart');
    addToCartButtons.forEach(button => {
        button.addEventListener('click', function(e) {
            e.preventDefault();

            const productId = this.dataset.productId;
            const productName = this.dataset.productName;

            // Add animation
            this.classList.add('adding');
            this.innerHTML = '<i class="fas fa-spinner fa-spin"></i> Thêm vào giỏ...';

            // Simulate API call
            setTimeout(() => {
                updateCartCount();
                showNotification('success', `Đã thêm "${productName}" vào giỏ hàng!`);

                // Reset button
                this.classList.remove('adding');
                this.innerHTML = '<i class="fas fa-cart-plus"></i> Thêm vào giỏ';
            }, 1000);
        });
    });

    // Product Quick View
    const quickViewButtons = document.querySelectorAll('.btn-quick-view');
    quickViewButtons.forEach(button => {
        button.addEventListener('click', function(e) {
            e.preventDefault();
            const productId = this.dataset.productId;

            // Load product details via AJAX
            fetch(`/api/products/${productId}`)
                .then(response => response.json())
                .then(product => {
                    showQuickViewModal(product);
                })
                .catch(error => {
                    console.error('Error loading product:', error);
                    showNotification('error', 'Không thể tải thông tin sản phẩm');
                });
        });
    });

    // Category Filter
    const categoryFilters = document.querySelectorAll('.category-filter');
    if (categoryFilters.length > 0) {
        categoryFilters.forEach(filter => {
            filter.addEventListener('click', function(e) {
                e.preventDefault();
                const categoryId = this.dataset.categoryId;

                // Update active state
                categoryFilters.forEach(f => f.classList.remove('active'));
                this.classList.add('active');

                // Filter products
                filterProductsByCategory(categoryId);
            });
        });
    }

    // Price Range Filter
    const priceRange = document.getElementById('price-range');
    if (priceRange) {
        const priceOutput = document.getElementById('price-output');

        priceRange.addEventListener('input', function() {
            const value = this.value;
            priceOutput.textContent = formatPrice(value);
        });

        priceRange.addEventListener('change', function() {
            filterProductsByPrice(this.value);
        });
    }

    // Wishlist Toggle
    const wishlistButtons = document.querySelectorAll('.wishlist-btn');
    wishlistButtons.forEach(button => {
        button.addEventListener('click', function(e) {
            e.preventDefault();
            const productId = this.dataset.productId;
            const isActive = this.classList.contains('active');

            toggleWishlist(productId, !isActive, this);
        });
    });

    // Quantity Input
    const quantityInputs = document.querySelectorAll('.quantity-input');
    quantityInputs.forEach(input => {
        const minusBtn = input.parentElement.querySelector('.quantity-minus');
        const plusBtn = input.parentElement.querySelector('.quantity-plus');

        if (minusBtn) {
            minusBtn.addEventListener('click', function() {
                let value = parseInt(input.value);
                if (value > 1) {
                    input.value = value - 1;
                    input.dispatchEvent(new Event('change'));
                }
            });
        }

        if (plusBtn) {
            plusBtn.addEventListener('click', function() {
                let value = parseInt(input.value);
                input.value = value + 1;
                input.dispatchEvent(new Event('change'));
            });
        }
    });

    // Initialize functions
    updateCartCount();
    initImageZoom();
});

// Helper Functions
function updateCartCount() {
    // In real app, this would fetch from API
    const cartCount = document.querySelector('.cart-count');
    if (cartCount) {
        // Simulate random cart count for demo
        const randomCount = Math.floor(Math.random() * 5) + 1;
        cartCount.textContent = randomCount;
        cartCount.style.display = randomCount > 0 ? 'flex' : 'none';
    }
}

function showNotification(type, message) {
    // Create notification element
    const notification = document.createElement('div');
    notification.className = `notification notification-${type}`;
    notification.innerHTML = `
        <div class="notification-content">
            <i class="fas fa-${type === 'success' ? 'check-circle' : 'exclamation-circle'}"></i>
            <span>${message}</span>
        </div>
        <button class="notification-close">
            <i class="fas fa-times"></i>
        </button>
    `;

    // Add to page
    document.body.appendChild(notification);

    // Animate in
    setTimeout(() => {
        notification.classList.add('show');
    }, 10);

    // Close button
    const closeBtn = notification.querySelector('.notification-close');
    closeBtn.addEventListener('click', () => {
        notification.classList.remove('show');
        setTimeout(() => {
            notification.remove();
        }, 300);
    });

    // Auto remove
    setTimeout(() => {
        if (notification.parentNode) {
            notification.classList.remove('show');
            setTimeout(() => {
                if (notification.parentNode) {
                    notification.remove();
                }
            }, 300);
        }
    }, 5000);
}

function formatPrice(price) {
    return new Intl.NumberFormat('vi-VN', {
        style: 'currency',
        currency: 'VND'
    }).format(price);
}

function filterProductsByCategory(categoryId) {
    const products = document.querySelectorAll('.product-card');

    products.forEach(product => {
        const productCategory = product.dataset.categoryId;

        if (categoryId === 'all' || productCategory === categoryId) {
            product.style.display = 'block';
            setTimeout(() => {
                product.style.opacity = '1';
                product.style.transform = 'translateY(0)';
            }, 10);
        } else {
            product.style.opacity = '0';
            product.style.transform = 'translateY(20px)';
            setTimeout(() => {
                product.style.display = 'none';
            }, 300);
        }
    });
}

function filterProductsByPrice(maxPrice) {
    const products = document.querySelectorAll('.product-card');

    products.forEach(product => {
        const productPrice = parseFloat(product.dataset.price);

        if (productPrice <= maxPrice) {
            product.style.display = 'block';
            setTimeout(() => {
                product.style.opacity = '1';
                product.style.transform = 'translateY(0)';
            }, 10);
        } else {
            product.style.opacity = '0';
            product.style.transform = 'translateY(20px)';
            setTimeout(() => {
                product.style.display = 'none';
            }, 300);
        }
    });
}

function toggleWishlist(productId, add, button) {
    // Simulate API call
    setTimeout(() => {
        if (add) {
            button.classList.add('active');
            button.innerHTML = '<i class="fas fa-heart"></i>';
            showNotification('success', 'Đã thêm vào danh sách yêu thích');
        } else {
            button.classList.remove('active');
            button.innerHTML = '<i class="far fa-heart"></i>';
            showNotification('info', 'Đã xóa khỏi danh sách yêu thích');
        }
    }, 500);
}

function initImageZoom() {
    const productImages = document.querySelectorAll('.product-image');

    productImages.forEach(image => {
        image.addEventListener('mouseenter', function() {
            const img = this.querySelector('img');
            if (img) {
                img.style.transform = 'scale(1.1)';
            }
        });

        image.addEventListener('mouseleave', function() {
            const img = this.querySelector('img');
            if (img) {
                img.style.transform = 'scale(1)';
            }
        });
    });
}

// Cart Functions
function updateCartItemQuantity(itemId, quantity) {
    // In real app, this would call API
    console.log(`Updating item ${itemId} to quantity ${quantity}`);

    // Update UI
    const subtotalElement = document.querySelector(`[data-item-id="${itemId}"] .item-subtotal`);
    const priceElement = document.querySelector(`[data-item-id="${itemId}"] .item-price`);

    if (subtotalElement && priceElement) {
        const price = parseFloat(priceElement.dataset.price);
        const subtotal = price * quantity;
        subtotalElement.textContent = formatPrice(subtotal);
    }

    updateCartTotal();
}

function updateCartTotal() {
    const items = document.querySelectorAll('.cart-item');
    let total = 0;

    items.forEach(item => {
        const price = parseFloat(item.querySelector('.item-price').dataset.price);
        const quantity = parseInt(item.querySelector('.quantity-input').value);
        total += price * quantity;
    });

    const totalElement = document.querySelector('.cart-total');
    if (totalElement) {
        totalElement.textContent = formatPrice(total);
    }
}

// Product Quick View Modal
function showQuickViewModal(product) {
    // Create modal HTML
    const modalHTML = `
        <div class="quick-view-modal">
            <div class="modal-overlay"></div>
            <div class="modal-content">
                <button class="modal-close">
                    <i class="fas fa-times"></i>
                </button>
                <div class="modal-body">
                    <div class="product-images">
                        <img src="${product.image}" alt="${product.name}">
                    </div>
                    <div class="product-info">
                        <h2>${product.name}</h2>
                        <div class="product-price">
                            <span class="current-price">${formatPrice(product.price)}</span>
                            ${product.discountPrice ? `<span class="original-price">${formatPrice(product.discountPrice)}</span>` : ''}
                        </div>
                        <div class="product-description">
                            ${product.description}
                        </div>
                        <div class="product-meta">
                            <div class="meta-item">
                                <i class="fas fa-box"></i>
                                <span>Còn hàng: ${product.quantity}</span>
                            </div>
                            <div class="meta-item">
                                <i class="fas fa-star"></i>
                                <span>Đánh giá: ${product.rating}/5</span>
                            </div>
                        </div>
                        <div class="product-actions">
                            <div class="quantity-control">
                                <button class="quantity-minus">-</button>
                                <input type="number" class="quantity-input" value="1" min="1" max="${product.quantity}">
                                <button class="quantity-plus">+</button>
                            </div>
                            <button class="btn-add-cart" data-product-id="${product.id}" data-product-name="${product.name}">
                                <i class="fas fa-cart-plus"></i> Thêm vào giỏ
                            </button>
                            <button class="btn-buy-now">
                                <i class="fas fa-bolt"></i> Mua ngay
                            </button>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    `;

    // Add to page
    document.body.insertAdjacentHTML('beforeend', modalHTML);

    // Add event listeners
    const modal = document.querySelector('.quick-view-modal');
    const closeBtn = modal.querySelector('.modal-close');
    const overlay = modal.querySelector('.modal-overlay');

    // Show modal
    setTimeout(() => {
        modal.classList.add('active');
    }, 10);

    // Close modal
    function closeModal() {
        modal.classList.remove('active');
        setTimeout(() => {
            modal.remove();
        }, 300);
    }

    closeBtn.addEventListener('click', closeModal);
    overlay.addEventListener('click', closeModal);

    // Add to cart in modal
    const addToCartBtn = modal.querySelector('.btn-add-cart');
    addToCartBtn.addEventListener('click', function() {
        // Reuse existing add to cart functionality
        const event = new Event('click');
        this.dispatchEvent(event);
    });
}

// Form Validation
function validateForm(form) {
    let isValid = true;
    const inputs = form.querySelectorAll('[required]');

    inputs.forEach(input => {
        if (!input.value.trim()) {
            showInputError(input, 'Vui lòng điền thông tin này');
            isValid = false;
        } else {
            clearInputError(input);
        }

        // Email validation
        if (input.type === 'email') {
            const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
            if (!emailRegex.test(input.value)) {
                showInputError(input, 'Email không hợp lệ');
                isValid = false;
            }
        }

        // Phone validation
        if (input.type === 'tel') {
            const phoneRegex = /^(0[0-9]{9,10})$/;
            if (!phoneRegex.test(input.value)) {
                showInputError(input, 'Số điện thoại không hợp lệ');
                isValid = false;
            }
        }
    });

    return isValid;
}

function showInputError(input, message) {
    const formGroup = input.closest('.form-group');
    if (formGroup) {
        formGroup.classList.add('error');

        let errorElement = formGroup.querySelector('.error-message');
        if (!errorElement) {
            errorElement = document.createElement('div');
            errorElement.className = 'error-message';
            formGroup.appendChild(errorElement);
        }
        errorElement.textContent = message;
    }
}

function clearInputError(input) {
    const formGroup = input.closest('.form-group');
    if (formGroup) {
        formGroup.classList.remove('error');

        const errorElement = formGroup.querySelector('.error-message');
        if (errorElement) {
            errorElement.remove();
        }
    }
}

// Lazy Loading Images
if ('IntersectionObserver' in window) {
    const imageObserver = new IntersectionObserver((entries, observer) => {
        entries.forEach(entry => {
            if (entry.isIntersecting) {
                const img = entry.target;
                img.src = img.dataset.src;
                img.classList.add('loaded');
                observer.unobserve(img);
            }
        });
    });

    document.querySelectorAll('img[data-src]').forEach(img => {
        imageObserver.observe(img);
    });
}