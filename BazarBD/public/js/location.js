/**
 * BazarBD - Location Detection
 * Browser geolocation API, nearest district detection, location prompt
 */

(function () {
    var LOCATION_KEY = 'bazarbd_user_location';
    var LOCATION_DISMISSED_KEY = 'bazarbd_location_dismissed';

    document.addEventListener('DOMContentLoaded', function () {
        initLocationPrompt();
        initLocationButtons();
    });

    function initLocationPrompt() {
        // Only show if no division set and not previously dismissed
        var savedDivision = localStorage.getItem('bazarbd_division');
        var dismissed = sessionStorage.getItem(LOCATION_DISMISSED_KEY);

        if (savedDivision || dismissed) return;

        // Show after a short delay to not interrupt page load
        setTimeout(function () {
            var modal = document.getElementById('location-prompt-modal');
            if (modal) {
                modal.classList.remove('hidden');
            }
        }, 2000);
    }

    function initLocationButtons() {
        // "Detect my location" button
        var detectBtn = document.getElementById('detect-location-btn');
        if (detectBtn) {
            detectBtn.addEventListener('click', function () {
                detectLocation(detectBtn);
            });
        }

        // "Dismiss / Choose manually" button
        var dismissBtn = document.getElementById('dismiss-location-btn');
        if (dismissBtn) {
            dismissBtn.addEventListener('click', function () {
                sessionStorage.setItem(LOCATION_DISMISSED_KEY, '1');
                var modal = document.getElementById('location-prompt-modal');
                if (modal) modal.classList.add('hidden');
            });
        }
    }

    async function detectLocation(button) {
        if (!navigator.geolocation) {
            window.showToast('Geolocation is not supported by your browser.', 'error');
            return;
        }

        button.disabled = true;
        var originalText = button.textContent;
        button.textContent = 'Detecting...';

        try {
            var position = await new Promise(function (resolve, reject) {
                navigator.geolocation.getCurrentPosition(resolve, reject, {
                    enableHighAccuracy: false,
                    timeout: 10000,
                    maximumAge: 300000
                });
            });

            var lat = position.coords.latitude;
            var lon = position.coords.longitude;

            var nearest = findNearestDivision(lat, lon);

            if (nearest) {
                localStorage.setItem(LOCATION_KEY, JSON.stringify({
                    lat: lat,
                    lng: lon,
                    division: nearest.slug,
                    detected_at: new Date().toISOString()
                }));

                // Set the division using the division.js API
                if (window.BazarBD && window.BazarBD.setDivision) {
                    window.BazarBD.setDivision(nearest.slug);
                }

                window.showToast('Location detected: ' + nearest.name, 'success');

                var modal = document.getElementById('location-prompt-modal');
                if (modal) modal.classList.add('hidden');
            }
        } catch (err) {
            var message = 'Unable to detect location.';
            if (err.code === 1) message = 'Location permission denied.';
            else if (err.code === 2) message = 'Location unavailable.';
            else if (err.code === 3) message = 'Location request timed out.';

            window.showToast(message, 'error');
        } finally {
            button.disabled = false;
            button.textContent = originalText;
        }
    }

    /* ===== Division Center Coordinates ===== */
    var DIVISION_CENTERS = [
        { slug: 'dhaka', name: 'Dhaka', lat: 23.8103, lon: 90.4125 },
        { slug: 'chattogram', name: 'Chattogram', lat: 22.3569, lon: 91.7832 },
        { slug: 'rajshahi', name: 'Rajshahi', lat: 24.3745, lon: 88.6042 },
        { slug: 'khulna', name: 'Khulna', lat: 22.8456, lon: 89.5403 },
        { slug: 'sylhet', name: 'Sylhet', lat: 24.8949, lon: 91.8687 },
        { slug: 'barishal', name: 'Barishal', lat: 22.701, lon: 90.3535 },
        { slug: 'rangpur', name: 'Rangpur', lat: 25.7439, lon: 89.2752 },
        { slug: 'mymensingh', name: 'Mymensingh', lat: 24.7471, lon: 90.4203 },
    ];

    function findNearestDivision(lat, lon) {
        var minDist = Infinity;
        var nearest = null;

        DIVISION_CENTERS.forEach(function (div) {
            var dist = haversineDistance(lat, lon, div.lat, div.lon);
            if (dist < minDist) {
                minDist = dist;
                nearest = div;
            }
        });

        return nearest;
    }

    function haversineDistance(lat1, lon1, lat2, lon2) {
        var R = 6371; // km
        var dLat = toRad(lat2 - lat1);
        var dLon = toRad(lon2 - lon1);
        var a = Math.sin(dLat / 2) * Math.sin(dLat / 2) +
                Math.cos(toRad(lat1)) * Math.cos(toRad(lat2)) *
                Math.sin(dLon / 2) * Math.sin(dLon / 2);
        var c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return R * c;
    }

    function toRad(deg) {
        return deg * (Math.PI / 180);
    }
})();
