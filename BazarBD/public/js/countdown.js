/**
 * BazarBD - Countdown Timer
 * Flash sale countdown, multiple instances, auto-hide on expiry
 */

(function () {
    document.addEventListener('DOMContentLoaded', function () {
        initCountdowns();
    });

    function initCountdowns() {
        document.querySelectorAll('[data-countdown]').forEach(function (el) {
            var endTime = new Date(el.getAttribute('data-countdown')).getTime();
            if (isNaN(endTime)) {
                el.textContent = 'Invalid date';
                return;
            }

            var daysEl = el.querySelector('[data-cd-days]');
            var hoursEl = el.querySelector('[data-cd-hours]');
            var minutesEl = el.querySelector('[data-cd-minutes]');
            var secondsEl = el.querySelector('[data-cd-seconds]');

            function tick() {
                var now = Date.now();
                var remaining = endTime - now;

                if (remaining <= 0) {
                    // Handle expiry
                    var expiredAction = el.getAttribute('data-countdown-expired') || 'hide';

                    if (expiredAction === 'hide') {
                        var parent = el.closest('[data-countdown-wrapper]') || el;
                        parent.style.transition = 'opacity 0.5s';
                        parent.style.opacity = '0';
                        setTimeout(function () { parent.style.display = 'none'; }, 500);
                    } else if (expiredAction === 'text') {
                        el.innerHTML = '<span class="text-red-600 font-semibold">Expired</span>';
                    } else if (expiredAction === 'reload') {
                        window.location.reload();
                    }
                    return;
                }

                var days = Math.floor(remaining / 86400000);
                var hours = Math.floor((remaining % 86400000) / 3600000);
                var minutes = Math.floor((remaining % 3600000) / 60000);
                var seconds = Math.floor((remaining % 60000) / 1000);

                if (daysEl) daysEl.textContent = pad(days);
                if (hoursEl) hoursEl.textContent = pad(hours);
                if (minutesEl) minutesEl.textContent = pad(minutes);
                if (secondsEl) secondsEl.textContent = pad(seconds);

                // Fallback if no sub-elements
                if (!daysEl && !hoursEl && !minutesEl && !secondsEl) {
                    var parts = [];
                    if (days > 0) parts.push(days + 'd');
                    parts.push(pad(hours) + ':' + pad(minutes) + ':' + pad(seconds));
                    el.textContent = parts.join(' ');
                }

                // Urgency styling when < 1 hour
                if (remaining < 3600000) {
                    el.classList.add('text-red-600', 'animate-pulse');
                }

                requestAnimationFrame(function () { setTimeout(tick, 1000); });
            }

            tick();
        });
    }

    function pad(n) {
        return n < 10 ? '0' + n : '' + n;
    }

    // Expose for re-initialization (SPA-like page transitions)
    window.BazarBD = window.BazarBD || {};
    window.BazarBD.initCountdowns = initCountdowns;
})();
