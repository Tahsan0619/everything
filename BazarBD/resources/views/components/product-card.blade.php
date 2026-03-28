@props(['product'])

<div class="bg-white rounded-lg shadow-sm border border-gray-100 overflow-hidden group hover:shadow-md transition-shadow duration-200">
    {{-- Image --}}
    <a href="{{ route('products.show', $product->slug) }}" class="block relative overflow-hidden aspect-square">
        <img src="{{ $product->thumbnail ? asset('storage/' . $product->thumbnail) : asset('images/placeholder-product.png') }}"
             alt="{{ $product->name }}"
             class="w-full h-full object-cover group-hover:scale-105 transition-transform duration-300"
             loading="lazy">

        {{-- Badges --}}
        <div class="absolute top-2 left-2 flex flex-col gap-1">
            @if($product->sale_price && $product->sale_price < $product->price)
                <span class="bg-red-500 text-white text-xs font-bold px-2 py-0.5 rounded">
                    -{{ $product->discount_percentage }}%
                </span>
            @endif
            @if($product->created_at->diffInDays(now()) <= 7)
                <span class="bg-green-500 text-white text-xs font-bold px-2 py-0.5 rounded">New</span>
            @endif
            @if($product->isLowStock())
                <span class="bg-orange-500 text-white text-xs font-bold px-2 py-0.5 rounded">Low Stock</span>
            @endif
        </div>

        {{-- Wishlist Button --}}
        @auth
        <button onclick="toggleWishlist({{ $product->id }}, this)" class="absolute top-2 right-2 bg-white/80 backdrop-blur-sm rounded-full p-1.5 opacity-0 group-hover:opacity-100 transition-opacity duration-200 hover:bg-white wishlist-btn"
                data-product-id="{{ $product->id }}">
            <svg class="w-5 h-5 {{ auth()->user()->wishlists()->where('product_id', $product->id)->exists() ? 'text-red-500 fill-red-500' : 'text-gray-400' }}" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4.318 6.318a4.5 4.5 0 000 6.364L12 20.364l7.682-7.682a4.5 4.5 0 00-6.364-6.364L12 7.636l-1.318-1.318a4.5 4.5 0 00-6.364 0z"/>
            </svg>
        </button>
        @endauth

        {{-- Out of Stock Overlay --}}
        @if($product->isOutOfStock())
        <div class="absolute inset-0 bg-black/40 flex items-center justify-center">
            <span class="bg-white text-gray-800 font-semibold text-sm px-4 py-1.5 rounded">Out of Stock</span>
        </div>
        @endif
    </a>

    {{-- Info --}}
    <div class="p-3">
        {{-- Category --}}
        @if($product->category)
        <a href="{{ route('categories.show', $product->category->slug) }}" class="text-xs text-gray-500 hover:text-[var(--division-primary)] transition-colors">
            {{ $product->category->name }}
        </a>
        @endif

        {{-- Title --}}
        <h3 class="mt-1">
            <a href="{{ route('products.show', $product->slug) }}" class="text-sm font-medium text-gray-800 hover:text-[var(--division-primary)] transition-colors line-clamp-2">
                {{ $product->name }}
            </a>
        </h3>

        {{-- Rating --}}
        @if($product->reviews_count > 0)
        <div class="flex items-center gap-1 mt-1.5">
            <x-star-rating :rating="$product->average_rating" />
            <span class="text-xs text-gray-400">({{ $product->reviews_count }})</span>
        </div>
        @endif

        {{-- Price --}}
        <div class="mt-2 flex items-center gap-2">
            <span class="text-lg font-bold text-[var(--division-primary)]">
                ৳{{ number_format($product->effective_price) }}
            </span>
            @if($product->sale_price && $product->sale_price < $product->price)
            <span class="text-sm text-gray-400 line-through">
                ৳{{ number_format($product->price) }}
            </span>
            @endif
        </div>

        {{-- Vendor & District --}}
        @if($product->vendor)
        <div class="mt-2 flex items-center gap-1 text-xs text-gray-500">
            <span>{{ $product->vendor->store_name }}</span>
            @if($product->vendor->is_verified)
            <svg class="w-3.5 h-3.5 text-blue-500" fill="currentColor" viewBox="0 0 20 20"><path fill-rule="evenodd" d="M6.267 3.455a3.066 3.066 0 001.745-.723 3.066 3.066 0 013.976 0 3.066 3.066 0 001.745.723 3.066 3.066 0 012.812 2.812c.051.643.304 1.254.723 1.745a3.066 3.066 0 010 3.976 3.066 3.066 0 00-.723 1.745 3.066 3.066 0 01-2.812 2.812 3.066 3.066 0 00-1.745.723 3.066 3.066 0 01-3.976 0 3.066 3.066 0 00-1.745-.723 3.066 3.066 0 01-2.812-2.812 3.066 3.066 0 00-.723-1.745 3.066 3.066 0 010-3.976 3.066 3.066 0 00.723-1.745 3.066 3.066 0 012.812-2.812zm7.44 5.252a1 1 0 00-1.414-1.414L9 10.586 7.707 9.293a1 1 0 00-1.414 1.414l2 2a1 1 0 001.414 0l4-4z" clip-rule="evenodd"/></svg>
            @endif
        </div>
        @endif

        {{-- Add to Cart --}}
        @if(!$product->isOutOfStock())
        <button onclick="addToCart({{ $product->id }})" class="mt-3 w-full bg-[var(--division-primary)] hover:opacity-90 text-white text-sm font-medium py-2 rounded-lg transition-opacity duration-200">
            Add to Cart
        </button>
        @endif
    </div>
</div>
