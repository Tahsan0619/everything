{{-- Mobile Bottom Navigation Bar (visible on small screens only) --}}
<nav class="fixed bottom-0 inset-x-0 z-40 bg-white border-t border-gray-200 md:hidden safe-area-bottom">
    <div class="grid grid-cols-4 h-16">
        {{-- Home --}}
        <a href="{{ route('home') }}" class="flex flex-col items-center justify-center gap-0.5 {{ request()->routeIs('home') ? 'text-[var(--division-primary)]' : 'text-gray-500' }}">
            <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 12l2-2m0 0l7-7 7 7M5 10v10a1 1 0 001 1h3m10-11l2 2m-2-2v10a1 1 0 01-1 1h-3m-6 0a1 1 0 001-1v-4a1 1 0 011-1h2a1 1 0 011 1v4a1 1 0 001 1m-6 0h6"/></svg>
            <span class="text-[10px] font-medium">Home</span>
        </a>

        {{-- Categories --}}
        <a href="{{ route('categories.index') }}" class="flex flex-col items-center justify-center gap-0.5 {{ request()->routeIs('categories.*') ? 'text-[var(--division-primary)]' : 'text-gray-500' }}">
            <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 6a2 2 0 012-2h2a2 2 0 012 2v2a2 2 0 01-2 2H6a2 2 0 01-2-2V6zm10 0a2 2 0 012-2h2a2 2 0 012 2v2a2 2 0 01-2 2h-2a2 2 0 01-2-2V6zM4 16a2 2 0 012-2h2a2 2 0 012 2v2a2 2 0 01-2 2H6a2 2 0 01-2-2v-2zm10 0a2 2 0 012-2h2a2 2 0 012 2v2a2 2 0 01-2 2h-2a2 2 0 01-2-2v-2z"/></svg>
            <span class="text-[10px] font-medium">Categories</span>
        </a>

        {{-- Cart --}}
        <a href="{{ route('cart.index') }}" class="flex flex-col items-center justify-center gap-0.5 relative {{ request()->routeIs('cart.*') ? 'text-[var(--division-primary)]' : 'text-gray-500' }}">
            <div class="relative">
                <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 3h2l.4 2M7 13h10l4-8H5.4M7 13L5.4 5M7 13l-2.293 2.293c-.63.63-.184 1.707.707 1.707H17m0 0a2 2 0 100 4 2 2 0 000-4zm-8 2a2 2 0 100 4 2 2 0 000-4z"/></svg>
                <span id="mobile-cart-count" class="absolute -top-2 -right-2 bg-red-500 text-white text-[9px] font-bold rounded-full h-4 w-4 flex items-center justify-center hidden">0</span>
            </div>
            <span class="text-[10px] font-medium">Cart</span>
        </a>

        {{-- Account --}}
        @auth
            <a href="{{ auth()->user()->isVendor() ? route('vendor.dashboard') : route('buyer.dashboard') }}" class="flex flex-col items-center justify-center gap-0.5 {{ request()->routeIs('buyer.*') || request()->routeIs('vendor.*') ? 'text-[var(--division-primary)]' : 'text-gray-500' }}">
                <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M16 7a4 4 0 11-8 0 4 4 0 018 0zM12 14a7 7 0 00-7 7h14a7 7 0 00-7-7z"/></svg>
                <span class="text-[10px] font-medium">Account</span>
            </a>
        @else
            <a href="{{ route('login') }}" class="flex flex-col items-center justify-center gap-0.5 text-gray-500">
                <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M16 7a4 4 0 11-8 0 4 4 0 018 0zM12 14a7 7 0 00-7 7h14a7 7 0 00-7-7z"/></svg>
                <span class="text-[10px] font-medium">Account</span>
            </a>
        @endauth
    </div>
</nav>
{{-- Spacer so page content doesn't hide behind bottom nav on mobile --}}
<div class="h-16 md:hidden"></div>
