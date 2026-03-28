@extends('layouts.buyer')

@section('title', 'My Wishlist – BazarBD')

@section('content')
<div class="space-y-6">
    <div class="flex items-center justify-between">
        <h1 class="text-2xl font-bold text-gray-900">My Wishlist</h1>
        @if(isset($wishlists) && $wishlists->count())
        <span class="text-sm text-gray-500">{{ $wishlists->total() ?? $wishlists->count() }} items</span>
        @endif
    </div>

    @if(isset($wishlists) && $wishlists->count())
    <div class="grid grid-cols-2 md:grid-cols-3 lg:grid-cols-4 gap-4">
        @foreach($wishlists as $wishlist)
        @if($wishlist->product)
        <div class="bg-white rounded-xl shadow-sm border overflow-hidden group relative">
            <form method="POST" action="{{ route('wishlist.toggle', $wishlist->product_id) }}" class="absolute top-2 right-2 z-10">
                @csrf
                <button type="submit" class="w-8 h-8 bg-white rounded-full shadow flex items-center justify-center text-red-500 hover:bg-red-50 transition">
                    <svg class="w-5 h-5 fill-current" viewBox="0 0 24 24"><path d="M12 21.35l-1.45-1.32C5.4 15.36 2 12.28 2 8.5 2 5.42 4.42 3 7.5 3c1.74 0 3.41.81 4.5 2.09C13.09 3.81 14.76 3 16.5 3 19.58 3 22 5.42 22 8.5c0 3.78-3.4 6.86-8.55 11.54L12 21.35z"/></svg>
                </button>
            </form>
            <a href="{{ route('products.show', $wishlist->product->slug) }}">
                <div class="h-48 overflow-hidden bg-gray-100">
                    @if($wishlist->product->primaryImage)
                        <img src="{{ asset('storage/' . $wishlist->product->primaryImage->image_path) }}" alt="{{ $wishlist->product->name }}" class="w-full h-full object-cover group-hover:scale-105 transition-transform duration-300">
                    @else
                        <div class="w-full h-full flex items-center justify-center text-4xl">📦</div>
                    @endif
                </div>
            </a>
            <div class="p-3">
                <a href="{{ route('products.show', $wishlist->product->slug) }}" class="font-medium text-gray-800 text-sm line-clamp-2 hover:text-[var(--division-primary)] transition">{{ $wishlist->product->name }}</a>
                <div class="flex items-center gap-2 mt-2">
                    <span class="text-lg font-bold text-[var(--division-primary)]">৳{{ number_format($wishlist->product->sale_price ?? $wishlist->product->price) }}</span>
                    @if($wishlist->product->sale_price && $wishlist->product->sale_price < $wishlist->product->price)
                    <span class="text-xs text-gray-400 line-through">৳{{ number_format($wishlist->product->price) }}</span>
                    @endif
                </div>
                <button onclick="addToCart({{ $wishlist->product->id }})" class="w-full mt-2 bg-[var(--division-primary)] text-white py-2 rounded-lg text-sm hover:opacity-90 transition">
                    Add to Cart
                </button>
            </div>
        </div>
        @endif
        @endforeach
    </div>
    <div class="mt-6">{{ $wishlists->links() }}</div>
    @else
        @include('components.empty-state', ['message' => 'Your wishlist is empty. Browse products and add your favorites!', 'icon' => '❤️'])
        <div class="text-center">
            <a href="{{ route('products.index') }}" class="inline-block bg-[var(--division-primary)] text-white px-6 py-2 rounded-lg hover:opacity-90 transition">Browse Products</a>
        </div>
    @endif
</div>

<script src="{{ asset('js/cart.js') }}"></script>
@endsection
