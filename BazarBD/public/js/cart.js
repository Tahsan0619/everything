/**
 * BazarBD - Cart Management
 * addToCart(), removeFromCart(), updateQuantity(), cart count badge, toast notifications
 */

(function () {
    function updateCartBadge(count) {
        const badges = document.querySelectorAll('#cart-count, #mobile-cart-count');
        badges.forEach(function (badge) {
            if (count > 0) {
                badge.textContent = count > 99 ? '99+' : count;
                badge.classList.remove('hidden');
            } else {
                badge.classList.add('hidden');
            }
        });
    }

    window.addToCart = async function (productId, quantity = 1, variantId = null) {
        try {
            const response = await window.fetchWithCsrf('/cart/add', {
                method: 'POST',
                body: JSON.stringify({
                    product_id: productId,
                    quantity: quantity,
                    variant_id: variantId,
                }),
            });

            const data = await response.json();

            if (response.ok) {
                updateCartBadge(data.cart_count);
                window.showToast(data.message || 'Added to cart!', 'success');
            } else {
                window.showToast(data.message || 'Failed to add to cart.', 'error');
            }
        } catch (err) {
            window.showToast('Something went wrong. Please try again.', 'error');
        }
    };

    window.removeFromCart = async function (cartId, element) {
        try {
            const response = await window.fetchWithCsrf('/cart/' + cartId, {
                method: 'DELETE',
            });

            const data = await response.json();

            if (response.ok) {
                updateCartBadge(data.cart_count);
                if (element) {
                    const row = element.closest('.cart-item');
                    if (row) {
                        row.style.transition = 'opacity 0.3s, transform 0.3s';
                        row.style.opacity = '0';
                        row.style.transform = 'translateX(20px)';
                        setTimeout(function () { row.remove(); updateCartTotal(); }, 300);
                    }
                }
                window.showToast(data.message || 'Removed from cart.', 'success');
            } else {
                window.showToast(data.message || 'Failed to remove item.', 'error');
            }
        } catch (err) {
            window.showToast('Something went wrong.', 'error');
        }
    };

    window.updateQuantity = async function (cartId, quantity, element) {
        if (quantity < 1) return;

        try {
            const response = await window.fetchWithCsrf('/cart/' + cartId, {
                method: 'PATCH',
                body: JSON.stringify({ quantity: quantity }),
            });

            const data = await response.json();

            if (response.ok) {
                // Update item total
                if (element) {
                    const row = element.closest('.cart-item');
                    if (row) {
                        const itemTotal = row.querySelector('.item-total');
                        if (itemTotal) {
                            itemTotal.textContent = '৳' + Number(data.item_total).toLocaleString();
                        }
                    }
                }
                updateCartTotal();
            } else {
                window.showToast(data.message || 'Failed to update.', 'error');
            }
        } catch (err) {
            window.showToast('Something went wrong.', 'error');
        }
    };

    function updateCartTotal() {
        const items = document.querySelectorAll('.cart-item');
        let total = 0;
        items.forEach(function (item) {
            const itemTotal = item.querySelector('.item-total');
            if (itemTotal) {
                const value = itemTotal.textContent.replace(/[৳,\s]/g, '');
                total += parseFloat(value) || 0;
            }
        });

        const totalEl = document.getElementById('cart-total');
        if (totalEl) {
            totalEl.textContent = '৳' + total.toLocaleString();
        }

        const subtotalEl = document.getElementById('cart-subtotal');
        if (subtotalEl) {
            subtotalEl.textContent = '৳' + total.toLocaleString();
        }
    }
})();
