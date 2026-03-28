/**
 * BazarBD - Admin Dashboard
 * Bulk select/action, confirm dialogs, live order feed polling
 */

(function () {
    document.addEventListener('DOMContentLoaded', function () {
        initBulkSelect();
        initConfirmDialogs();
        initLiveOrderFeed();
        initAdminSidebar();
    });

    /* ===== Bulk Select ===== */
    function initBulkSelect() {
        var selectAll = document.getElementById('select-all');
        if (!selectAll) return;

        selectAll.addEventListener('change', function () {
            var checkboxes = document.querySelectorAll('.bulk-select-item');
            checkboxes.forEach(function (cb) {
                cb.checked = selectAll.checked;
            });
            updateBulkActions();
        });

        document.querySelectorAll('.bulk-select-item').forEach(function (cb) {
            cb.addEventListener('change', updateBulkActions);
        });

        var bulkActionBtn = document.getElementById('bulk-action-btn');
        if (bulkActionBtn) {
            bulkActionBtn.addEventListener('click', function () {
                var actionSelect = document.getElementById('bulk-action-select');
                if (!actionSelect || !actionSelect.value) {
                    window.showToast('Please select an action.', 'error');
                    return;
                }

                var selectedIds = getSelectedIds();
                if (selectedIds.length === 0) {
                    window.showToast('No items selected.', 'error');
                    return;
                }

                var action = actionSelect.value;
                var confirmMsg = 'Are you sure you want to ' + action + ' ' + selectedIds.length + ' item(s)?';

                if (confirm(confirmMsg)) {
                    executeBulkAction(action, selectedIds);
                }
            });
        }
    }

    function getSelectedIds() {
        var ids = [];
        document.querySelectorAll('.bulk-select-item:checked').forEach(function (cb) {
            ids.push(cb.value);
        });
        return ids;
    }

    function updateBulkActions() {
        var selected = getSelectedIds();
        var countEl = document.getElementById('selected-count');
        var actionsBar = document.getElementById('bulk-actions-bar');

        if (countEl) countEl.textContent = selected.length;
        if (actionsBar) {
            actionsBar.classList.toggle('hidden', selected.length === 0);
        }
    }

    async function executeBulkAction(action, ids) {
        try {
            var response = await window.fetchWithCsrf('/admin/bulk-action', {
                method: 'POST',
                body: JSON.stringify({ action: action, ids: ids }),
            });

            var data = await response.json();

            if (response.ok) {
                window.showToast(data.message || 'Bulk action completed.', 'success');
                setTimeout(function () { window.location.reload(); }, 500);
            } else {
                window.showToast(data.message || 'Bulk action failed.', 'error');
            }
        } catch (err) {
            window.showToast('Something went wrong.', 'error');
        }
    }

    /* ===== Confirm Dialogs ===== */
    function initConfirmDialogs() {
        document.querySelectorAll('[data-confirm]').forEach(function (el) {
            el.addEventListener('click', function (e) {
                var message = el.getAttribute('data-confirm') || 'Are you sure?';
                if (!confirm(message)) {
                    e.preventDefault();
                    e.stopImmediatePropagation();
                }
            });
        });
    }

    /* ===== Live Order Feed ===== */
    function initLiveOrderFeed() {
        var feedContainer = document.getElementById('live-order-feed');
        if (!feedContainer) return;

        var pollInterval = parseInt(feedContainer.getAttribute('data-poll-interval') || '30000', 10);
        var lastOrderId = feedContainer.getAttribute('data-last-order-id') || '0';

        async function pollOrders() {
            try {
                var response = await fetch('/admin/orders/latest?after=' + encodeURIComponent(lastOrderId));
                var data = await response.json();

                if (data.orders && data.orders.length > 0) {
                    data.orders.forEach(function (order) {
                        var entry = document.createElement('div');
                        entry.className = 'flex items-center justify-between p-3 bg-blue-50 rounded-lg border border-blue-200 animate-pulse-once';

                        entry.innerHTML =
                            '<div>' +
                            '<p class="text-sm font-semibold text-gray-800">Order #' + escapeHtml(order.order_number) + '</p>' +
                            '<p class="text-xs text-gray-500">' + escapeHtml(order.customer_name) + ' &mdash; ৳' + Number(order.total).toLocaleString() + '</p>' +
                            '</div>' +
                            '<a href="/admin/orders/' + encodeURIComponent(order.id) + '" class="text-sm text-blue-600 hover:underline">View</a>';

                        feedContainer.prepend(entry);

                        // Remove oldest if more than 20 entries
                        while (feedContainer.children.length > 20) {
                            feedContainer.removeChild(feedContainer.lastChild);
                        }
                    });

                    lastOrderId = data.orders[0].id;

                    // Update new order count badge
                    var badge = document.getElementById('new-order-badge');
                    if (badge) {
                        var count = parseInt(badge.textContent || '0', 10) + data.orders.length;
                        badge.textContent = count;
                        badge.classList.remove('hidden');
                    }
                }
            } catch (err) {
                // Silently fail
            }

            setTimeout(pollOrders, pollInterval);
        }

        setTimeout(pollOrders, pollInterval);
    }

    /* ===== Admin Sidebar Toggle ===== */
    function initAdminSidebar() {
        var toggle = document.getElementById('admin-sidebar-toggle');
        var sidebar = document.getElementById('admin-sidebar');
        if (!toggle || !sidebar) return;

        toggle.addEventListener('click', function () {
            sidebar.classList.toggle('-translate-x-full');
            sidebar.classList.toggle('translate-x-0');
        });
    }

    function escapeHtml(str) {
        var div = document.createElement('div');
        div.appendChild(document.createTextNode(str));
        return div.innerHTML;
    }
})();
