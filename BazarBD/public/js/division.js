/**
 * BazarBD - Division Color System
 * Reads colors from division-strip buttons (data-primary, data-accent from DB),
 * applies CSS custom properties, persists selection in localStorage + cookie.
 * Each division gets its own unique color identity across the entire UI.
 */

(function () {
    'use strict';

    // Fallback color map (used before DOM buttons are available)
    const DIVISION_COLORS = {
        dhaka:      { primary: '#E63946', accent: '#FFD700' },
        chattogram: { primary: '#0077B6', accent: '#00B4D8' },
        rajshahi:   { primary: '#FF6B35', accent: '#4CAF50' },
        khulna:     { primary: '#2D6A4F', accent: '#8B6914' },
        sylhet:     { primary: '#52B788', accent: '#F4A261' },
        barishal:   { primary: '#4895EF', accent: '#CAF0F8' },
        rangpur:    { primary: '#FFBE0B', accent: '#C1440E' },
        mymensingh: { primary: '#40916C', accent: '#E9C46A' },
    };

    const DEFAULT_DIVISION = 'dhaka';
    const STORAGE_KEY = 'bazarbd_division';
    const COOKIE_NAME = 'selected_division';

    function setCookie(name, value, days) {
        const expires = new Date(Date.now() + days * 864e5).toUTCString();
        document.cookie = name + '=' + encodeURIComponent(value) + '; expires=' + expires + '; path=/; SameSite=Lax';
    }

    function getCookie(name) {
        const match = document.cookie.match(new RegExp('(^| )' + name + '=([^;]+)'));
        return match ? decodeURIComponent(match[2]) : null;
    }

    /** Get colors for a slug — prefer button data attrs (DB truth), fallback to map */
    function getColors(slug) {
        const btn = document.querySelector('#division-strip [data-division="' + slug + '"]');
        if (btn && btn.dataset.primary) {
            return { primary: btn.dataset.primary, accent: btn.dataset.accent || btn.dataset.primary };
        }
        return DIVISION_COLORS[slug] || DIVISION_COLORS[DEFAULT_DIVISION];
    }

    /** Apply division colors to :root CSS custom properties */
    function applyDivisionColors(slug) {
        const colors = getColors(slug);
        const root = document.documentElement;
        root.style.setProperty('--division-primary', colors.primary);
        root.style.setProperty('--division-accent', colors.accent);
    }

    /** Highlight the active button with its own division color */
    function updateActiveButtons(activeSlug) {
        document.querySelectorAll('#division-strip [data-division]').forEach(function (btn) {
            const slug = btn.dataset.division;
            if (slug === activeSlug) {
                const colors = getColors(slug);
                btn.style.backgroundColor = colors.primary;
                btn.style.color = '#FFFFFF';
                btn.style.fontWeight = '600';
                btn.style.boxShadow = '0 0 0 2px ' + colors.primary + '55';
            } else {
                btn.style.backgroundColor = '';
                btn.style.color = '';
                btn.style.fontWeight = '';
                btn.style.boxShadow = '';
            }
        });
    }

    /** Set division — persist, apply colors, update UI */
    function setDivision(slug) {
        const normalizedSlug = slug.toLowerCase();
        // Validate slug exists either in map or as a button
        if (!DIVISION_COLORS[normalizedSlug] && !document.querySelector('#division-strip [data-division="' + normalizedSlug + '"]')) {
            return;
        }

        localStorage.setItem(STORAGE_KEY, normalizedSlug);
        setCookie(COOKIE_NAME, normalizedSlug, 365);
        applyDivisionColors(normalizedSlug);
        updateActiveButtons(normalizedSlug);

        // Dispatch event so other components can react
        window.dispatchEvent(new CustomEvent('division-changed', {
            detail: { slug: normalizedSlug, colors: getColors(normalizedSlug) }
        }));
    }

    /** Initialize on DOM ready */
    function init() {
        const savedDivision = localStorage.getItem(STORAGE_KEY) || getCookie(COOKIE_NAME) || DEFAULT_DIVISION;

        applyDivisionColors(savedDivision);
        updateActiveButtons(savedDivision);

        // Bind click handlers
        document.querySelectorAll('#division-strip [data-division]').forEach(function (btn) {
            btn.addEventListener('click', function () {
                setDivision(this.dataset.division);
            });
        });
    }

    // Expose API
    window.BazarBD = window.BazarBD || {};
    window.BazarBD.setDivision = setDivision;
    window.BazarBD.getCurrentDivision = function () {
        return localStorage.getItem(STORAGE_KEY) || DEFAULT_DIVISION;
    };
    window.BazarBD.getDivisionColors = function () {
        const slug = localStorage.getItem(STORAGE_KEY) || DEFAULT_DIVISION;
        return getColors(slug);
    };

    if (document.readyState === 'loading') {
        document.addEventListener('DOMContentLoaded', init);
    } else {
        init();
    }
})();
