/**
 * BazarBD - Product Page
 * Image gallery, variant selector, quantity, add to cart
 */

(function () {
    document.addEventListener('DOMContentLoaded', function () {
        initImageGallery();
        initVariantSelector();
        initQuantityControls();
    });

    /* ===== Image Gallery ===== */
    function initImageGallery() {
        const mainImage = document.getElementById('main-product-image');
        const thumbnails = document.querySelectorAll('.product-thumbnail');
        if (!mainImage || !thumbnails.length) return;

        thumbnails.forEach(function (thumb) {
            thumb.addEventListener('click', function () {
                mainImage.src = thumb.getAttribute('data-full') || thumb.src;
                mainImage.alt = thumb.alt || 'Product image';

                thumbnails.forEach(function (t) {
                    t.classList.remove('ring-2', 'ring-[var(--division-primary)]');
                });
                thumb.classList.add('ring-2', 'ring-[var(--division-primary)]');
            });
        });

        // Zoom effect on hover
        const zoomContainer = document.getElementById('product-image-container');
        if (zoomContainer && mainImage) {
            zoomContainer.addEventListener('mousemove', function (e) {
                var rect = zoomContainer.getBoundingClientRect();
                var x = ((e.clientX - rect.left) / rect.width) * 100;
                var y = ((e.clientY - rect.top) / rect.height) * 100;
                mainImage.style.transformOrigin = x + '% ' + y + '%';
                mainImage.style.transform = 'scale(1.8)';
            });

            zoomContainer.addEventListener('mouseleave', function () {
                mainImage.style.transform = 'scale(1)';
                mainImage.style.transformOrigin = 'center center';
            });
        }
    }

    /* ===== Variant Selector ===== */
    function initVariantSelector() {
        const variantButtons = document.querySelectorAll('[data-variant]');
        if (!variantButtons.length) return;

        variantButtons.forEach(function (btn) {
            btn.addEventListener('click', function () {
                var groupName = btn.closest('[data-variant-group]');
                if (groupName) {
                    groupName.querySelectorAll('[data-variant]').forEach(function (b) {
                        b.classList.remove('ring-2', 'ring-[var(--division-primary)]', 'bg-gray-100');
                    });
                }
                btn.classList.add('ring-2', 'ring-[var(--division-primary)]', 'bg-gray-100');

                // Update hidden input
                var variantId = btn.getAttribute('data-variant');
                var hiddenInput = document.getElementById('selected-variant');
                if (hiddenInput) {
                    hiddenInput.value = variantId;
                }

                // Update price display if variant has price data
                var price = btn.getAttribute('data-price');
                var stock = btn.getAttribute('data-stock');
                var priceEl = document.getElementById('product-price');
                var stockEl = document.getElementById('product-stock');

                if (priceEl && price) {
                    priceEl.textContent = '৳' + Number(price).toLocaleString();
                }

                if (stockEl && stock !== null) {
                    var qty = parseInt(stock, 10);
                    if (qty > 0) {
                        stockEl.textContent = 'In Stock (' + qty + ')';
                        stockEl.classList.remove('text-red-600');
                        stockEl.classList.add('text-green-600');
                    } else {
                        stockEl.textContent = 'Out of Stock';
                        stockEl.classList.remove('text-green-600');
                        stockEl.classList.add('text-red-600');
                    }
                }
            });
        });
    }

    /* ===== Quantity Controls ===== */
    function initQuantityControls() {
        document.querySelectorAll('[data-quantity-group]').forEach(function (group) {
            var input = group.querySelector('input[type="number"]');
            var decrementBtn = group.querySelector('[data-quantity-decrement]');
            var incrementBtn = group.querySelector('[data-quantity-increment]');

            if (!input) return;

            var minVal = parseInt(input.getAttribute('min') || '1', 10);
            var maxVal = parseInt(input.getAttribute('max') || '999', 10);

            if (decrementBtn) {
                decrementBtn.addEventListener('click', function () {
                    var current = parseInt(input.value, 10) || minVal;
                    if (current > minVal) {
                        input.value = current - 1;
                        input.dispatchEvent(new Event('change'));
                    }
                });
            }

            if (incrementBtn) {
                incrementBtn.addEventListener('click', function () {
                    var current = parseInt(input.value, 10) || minVal;
                    if (current < maxVal) {
                        input.value = current + 1;
                        input.dispatchEvent(new Event('change'));
                    }
                });
            }

            input.addEventListener('change', function () {
                var val = parseInt(input.value, 10);
                if (isNaN(val) || val < minVal) input.value = minVal;
                if (val > maxVal) input.value = maxVal;
            });
        });
    }
})();
