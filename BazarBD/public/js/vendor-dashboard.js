/**
 * BazarBD - Vendor Dashboard
 * Revenue chart (Chart.js), inventory inline edit, flash sale timer
 */

(function () {
    document.addEventListener('DOMContentLoaded', function () {
        initRevenueChart();
        initInlineInventoryEdit();
        initFlashSaleTimers();
    });

    /* ===== Revenue Chart ===== */
    function initRevenueChart() {
        var canvas = document.getElementById('revenue-chart');
        if (!canvas || typeof Chart === 'undefined') return;

        var labels = [];
        var values = [];

        try {
            labels = JSON.parse(canvas.getAttribute('data-labels') || '[]');
            values = JSON.parse(canvas.getAttribute('data-values') || '[]');
        } catch (e) {
            return;
        }

        var ctx = canvas.getContext('2d');
        var primaryColor = getComputedStyle(document.documentElement).getPropertyValue('--division-primary').trim() || '#E63946';

        new Chart(ctx, {
            type: 'line',
            data: {
                labels: labels,
                datasets: [{
                    label: 'Revenue (৳)',
                    data: values,
                    borderColor: primaryColor,
                    backgroundColor: primaryColor + '20',
                    fill: true,
                    tension: 0.4,
                    pointBackgroundColor: primaryColor,
                    pointBorderColor: '#fff',
                    pointBorderWidth: 2,
                    pointRadius: 4,
                }]
            },
            options: {
                responsive: true,
                maintainAspectRatio: false,
                scales: {
                    y: {
                        beginAtZero: true,
                        ticks: {
                            callback: function (value) {
                                return '৳' + value.toLocaleString();
                            }
                        }
                    }
                },
                plugins: {
                    legend: { display: false },
                    tooltip: {
                        callbacks: {
                            label: function (context) {
                                return '৳' + context.parsed.y.toLocaleString();
                            }
                        }
                    }
                }
            }
        });
    }

    /* ===== Inline Inventory Edit ===== */
    function initInlineInventoryEdit() {
        document.querySelectorAll('[data-inventory-edit]').forEach(function (btn) {
            btn.addEventListener('click', function () {
                var row = btn.closest('tr, [data-inventory-row]');
                if (!row) return;

                var display = row.querySelector('[data-stock-display]');
                var input = row.querySelector('[data-stock-input]');
                var saveBtn = row.querySelector('[data-inventory-save]');

                if (display && input) {
                    display.classList.add('hidden');
                    input.classList.remove('hidden');
                    input.focus();
                    btn.classList.add('hidden');
                    if (saveBtn) saveBtn.classList.remove('hidden');
                }
            });
        });

        document.querySelectorAll('[data-inventory-save]').forEach(function (btn) {
            btn.addEventListener('click', async function () {
                var row = btn.closest('tr, [data-inventory-row]');
                if (!row) return;

                var productId = row.getAttribute('data-product-id');
                var input = row.querySelector('[data-stock-input]');
                var display = row.querySelector('[data-stock-display]');
                var editBtn = row.querySelector('[data-inventory-edit]');

                if (!productId || !input) return;

                var newStock = parseInt(input.value, 10);
                if (isNaN(newStock) || newStock < 0) {
                    window.showToast('Please enter a valid stock quantity.', 'error');
                    return;
                }

                btn.disabled = true;
                btn.textContent = 'Saving...';

                try {
                    var response = await window.fetchWithCsrf('/vendor/inventory/' + encodeURIComponent(productId) + '/update-stock', {
                        method: 'PATCH',
                        body: JSON.stringify({ stock: newStock }),
                    });

                    var data = await response.json();

                    if (response.ok) {
                        if (display) {
                            display.textContent = newStock;
                            display.classList.remove('hidden');
                        }
                        input.classList.add('hidden');
                        btn.classList.add('hidden');
                        if (editBtn) editBtn.classList.remove('hidden');
                        window.showToast('Stock updated!', 'success');
                    } else {
                        window.showToast(data.message || 'Failed to update.', 'error');
                    }
                } catch (err) {
                    window.showToast('Something went wrong.', 'error');
                } finally {
                    btn.disabled = false;
                    btn.textContent = 'Save';
                }
            });
        });
    }

    /* ===== Flash Sale Timers ===== */
    function initFlashSaleTimers() {
        document.querySelectorAll('[data-flash-sale-end]').forEach(function (el) {
            var endTime = new Date(el.getAttribute('data-flash-sale-end')).getTime();
            if (isNaN(endTime)) return;

            function tick() {
                var now = Date.now();
                var remaining = endTime - now;

                if (remaining <= 0) {
                    el.textContent = 'Ended';
                    el.classList.add('text-red-500');
                    return;
                }

                var hours = Math.floor(remaining / 3600000);
                var minutes = Math.floor((remaining % 3600000) / 60000);
                var seconds = Math.floor((remaining % 60000) / 1000);

                el.textContent = pad(hours) + ':' + pad(minutes) + ':' + pad(seconds);
                requestAnimationFrame(function () { setTimeout(tick, 1000); });
            }

            tick();
        });
    }

    function pad(n) {
        return n < 10 ? '0' + n : '' + n;
    }
})();
