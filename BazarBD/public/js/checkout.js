/**
 * BazarBD - Checkout
 * Multi-step form, address cascading, coupon, real-time totals
 */

(function () {
    var currentStep = 1;
    var totalSteps = 3; // 1=Address, 2=Payment, 3=Review

    document.addEventListener('DOMContentLoaded', function () {
        initStepNavigation();
        initAddressCascade();
        initCouponField();
        initPaymentMethodToggle();
    });

    /* ===== Step Navigation ===== */
    function initStepNavigation() {
        showStep(currentStep);

        document.querySelectorAll('[data-checkout-next]').forEach(function (btn) {
            btn.addEventListener('click', function () {
                if (validateStep(currentStep)) {
                    currentStep++;
                    if (currentStep > totalSteps) currentStep = totalSteps;
                    showStep(currentStep);
                }
            });
        });

        document.querySelectorAll('[data-checkout-prev]').forEach(function (btn) {
            btn.addEventListener('click', function () {
                currentStep--;
                if (currentStep < 1) currentStep = 1;
                showStep(currentStep);
            });
        });

        // Step indicators clickable
        document.querySelectorAll('[data-checkout-step]').forEach(function (indicator) {
            indicator.addEventListener('click', function () {
                var target = parseInt(indicator.getAttribute('data-checkout-step'), 10);
                if (target < currentStep) {
                    currentStep = target;
                    showStep(currentStep);
                }
            });
        });
    }

    function showStep(step) {
        for (var i = 1; i <= totalSteps; i++) {
            var panel = document.getElementById('checkout-step-' + i);
            if (panel) {
                panel.classList.toggle('hidden', i !== step);
            }

            var indicator = document.querySelector('[data-checkout-step="' + i + '"]');
            if (indicator) {
                if (i < step) {
                    indicator.classList.add('text-green-600');
                    indicator.classList.remove('text-[var(--division-primary)]', 'text-gray-400');
                } else if (i === step) {
                    indicator.classList.add('text-[var(--division-primary)]');
                    indicator.classList.remove('text-green-600', 'text-gray-400');
                } else {
                    indicator.classList.add('text-gray-400');
                    indicator.classList.remove('text-green-600', 'text-[var(--division-primary)]');
                }
            }
        }

        // When reaching review step, populate summary
        if (step === totalSteps) {
            populateReviewSummary();
        }

        window.scrollTo({ top: 0, behavior: 'smooth' });
    }

    function validateStep(step) {
        var panel = document.getElementById('checkout-step-' + step);
        if (!panel) return true;

        var requiredFields = panel.querySelectorAll('[required]');
        var valid = true;

        requiredFields.forEach(function (field) {
            field.classList.remove('border-red-500');
            if (!field.value.trim()) {
                field.classList.add('border-red-500');
                valid = false;
            }
        });

        if (!valid) {
            window.showToast('Please fill in all required fields.', 'error');
        }

        return valid;
    }

    /* ===== Address Cascade: Division → District ===== */
    function initAddressCascade() {
        var divisionSelect = document.getElementById('checkout-division');
        var districtSelect = document.getElementById('checkout-district');

        if (!divisionSelect || !districtSelect) return;

        divisionSelect.addEventListener('change', async function () {
            var divisionId = divisionSelect.value;
            districtSelect.innerHTML = '<option value="">Loading...</option>';

            if (!divisionId) {
                districtSelect.innerHTML = '<option value="">Select District</option>';
                return;
            }

            try {
                var response = await fetch('/api/districts/' + encodeURIComponent(divisionId));
                var districts = await response.json();

                districtSelect.innerHTML = '<option value="">Select District</option>';
                districts.forEach(function (d) {
                    var opt = document.createElement('option');
                    opt.value = d.id;
                    opt.textContent = d.name;
                    districtSelect.appendChild(opt);
                });
            } catch (err) {
                districtSelect.innerHTML = '<option value="">Failed to load</option>';
            }
        });
    }

    /* ===== Coupon Field ===== */
    function initCouponField() {
        var applyBtn = document.getElementById('apply-coupon-btn');
        var couponInput = document.getElementById('coupon-code');
        var couponMessage = document.getElementById('coupon-message');

        if (!applyBtn || !couponInput) return;

        applyBtn.addEventListener('click', async function () {
            var code = couponInput.value.trim();
            if (!code) {
                window.showToast('Please enter a coupon code.', 'error');
                return;
            }

            applyBtn.disabled = true;
            applyBtn.textContent = 'Applying...';

            try {
                var response = await window.fetchWithCsrf('/checkout/apply-coupon', {
                    method: 'POST',
                    body: JSON.stringify({ coupon_code: code }),
                });

                var data = await response.json();

                if (response.ok && data.valid) {
                    if (couponMessage) {
                        couponMessage.textContent = data.message || 'Coupon applied!';
                        couponMessage.classList.remove('text-red-600', 'hidden');
                        couponMessage.classList.add('text-green-600');
                    }
                    updateOrderTotals(data);
                    window.showToast(data.message || 'Coupon applied!', 'success');
                } else {
                    if (couponMessage) {
                        couponMessage.textContent = data.message || 'Invalid coupon.';
                        couponMessage.classList.remove('text-green-600', 'hidden');
                        couponMessage.classList.add('text-red-600');
                    }
                    window.showToast(data.message || 'Invalid coupon.', 'error');
                }
            } catch (err) {
                window.showToast('Failed to apply coupon.', 'error');
            } finally {
                applyBtn.disabled = false;
                applyBtn.textContent = 'Apply';
            }
        });
    }

    /* ===== Payment Method Toggle ===== */
    function initPaymentMethodToggle() {
        var methods = document.querySelectorAll('[data-payment-method]');
        methods.forEach(function (el) {
            el.addEventListener('click', function () {
                methods.forEach(function (m) {
                    m.classList.remove('ring-2', 'ring-[var(--division-primary)]', 'bg-gray-50');
                });
                el.classList.add('ring-2', 'ring-[var(--division-primary)]', 'bg-gray-50');

                var method = el.getAttribute('data-payment-method');
                var hiddenInput = document.getElementById('selected-payment-method');
                if (hiddenInput) {
                    hiddenInput.value = method;
                }

                // Show/hide method-specific fields
                document.querySelectorAll('[data-payment-fields]').forEach(function (panel) {
                    panel.classList.toggle('hidden', panel.getAttribute('data-payment-fields') !== method);
                });
            });
        });
    }

    /* ===== Order Total Update ===== */
    function updateOrderTotals(data) {
        if (data.discount !== undefined) {
            var discountEl = document.getElementById('checkout-discount');
            if (discountEl) discountEl.textContent = '-৳' + Number(data.discount).toLocaleString();
        }
        if (data.total !== undefined) {
            var totalEl = document.getElementById('checkout-total');
            if (totalEl) totalEl.textContent = '৳' + Number(data.total).toLocaleString();
        }
    }

    /* ===== Review Summary ===== */
    function populateReviewSummary() {
        var fields = ['name', 'phone', 'address', 'checkout-division', 'checkout-district'];
        fields.forEach(function (id) {
            var input = document.getElementById(id);
            var summary = document.getElementById('review-' + id);
            if (input && summary) {
                var val = input.options ? (input.options[input.selectedIndex] ? input.options[input.selectedIndex].text : '') : input.value;
                summary.textContent = val || '—';
            }
        });

        var methodInput = document.getElementById('selected-payment-method');
        var methodSummary = document.getElementById('review-payment-method');
        if (methodInput && methodSummary) {
            var labels = { bkash: 'bKash', nagad: 'Nagad', sslcommerz: 'SSLCommerz', cod: 'Cash on Delivery' };
            methodSummary.textContent = labels[methodInput.value] || methodInput.value;
        }
    }
})();
