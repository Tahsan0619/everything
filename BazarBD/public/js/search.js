/**
 * BazarBD - Search
 * Autocomplete with debounce, search history, clear
 */

(function () {
    var debounceTimer = null;
    var DEBOUNCE_MS = 300;
    var HISTORY_KEY = 'bazarbd_search_history';
    var MAX_HISTORY = 10;

    document.addEventListener('DOMContentLoaded', function () {
        initSearchAutocomplete();
    });

    function initSearchAutocomplete() {
        var input = document.getElementById('search-input');
        var dropdown = document.getElementById('search-dropdown');
        if (!input || !dropdown) return;

        input.addEventListener('input', function () {
            var query = input.value.trim();
            clearTimeout(debounceTimer);

            if (query.length < 2) {
                showHistory(dropdown);
                return;
            }

            debounceTimer = setTimeout(function () {
                fetchSuggestions(query, dropdown);
            }, DEBOUNCE_MS);
        });

        input.addEventListener('focus', function () {
            if (input.value.trim().length < 2) {
                showHistory(dropdown);
            }
        });

        // Close dropdown on outside click
        document.addEventListener('click', function (e) {
            if (!e.target.closest('#search-wrapper')) {
                dropdown.classList.add('hidden');
            }
        });

        // Navigation with keyboard
        input.addEventListener('keydown', function (e) {
            var items = dropdown.querySelectorAll('[data-search-item]');
            var active = dropdown.querySelector('.bg-gray-100');
            var idx = -1;

            items.forEach(function (item, i) {
                if (item === active) idx = i;
            });

            if (e.key === 'ArrowDown') {
                e.preventDefault();
                if (active) active.classList.remove('bg-gray-100');
                idx = (idx + 1) % items.length;
                items[idx].classList.add('bg-gray-100');
            } else if (e.key === 'ArrowUp') {
                e.preventDefault();
                if (active) active.classList.remove('bg-gray-100');
                idx = idx <= 0 ? items.length - 1 : idx - 1;
                items[idx].classList.add('bg-gray-100');
            } else if (e.key === 'Enter') {
                if (active) {
                    e.preventDefault();
                    var href = active.getAttribute('data-href');
                    if (href) {
                        saveToHistory(input.value.trim());
                        window.location.href = href;
                    } else {
                        saveToHistory(input.value.trim());
                        input.closest('form').submit();
                    }
                } else {
                    saveToHistory(input.value.trim());
                }
            } else if (e.key === 'Escape') {
                dropdown.classList.add('hidden');
                input.blur();
            }
        });

        // Clear button
        var clearBtn = document.getElementById('search-clear');
        if (clearBtn) {
            clearBtn.addEventListener('click', function () {
                input.value = '';
                dropdown.classList.add('hidden');
                input.focus();
            });
        }
    }

    async function fetchSuggestions(query, dropdown) {
        try {
            var response = await fetch('/search/autocomplete?q=' + encodeURIComponent(query));
            var data = await response.json();

            dropdown.innerHTML = '';

            if (data.length === 0) {
                dropdown.innerHTML = '<div class="px-4 py-3 text-gray-500 text-sm">No results found</div>';
            } else {
                data.forEach(function (item) {
                    var div = document.createElement('div');
                    div.setAttribute('data-search-item', '');
                    div.setAttribute('data-href', item.url || '/products/' + encodeURIComponent(item.slug));
                    div.className = 'px-4 py-2 cursor-pointer hover:bg-gray-100 flex items-center gap-3 transition-colors';

                    var img = '';
                    if (item.image) {
                        img = '<img src="' + escapeHtml(item.image) + '" class="w-8 h-8 rounded object-cover" alt="">';
                    }

                    var price = item.price ? '<span class="text-sm text-[var(--division-primary)] font-semibold">৳' + Number(item.price).toLocaleString() + '</span>' : '';

                    div.innerHTML = img + '<div class="flex-1 min-w-0"><p class="text-sm text-gray-800 truncate">' + escapeHtml(item.name) + '</p>' + price + '</div>';

                    div.addEventListener('click', function () {
                        saveToHistory(item.name);
                        window.location.href = div.getAttribute('data-href');
                    });

                    dropdown.appendChild(div);
                });
            }

            dropdown.classList.remove('hidden');
        } catch (err) {
            // Silently fail autocomplete
        }
    }

    function showHistory(dropdown) {
        var history = getHistory();
        if (!history.length) {
            dropdown.classList.add('hidden');
            return;
        }

        dropdown.innerHTML = '<div class="px-4 py-2 flex items-center justify-between"><span class="text-xs text-gray-400 uppercase tracking-wide">Recent Searches</span><button id="clear-search-history" class="text-xs text-red-500 hover:underline">Clear</button></div>';

        history.forEach(function (term) {
            var div = document.createElement('div');
            div.setAttribute('data-search-item', '');
            div.className = 'px-4 py-2 cursor-pointer hover:bg-gray-100 flex items-center gap-2 text-sm text-gray-600';
            div.innerHTML = '<svg class="w-4 h-4 text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8v4l3 3m6-3a9 9 0 11-18 0 9 9 0 0118 0z"/></svg>' + escapeHtml(term);

            div.addEventListener('click', function () {
                var input = document.getElementById('search-input');
                if (input) {
                    input.value = term;
                    input.closest('form').submit();
                }
            });
            dropdown.appendChild(div);
        });

        dropdown.classList.remove('hidden');

        var clearHistoryBtn = document.getElementById('clear-search-history');
        if (clearHistoryBtn) {
            clearHistoryBtn.addEventListener('click', function (e) {
                e.stopPropagation();
                localStorage.removeItem(HISTORY_KEY);
                dropdown.classList.add('hidden');
            });
        }
    }

    function getHistory() {
        try {
            return JSON.parse(localStorage.getItem(HISTORY_KEY)) || [];
        } catch (e) {
            return [];
        }
    }

    function saveToHistory(term) {
        if (!term) return;
        var history = getHistory();
        history = history.filter(function (h) { return h.toLowerCase() !== term.toLowerCase(); });
        history.unshift(term);
        if (history.length > MAX_HISTORY) history = history.slice(0, MAX_HISTORY);
        localStorage.setItem(HISTORY_KEY, JSON.stringify(history));
    }

    function escapeHtml(str) {
        var div = document.createElement('div');
        div.appendChild(document.createTextNode(str));
        return div.innerHTML;
    }
})();
