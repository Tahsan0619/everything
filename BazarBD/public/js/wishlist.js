/**
 * BazarBD - Wishlist Management
 * toggleWishlist() via AJAX, heart icon animation, guest redirect
 */

(function () {
    function updateWishlistBadge(count) {
        const badges = document.querySelectorAll('#wishlist-count');
        badges.forEach(function (badge) {
            if (count > 0) {
                badge.textContent = count > 99 ? '99+' : count;
                badge.classList.remove('hidden');
            } else {
                badge.classList.add('hidden');
            }
        });
    }

    window.toggleWishlist = async function (productId, button) {
        // Check if user is logged in (set via meta tag)
        const authMeta = document.querySelector('meta[name="authenticated"]');
        if (!authMeta || authMeta.content !== '1') {
            window.showToast('Please login to add to wishlist.', 'info');
            setTimeout(function () {
                window.location.href = '/login?redirect=' + encodeURIComponent(window.location.pathname);
            }, 1000);
            return;
        }

        try {
            const response = await window.fetchWithCsrf('/wishlist/toggle', {
                method: 'POST',
                body: JSON.stringify({ product_id: productId }),
            });

            const data = await response.json();

            if (response.ok) {
                updateWishlistBadge(data.wishlist_count);

                // Toggle heart icon state
                if (button) {
                    const icon = button.querySelector('svg, i');
                    if (data.added) {
                        button.classList.add('text-red-500');
                        button.classList.remove('text-gray-400');
                        if (icon) {
                            icon.setAttribute('fill', 'currentColor');
                        }
                        animateHeart(button);
                    } else {
                        button.classList.remove('text-red-500');
                        button.classList.add('text-gray-400');
                        if (icon) {
                            icon.setAttribute('fill', 'none');
                        }
                    }
                }

                window.showToast(data.message || (data.added ? 'Added to wishlist!' : 'Removed from wishlist.'), 'success');
            } else {
                window.showToast(data.message || 'Failed to update wishlist.', 'error');
            }
        } catch (err) {
            window.showToast('Something went wrong.', 'error');
        }
    };

    function animateHeart(button) {
        button.style.transform = 'scale(1.3)';
        button.style.transition = 'transform 0.15s ease-out';
        setTimeout(function () {
            button.style.transform = 'scale(1)';
        }, 150);
    }

    // Initialize page-level wishlist buttons
    document.addEventListener('DOMContentLoaded', function () {
        document.querySelectorAll('[data-wishlist]').forEach(function (btn) {
            btn.addEventListener('click', function (e) {
                e.preventDefault();
                e.stopPropagation();
                var productId = btn.getAttribute('data-wishlist');
                window.toggleWishlist(productId, btn);
            });
        });
    });
})();
