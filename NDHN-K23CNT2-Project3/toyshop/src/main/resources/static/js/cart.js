// ============================================
// TOYSTORE CART JAVASCRIPT
// ============================================

document.addEventListener('DOMContentLoaded', function() {
    // Initialize cart functionality
    initCart();

    // Initialize checkout
    initCheckout();

    // Initialize shipping calculator
    initShippingCalculator();

    // Initialize coupon code
    initCouponCode();
});

function initCart() {
    // Quantity controls
    const quantityControls = document.querySelectorAll('.quantity-control');

    quantityControls.forEach(control => {
        const minusBtn = control.querySelector('.quantity-minus');
        const plusBtn = control.querySelector('.quantity-plus');
        const input = control.querySelector('.quantity-input');
        const itemId = input.dataset.itemId;

        if (minusBtn) {
            minusBtn.addEventListener('click', function() {
                let value = parseInt(input.value);
                if (value > 1) {
                    input.value = value - 1;
                    updateCartItem(itemId, input.value);
                }
            });
        }

        if (plusBtn) {
            plusBtn.addEventListener('click', function() {
                let value = parseInt(input.value);
                const max = parseInt(input.dataset.max) || 999;
                if (value < max) {
                    input.value = value + 1;
                    updateCartItem(itemId, input.value);
                }
            });
        }

        input.addEventListener('change', function() {
            let value = parseInt(this.value);
            const min = parseInt(this.dataset.min) || 1;
            const max = parseInt(this.dataset.max) || 999;

            if (value < min) value = min;
            if (value > max) value = max;

            this.value = value;
            updateCartItem(itemId, value);
        });
    });

    // Remove item
    const removeButtons = document.querySelectorAll('.btn-remove-item');
    removeButtons.forEach(button => {
        button.addEventListener('click', function(e) {
            e.preventDefault();
            const itemId = this.dataset.itemId;
            const itemName = this.dataset.itemName;

            removeCartItem(itemId, itemName);
        });
    });

    // Move to wishlist
    const wishlistButtons = document.querySelectorAll('.btn-move-to-wishlist');
    wishlistButtons.forEach(button => {
        button.addEventListener('click', function(e) {
            e.preventDefault();
            const itemId = this.dataset.itemId;

            moveToWishlist(itemId);
        });
    });

    // Save for later
    const saveButtons = document.querySelectorAll('.btn-save-for-later');
    saveButtons.forEach(button => {
        button.addEventListener('click', function(e) {
            e.preventDefault();
            const itemId = this.dataset.itemId;

            saveForLater(itemId);
        });
    });

    // Update cart totals
    updateCartTotals();
}

function updateCartItem(itemId, quantity) {
    const itemRow = document.querySelector(`[data-item-id="${itemId}"]`);
    if (!itemRow) return;

    const priceElement = itemRow.querySelector('.item-price');
    const subtotalElement = itemRow.querySelector('.item-subtotal');

    if (priceElement && subtotalElement) {
        const price = parseFloat(priceElement.dataset.price);
        const subtotal = price * quantity;

        subtotalElement.textContent = formatPrice(subtotal);

        // Update progress
        const progressBar = itemRow.querySelector('.stock-progress');
        const progressText = itemRow.querySelector('.stock-text');
        const maxStock = parseInt(itemRow.dataset.maxStock) || 100;
        const percentage = Math.min((quantity / maxStock) * 100, 100);

        if (progressBar) {
            progressBar.style.width = `${percentage}%`;

            if (percentage > 80) {
                progressBar.style.backgroundColor = '#f56565';
            } else if (percentage > 50) {
                progressBar.style.background = '#ed8936';
            }
        }

        if (progressText) {
            progressText.textContent = `${quantity}/${maxStock}`;
        }

        // Update cart totals
        updateCartTotals();

        // Show notification
        showCartNotification('Đã cập nhật số lượng!', 'success');
    }
}

function removeCartItem(itemId, itemName) {
    const itemRow = document.querySelector(`[data-item-id="${itemId}"]`);

    if (itemRow) {
        // Add fade out animation
        itemRow.style.opacity = '0';
        itemRow.style.transform = 'translateX(-20px)';

        setTimeout(() => {
            itemRow.remove();
            updateCartTotals();
            updateCartCount();

            // Show notification
            showCartNotification(`Đã xóa "${itemName}" khỏi giỏ hàng`, 'info');

            // Check if cart is empty
            if (document.querySelectorAll('.cart-item').length === 0) {
                showEmptyCart();
            }
        }, 300);
    }
}

function moveToWishlist(itemId) {
    // In real app, this would call API
    console.log(`Moving item ${itemId} to wishlist`);

    // Remove from cart
    const itemRow = document.querySelector(`[data-item-id="${itemId}"]`);
    if (itemRow) {
        itemRow.style.opacity = '0';
        setTimeout(() => {
            itemRow.remove();
            updateCartTotals();
            updateCartCount();

            // Show notification
            showCartNotification('Đã chuyển sang danh sách yêu thích!', 'success');
        }, 300);
    }
}

function saveForLater(itemId) {
    // In real app, this would call API
    console.log(`Saving item ${itemId} for later`);

    const itemRow = document.querySelector(`[data-item-id="${itemId}"]`);
    if (itemRow) {
        // Move to saved items section
        const savedSection = document.querySelector('.saved-items');
        if (savedSection) {
            const savedItem = itemRow.cloneNode(true);
            savedItem.classList.add('saved-item');

            // Update buttons
            const moveBackBtn = savedItem.querySelector('.btn-save-for-later');
            if (moveBackBtn) {
                moveBackBtn.textContent = 'Chuyển vào giỏ';
                moveBackBtn.classList.remove('btn-save-for-later');
                moveBackBtn.classList.add('btn-move-to-cart');
                moveBackBtn.addEventListener('click', function() {
                    moveBackToCart(itemId);
                });
            }

            const removeBtn = savedItem.querySelector('.btn-remove-item');
            if (removeBtn) {
                removeBtn.dataset.itemId = `saved_${itemId}`;
            }

            savedSection.appendChild(savedItem);
        }

        // Remove from cart
        itemRow.style.opacity = '0';
        setTimeout(() => {
            itemRow.remove();
            updateCartTotals();
            updateCartCount();

            // Show notification
            showCartNotification('Đã lưu để mua sau!', 'success');
        }, 300);
    }
}

function moveBackToCart(itemId) {
    // Similar to moveToWishlist but reverse
    console.log(`Moving saved item ${itemId} back to cart`);

    const savedItem = document.querySelector(`[data-item-id="saved_${itemId}"]`);
    if (savedItem) {
        savedItem.style.opacity = '0';
        setTimeout(() => {
            savedItem.remove();
            showCartNotification('Đã chuyển vào giỏ hàng!', 'success');
        }, 300);
    }
}

function updateCartTotals() {
    const items = document.querySelectorAll('.cart-item:not(.saved-item)');
    let subtotal = 0;

    items.forEach(item => {
        const priceElement = item.querySelector('.item-price');
        const quantityInput = item.querySelector('.quantity-input');

        if (priceElement && quantityInput) {
            const price = parseFloat(priceElement.dataset.price);
            const quantity = parseInt(quantityInput.value);
            subtotal += price * quantity;
        }
    });

    // Update subtotal
    const subtotalElement = document.querySelector('.cart-subtotal');
    if (subtotalElement) {
        subtotalElement.textContent = formatPrice(subtotal);
    }

    // Calculate shipping
    const shippingCost = calculateShipping(subtotal);
    const shippingElement = document.querySelector('.cart-shipping');
    if (shippingElement) {
        shippingElement.textContent = formatPrice(shippingCost);
    }

    // Calculate discount
    const discount = calculateDiscount(subtotal);
    const discountElement = document.querySelector('.cart-discount');
    if (discountElement) {
        discountElement.textContent = formatPrice(discount);
    }

    // Calculate total
    const total = subtotal + shippingCost - discount;
    const totalElement = document.querySelector('.cart-total');
    if (totalElement) {
        totalElement.textContent = formatPrice(total);
    }

    // Update progress bar for free shipping
    updateFreeShippingProgress(subtotal);
}

function calculateShipping(subtotal) {
    // Free shipping for orders over 500,000 VND
    if (subtotal >= 500000) {
        return 0;
    }

    // Fixed shipping cost
    return 30000;
}

function calculateDiscount(subtotal) {
    // Check for active coupon
    const couponCode = localStorage.getItem('activeCoupon');
    if (!couponCode) return 0;

    // Apply discount based on coupon
    const coupons = {
        'TOYSTORE10': subtotal * 0.1, // 10% off
        'FREESHIP': subtotal >= 200000 ? 30000 : 0, // Free shipping equivalent
        'WELCOME50': Math.min(50000, subtotal * 0.5) // 50% off, max 50,000
    };

    return coupons[couponCode] || 0;
}

function updateFreeShippingProgress(subtotal) {
    const progressBar = document.querySelector('.free-shipping-progress');
    const progressText = document.querySelector('.free-shipping-text');

    if (progressBar && progressText) {
        const freeShippingThreshold = 500000;
        const progress = Math.min((subtotal / freeShippingThreshold) * 100, 100);

        progressBar.style.width = `${progress}%`;

        if (subtotal >= freeShippingThreshold) {
            progressText.textContent = 'Đủ điều kiện miễn phí vận chuyển!';
            progressBar.style.backgroundColor = '#48bb78';
        } else {
            const remaining = freeShippingThreshold - subtotal;
            progressText.textContent = `Còn ${formatPrice(remaining)} nữa để được miễn phí vận chuyển`;

            if (progress > 70) {
                progressBar.style.backgroundColor = '#48bb78';
            } else if (progress > 40) {
                progressBar.style.backgroundColor = '#ed8936';
            } else {
                progressBar.style.backgroundColor = '#f56565';
            }
        }
    }
}

function updateCartCount() {
    const items = document.querySelectorAll('.cart-item:not(.saved-item)');
    let totalCount = 0;

    items.forEach(item => {
        const quantityInput = item.querySelector('.quantity-input');
        if (quantityInput) {
            totalCount += parseInt(quantityInput.value);
        }
    });

    // Update cart count in header
    const cartCountElements = document.querySelectorAll('.cart-count');
    cartCountElements.forEach(element => {
        element.textContent = totalCount;
        element.style.display = totalCount > 0 ? 'flex' : 'none';
    });

    // Update cart count in page
    const cartCountText = document.querySelector('.cart-count-text');
    if (cartCountText) {
        cartCountText.textContent = totalCount;
    }
}

function showEmptyCart() {
    const cartContent = document.querySelector('.cart-content');
    if (cartContent) {
        cartContent.innerHTML = `
            <div class="empty-cart">
                <i class="fas fa-shopping-cart"></i>
                <h3>Giỏ hàng của bạn đang trống</h3>
                <p>Hãy thêm sản phẩm vào giỏ hàng để tiếp tục mua sắm</p>
                <a href="/products" class="btn btn-primary">
                    <i class="fas fa-shopping-bag"></i> Tiếp tục mua sắm
                </a>
            </div>
        `;
    }
}

function showCartNotification(message, type) {
    const notification = document.createElement('div');
    notification.className = `cart-notification cart-notification-${type}`;
    notification.innerHTML = `
        <div class="notification-content">
            <i class="fas fa-${type === 'success' ? 'check-circle' : 'info-circle'}"></i>
            <span>${message}</span>
        </div>
    `;

    const container = document.querySelector('.cart-container') || document.body;
    container.appendChild(notification);

    // Show notification
    setTimeout(() => {
        notification.classList.add('show');
    }, 10);

    // Auto remove
    setTimeout(() => {
        notification.classList.remove('show');
        setTimeout(() => {
            notification.remove();
        }, 300);
    }, 3000);
}

function formatPrice(price) {
    return new Intl.NumberFormat('vi-VN', {
        style: 'currency',
        currency: 'VND'
    }).format(price);
}

// Checkout Functions
function initCheckout() {
    // Address selection
    const addressRadios = document.querySelectorAll('.address-radio');
    addressRadios.forEach(radio => {
        radio.addEventListener('change', function() {
            const addressId = this.value;
            updateSelectedAddress(addressId);
        });
    });

    // Payment method selection
    const paymentRadios = document.querySelectorAll('.payment-radio');
    paymentRadios.forEach(radio => {
        radio.addEventListener('change', function() {
            const methodId = this.value;
            updatePaymentMethod(methodId);
        });
    });

    // Place order button
    const placeOrderBtn = document.querySelector('.btn-place-order');
    if (placeOrderBtn) {
        placeOrderBtn.addEventListener('click', function(e) {
            e.preventDefault();
            placeOrder();
        });
    }

    // Order notes
    const orderNotes = document.querySelector('.order-notes');
    if (orderNotes) {
        orderNotes.addEventListener('input', function() {
            localStorage.setItem('orderNotes', this.value);
        });

        // Load saved notes
        const savedNotes = localStorage.getItem('orderNotes');
        if (savedNotes) {
            orderNotes.value = savedNotes;
        }
    }
}

function updateSelectedAddress(addressId) {
    const addressElement = document.querySelector(`[data-address-id="${addressId}"]`);
    if (addressElement) {
        // Update UI
        document.querySelectorAll('.address-card').forEach(card => {
            card.classList.remove('selected');
        });
        addressElement.classList.add('selected');

        // Save selection
        localStorage.setItem('selectedAddress', addressId);
    }
}

function updatePaymentMethod(methodId) {
    const methodElement = document.querySelector(`[data-method-id="${methodId}"]`);
    if (methodElement) {
        // Update UI
        document.querySelectorAll('.payment-method').forEach(method => {
            method.classList.remove('selected');
        });
        methodElement.classList.add('selected');

        // Save selection
        localStorage.setItem('selectedPaymentMethod', methodId);

        // Show/hide additional fields based on method
        const additionalFields = document.querySelectorAll('.payment-additional');
        additionalFields.forEach(field => {
            field.style.display = 'none';
        });

        const selectedField = document.querySelector(`.payment-${methodId}`);
        if (selectedField) {
            selectedField.style.display = 'block';
        }
    }
}

function placeOrder() {
    // Validate form
    const isValid = validateCheckoutForm();
    if (!isValid) return;

    const placeOrderBtn = document.querySelector('.btn-place-order');
    const originalText = placeOrderBtn.innerHTML;

    // Show loading
    placeOrderBtn.disabled = true;
    placeOrderBtn.innerHTML = '<i class="fas fa-spinner fa-spin"></i> Đang xử lý...';

    // Simulate API call
    setTimeout(() => {
        // Success - redirect to thank you page
        window.location.href = '/checkout/success';
    }, 2000);
}

function validateCheckoutForm() {
    let isValid = true;

    // Check address selected
    const selectedAddress = document.querySelector('.address-radio:checked');
    if (!selectedAddress) {
        showCheckoutError('Vui lòng chọn địa chỉ giao hàng');
        isValid = false;
    }

    // Check payment method selected
    const selectedPayment = document.querySelector('.payment-radio:checked');
    if (!selectedPayment) {
        showCheckoutError('Vui lòng chọn phương thức thanh toán');
        isValid = false;
    }

    // Check terms accepted
    const termsAccepted = document.querySelector('#acceptTerms:checked');
    if (!termsAccepted) {
        showCheckoutError('Vui lòng đồng ý với điều khoản và điều kiện');
        isValid = false;
    }

    return isValid;
}

function showCheckoutError(message) {
    const errorDiv = document.createElement('div');
    errorDiv.className = 'checkout-error';
    errorDiv.innerHTML = `
        <i class="fas fa-exclamation-circle"></i>
        <span>${message}</span>
    `;

    const checkoutForm = document.querySelector('.checkout-form');
    const existingError = checkoutForm.querySelector('.checkout-error');

    if (existingError) {
        existingError.remove();
    }

    checkoutForm.insertBefore(errorDiv, checkoutForm.firstChild);

    // Scroll to error
    errorDiv.scrollIntoView({ behavior: 'smooth', block: 'center' });

    // Auto remove
    setTimeout(() => {
        errorDiv.classList.add('fade-out');
        setTimeout(() => {
            errorDiv.remove();
        }, 300);
    }, 5000);
}

// Shipping Calculator
function initShippingCalculator() {
    const calculateBtn = document.querySelector('.btn-calculate-shipping');
    if (calculateBtn) {
        calculateBtn.addEventListener('click', function() {
            const province = document.querySelector('#shipping-province').value;
            const district = document.querySelector('#shipping-district').value;

            if (!province || !district) {
                showCartNotification('Vui lòng chọn tỉnh/thành và quận/huyện', 'error');
                return;
            }

            calculateShippingCost(province, district);
        });
    }
}

function calculateShippingCost(province, district) {
    // Show loading
    const resultElement = document.querySelector('.shipping-result');
    if (resultElement) {
        resultElement.innerHTML = '<i class="fas fa-spinner fa-spin"></i> Đang tính phí...';
    }

    // Simulate API call
    setTimeout(() => {
        const shippingCost = 30000; // Default cost

        if (resultElement) {
            resultElement.innerHTML = `
                <div class="shipping-estimate">
                    <i class="fas fa-shipping-fast"></i>
                    <div>
                        <strong>Phí vận chuyển ước tính:</strong>
                        <span class="shipping-cost">${formatPrice(shippingCost)}</span>
                    </div>
                </div>
            `;
        }

        // Update cart totals
        updateCartTotals();
    }, 1500);
}

// Coupon Code
function initCouponCode() {
    const applyCouponBtn = document.querySelector('.btn-apply-coupon');
    if (applyCouponBtn) {
        applyCouponBtn.addEventListener('click', function() {
            const couponInput = document.querySelector('.coupon-input');
            const couponCode = couponInput.value.trim().toUpperCase();

            if (!couponCode) {
                showCartNotification('Vui lòng nhập mã giảm giá', 'error');
                return;
            }

            applyCouponCode(couponCode);
        });
    }

    const removeCouponBtn = document.querySelector('.btn-remove-coupon');
    if (removeCouponBtn) {
        removeCouponBtn.addEventListener('click', function() {
            removeCouponCode();
        });
    }
}

function applyCouponCode(couponCode) {
    // Show loading
    const couponResult = document.querySelector('.coupon-result');
    if (couponResult) {
        couponResult.innerHTML = '<i class="fas fa-spinner fa-spin"></i> Đang kiểm tra mã...';
    }

    // Simulate API call
    setTimeout(() => {
        const validCoupons = ['TOYSTORE10', 'FREESHIP', 'WELCOME50'];

        if (validCoupons.includes(couponCode)) {
            localStorage.setItem('activeCoupon', couponCode);

            if (couponResult) {
                couponResult.innerHTML = `
                    <div class="coupon-success">
                        <i class="fas fa-check-circle"></i>
                        <span>Áp dụng mã "${couponCode}" thành công!</span>
                    </div>
                `;
            }

            // Update cart totals
            updateCartTotals();

            // Show applied coupon
            const appliedCoupon = document.querySelector('.applied-coupon');
            if (appliedCoupon) {
                appliedCoupon.innerHTML = `
                    <span>Mã đã áp dụng: <strong>${couponCode}</strong></span>
                    <button class="btn-remove-coupon">
                        <i class="fas fa-times"></i>
                    </button>
                `;
                appliedCoupon.style.display = 'flex';
            }

            showCartNotification('Áp dụng mã giảm giá thành công!', 'success');
        } else {
            if (couponResult) {
                couponResult.innerHTML = `
                    <div class="coupon-error">
                        <i class="fas fa-exclamation-circle"></i>
                        <span>Mã "${couponCode}" không hợp lệ hoặc đã hết hạn</span>
                    </div>
                `;
            }
            showCartNotification('Mã giảm giá không hợp lệ', 'error');
        }
    }, 1000);
}

function removeCouponCode() {
    localStorage.removeItem('activeCoupon');

    const appliedCoupon = document.querySelector('.applied-coupon');
    if (appliedCoupon) {
        appliedCoupon.style.display = 'none';
    }

    const couponResult = document.querySelector('.coupon-result');
    if (couponResult) {
        couponResult.innerHTML = '';
    }

    // Update cart totals
    updateCartTotals();

    showCartNotification('Đã xóa mã giảm giá', 'info');
}