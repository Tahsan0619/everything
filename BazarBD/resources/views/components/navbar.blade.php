{{-- Main Navbar Component --}}
<nav class="bg-white shadow-sm sticky top-0 z-30 border-b border-gray-100" x-data="{ mobileMenuOpen: false, searchOpen: false }">
    <div class="max-w-7xl mx-auto px-4">
        <div class="flex items-center justify-between h-16">
            {{-- Logo --}}
            <a href="{{ route('home') }}" class="flex items-center gap-2 shrink-0">
                <span class="text-2xl font-extrabold" style="color: var(--division-primary, #F97316);">BazarBD</span>
                <span id="division-badge" class="hidden text-xs bg-orange-100 text-orange-700 px-2 py-0.5 rounded-full font-medium"></span>
            </a>

            {{-- Search Bar (Desktop) --}}
            <div class="hidden md:flex flex-1 max-w-xl mx-8">
                <form action="{{ route('search') }}" method="GET" class="w-full relative">
                    <input
                        type="text"
                        name="q"
                        value="{{ request('q') }}"
                        placeholder="Search products, stores, categories..."
                        class="w-full border border-gray-300 rounded-full pl-4 pr-12 py-2.5 text-sm focus:outline-none focus:ring-2 focus:ring-orange-400 focus:border-transparent"
                        autocomplete="off"
                        id="search-input">
                    <button type="submit" class="absolute right-1 top-1/2 -translate-y-1/2 bg-orange-500 hover:bg-orange-600 text-white rounded-full p-2 transition-colors">
                        <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z"/></svg>
                    </button>
                </form>
            </div>

            {{-- Right Actions --}}
            <div class="flex items-center gap-2 md:gap-4">
                {{-- Mobile Search Toggle --}}
                <button @click="searchOpen = !searchOpen" class="md:hidden text-gray-600 hover:text-orange-600 p-2">
                    <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z"/></svg>
                </button>

                {{-- Wishlist --}}
                @auth
                <a href="{{ route('buyer.wishlist') }}" class="hidden md:flex text-gray-600 hover:text-orange-600 p-2 relative">
                    <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4.318 6.318a4.5 4.5 0 000 6.364L12 20.364l7.682-7.682a4.5 4.5 0 00-6.364-6.364L12 7.636l-1.318-1.318a4.5 4.5 0 00-6.364 0z"/></svg>
                </a>
                @endauth

                {{-- Cart --}}
                <a href="{{ route('cart.index') }}" class="text-gray-600 hover:text-orange-600 p-2 relative">
                    <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M16 11V7a4 4 0 00-8 0v4M5 9h14l1 12H4L5 9z"/></svg>
                    <span id="cart-count" class="absolute -top-1 -right-1 w-5 h-5 bg-orange-500 text-white text-xs rounded-full flex items-center justify-center font-bold hidden">0</span>
                </a>

                {{-- Account --}}
                @auth
                <div class="relative hidden md:block" x-data="{ open: false }">
                    <button @click="open = !open" @click.away="open = false" class="flex items-center gap-2 text-gray-600 hover:text-orange-600 p-2">
                        <div class="w-8 h-8 rounded-full bg-orange-100 flex items-center justify-center text-orange-600 font-bold text-sm">
                            {{ strtoupper(substr(auth()->user()->name, 0, 1)) }}
                        </div>
                        <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 9l-7 7-7-7"/></svg>
                    </button>
                    <div x-show="open" x-cloak x-transition
                         class="absolute right-0 mt-2 w-48 bg-white rounded-lg shadow-lg border border-gray-100 py-2 z-50">
                        <p class="px-4 py-2 text-sm font-semibold text-gray-800 border-b border-gray-100">{{ auth()->user()->name }}</p>
                        @if(auth()->user()->isAdmin())
                            <a href="{{ route('admin.dashboard') }}" class="block px-4 py-2 text-sm text-gray-700 hover:bg-gray-50">Admin Panel</a>
                        @endif
                        @if(auth()->user()->isVendor())
                            <a href="{{ route('vendor.dashboard') }}" class="block px-4 py-2 text-sm text-gray-700 hover:bg-gray-50">Vendor Panel</a>
                        @endif
                        <a href="{{ route('buyer.dashboard') }}" class="block px-4 py-2 text-sm text-gray-700 hover:bg-gray-50">My Dashboard</a>
                        <a href="{{ route('buyer.orders.index') }}" class="block px-4 py-2 text-sm text-gray-700 hover:bg-gray-50">My Orders</a>
                        <a href="{{ route('buyer.settings') }}" class="block px-4 py-2 text-sm text-gray-700 hover:bg-gray-50">Settings</a>
                        <div class="border-t border-gray-100 mt-1 pt-1">
                            <form method="POST" action="{{ route('logout') }}">
                                @csrf
                                <button type="submit" class="block w-full text-left px-4 py-2 text-sm text-red-600 hover:bg-red-50">Logout</button>
                            </form>
                        </div>
                    </div>
                </div>
                @else
                <div class="hidden md:flex items-center gap-2">
                    <a href="{{ route('login') }}" class="text-sm text-gray-700 hover:text-orange-600 px-3 py-2">Login</a>
                    <a href="{{ route('register') }}" class="text-sm bg-orange-500 hover:bg-orange-600 text-white px-4 py-2 rounded-full transition-colors">Register</a>
                </div>
                @endauth

                {{-- Mobile Menu Toggle --}}
                <button @click="mobileMenuOpen = !mobileMenuOpen" class="md:hidden text-gray-600 hover:text-orange-600 p-2">
                    <svg x-show="!mobileMenuOpen" class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 6h16M4 12h16M4 18h16"/></svg>
                    <svg x-show="mobileMenuOpen" x-cloak class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12"/></svg>
                </button>
            </div>
        </div>

        {{-- Mobile Search --}}
        <div x-show="searchOpen" x-cloak x-transition class="md:hidden pb-3">
            <form action="{{ route('search') }}" method="GET" class="relative">
                <input
                    type="text"
                    name="q"
                    value="{{ request('q') }}"
                    placeholder="Search products..."
                    class="w-full border border-gray-300 rounded-full pl-4 pr-12 py-2.5 text-sm focus:outline-none focus:ring-2 focus:ring-orange-400">
                <button type="submit" class="absolute right-1 top-1/2 -translate-y-1/2 bg-orange-500 text-white rounded-full p-2">
                    <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z"/></svg>
                </button>
            </form>
        </div>
    </div>

    {{-- Mobile Menu --}}
    <div x-show="mobileMenuOpen" x-cloak x-transition class="md:hidden bg-white border-t border-gray-100">
        <div class="px-4 py-4 space-y-3">
            @auth
                <a href="{{ route('buyer.dashboard') }}" class="block text-sm text-gray-700 hover:text-orange-600 py-2">My Dashboard</a>
                <a href="{{ route('buyer.orders.index') }}" class="block text-sm text-gray-700 hover:text-orange-600 py-2">My Orders</a>
                <a href="{{ route('buyer.wishlist') }}" class="block text-sm text-gray-700 hover:text-orange-600 py-2">Wishlist</a>
                @if(auth()->user()->isVendor())
                    <a href="{{ route('vendor.dashboard') }}" class="block text-sm text-orange-600 font-semibold py-2">Vendor Panel</a>
                @endif
                @if(auth()->user()->isAdmin())
                    <a href="{{ route('admin.dashboard') }}" class="block text-sm text-red-600 font-semibold py-2">Admin Panel</a>
                @endif
                <form method="POST" action="{{ route('logout') }}" class="pt-2 border-t border-gray-100">
                    @csrf
                    <button type="submit" class="text-sm text-red-600 py-2">Logout</button>
                </form>
            @else
                <a href="{{ route('login') }}" class="block text-sm text-gray-700 hover:text-orange-600 py-2">Login</a>
                <a href="{{ route('register') }}" class="block text-sm bg-orange-500 text-white text-center py-2.5 rounded-lg">Register</a>
            @endauth
        </div>
    </div>
</nav>
