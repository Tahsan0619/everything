@extends('layouts.app')

@section('title', 'Home – BazarBD')

@section('content')
<!-- Hero Banner -->
<section class="relative bg-gradient-to-r from-[var(--division-primary)] to-[var(--division-accent)] text-white">
    <div class="max-w-7xl mx-auto px-4 py-16 sm:py-24">
        <div class="grid md:grid-cols-2 gap-8 items-center">
            <div>
                <h1 class="text-4xl sm:text-5xl font-bold mb-4">Shop Local, Shop Smart</h1>
                <p class="text-lg opacity-90 mb-8">Discover products from trusted vendors across all 8 divisions of Bangladesh.</p>
                <div class="flex flex-wrap gap-4">
                    <a href="{{ route('products.index') }}" class="bg-white text-[var(--division-primary)] px-6 py-3 rounded-lg font-semibold hover:bg-gray-100 transition">
                        Browse Products
                    </a>
                    <a href="{{ route('become-vendor') }}" class="border-2 border-white px-6 py-3 rounded-lg font-semibold hover:bg-white hover:text-[var(--division-primary)] transition">
                        Become a Vendor
                    </a>
                </div>
            </div>
            <div class="hidden md:block">
                @if(isset($heroBanner) && $heroBanner)
                    <img src="{{ asset('storage/' . $heroBanner->image) }}" alt="{{ $heroBanner->title }}" class="rounded-xl shadow-2xl">
                @else
                    <div class="w-full h-64 bg-white/10 rounded-xl flex items-center justify-center">
                        <span class="text-6xl">🛍️</span>
                    </div>
                @endif
            </div>
        </div>
    </div>
</section>

<!-- Featured Banners Carousel -->
@if(isset($banners) && $banners->count())
<section class="max-w-7xl mx-auto px-4 -mt-8 relative z-10">
    <div class="flex gap-4 overflow-x-auto snap-x snap-mandatory pb-4 scrollbar-hide">
        @foreach($banners as $banner)
        <a href="{{ $banner->link }}" class="flex-none w-80 snap-center">
            <img src="{{ asset('storage/' . $banner->image) }}" alt="{{ $banner->title }}" class="rounded-xl shadow-lg w-full h-40 object-cover hover:scale-105 transition-transform">
        </a>
        @endforeach
    </div>
</section>
@endif

<!-- Businesses Near You -->
@if(isset($nearbyVendors) && $nearbyVendors->count())
<section class="max-w-7xl mx-auto px-4 py-12">
    <div class="flex items-center justify-between mb-6">
        <h2 class="text-2xl font-bold text-gray-800">Businesses Near You</h2>
        <a href="{{ route('divisions.show', request()->cookie('selected_division', 'dhaka')) }}" class="text-[var(--division-primary)] hover:underline text-sm font-medium">
            View All →
        </a>
    </div>
    <div class="grid grid-cols-2 md:grid-cols-3 lg:grid-cols-4 gap-6">
        @foreach($nearbyVendors as $vendor)
            @include('components.vendor-card', ['vendor' => $vendor])
        @endforeach
    </div>
</section>
@endif

<!-- From Your Division -->
@if(isset($divisionVendors) && $divisionVendors->count())
<section class="bg-gray-50 py-12">
    <div class="max-w-7xl mx-auto px-4">
        <div class="flex items-center justify-between mb-6">
            <h2 class="text-2xl font-bold text-gray-800">From Your Division</h2>
            <a href="{{ route('divisions.show', request()->cookie('selected_division', 'dhaka')) }}" class="text-[var(--division-primary)] hover:underline text-sm font-medium">
                Explore Division →
            </a>
        </div>
        <div class="grid grid-cols-2 md:grid-cols-3 lg:grid-cols-4 gap-6">
            @foreach($divisionVendors as $vendor)
                @include('components.vendor-card', ['vendor' => $vendor])
            @endforeach
        </div>
    </div>
</section>
@endif

<!-- Featured Categories -->
@if(isset($categories) && $categories->count())
<section class="max-w-7xl mx-auto px-4 py-12">
    <h2 class="text-2xl font-bold text-gray-800 mb-6">Shop by Category</h2>
    <div class="grid grid-cols-3 sm:grid-cols-4 md:grid-cols-6 gap-4">
        @foreach($categories as $category)
        <a href="{{ route('categories.show', $category->slug) }}" class="group text-center">
            <div class="w-16 h-16 sm:w-20 sm:h-20 mx-auto bg-gray-100 rounded-full flex items-center justify-center group-hover:bg-[var(--division-primary)] group-hover:text-white transition mb-2">
                @if($category->icon)
                    <img src="{{ asset('storage/' . $category->icon) }}" alt="{{ $category->name }}" class="w-8 h-8">
                @else
                    <span class="text-2xl">📦</span>
                @endif
            </div>
            <span class="text-sm text-gray-700 group-hover:text-[var(--division-primary)] transition">{{ $category->name }}</span>
        </a>
        @endforeach
    </div>
</section>
@endif

<!-- Flash Deals -->
@if(isset($flashDeals) && $flashDeals->count())
<section class="bg-gradient-to-r from-red-600 to-orange-500 py-12">
    <div class="max-w-7xl mx-auto px-4">
        <div class="flex items-center justify-between mb-6">
            <div class="flex items-center gap-3">
                <h2 class="text-2xl font-bold text-white">⚡ Flash Deals</h2>
                <div class="bg-white/20 text-white px-3 py-1 rounded-full text-sm" data-countdown="{{ $flashDeals->first()->end_time ?? '' }}">
                    <span data-cd-hours>00</span>:<span data-cd-minutes>00</span>:<span data-cd-seconds>00</span>
                </div>
            </div>
            <a href="{{ route('deals') }}" class="text-white hover:underline text-sm font-medium">View All →</a>
        </div>
        <div class="flex gap-6 overflow-x-auto snap-x snap-mandatory pb-4 scrollbar-hide">
            @foreach($flashDeals as $deal)
            <div class="flex-none w-56 snap-center">
                @include('components.product-card', ['product' => $deal->product, 'flashSale' => $deal])
            </div>
            @endforeach
        </div>
    </div>
</section>
@endif

<!-- New Products -->
@if(isset($newProducts) && $newProducts->count())
<section class="max-w-7xl mx-auto px-4 py-12">
    <div class="flex items-center justify-between mb-6">
        <h2 class="text-2xl font-bold text-gray-800">New Arrivals</h2>
        <a href="{{ route('products.index', ['sort' => 'newest']) }}" class="text-[var(--division-primary)] hover:underline text-sm font-medium">View All →</a>
    </div>
    <div class="grid grid-cols-2 md:grid-cols-3 lg:grid-cols-5 gap-6">
        @foreach($newProducts as $product)
            @include('components.product-card', ['product' => $product])
        @endforeach
    </div>
</section>
@endif

<!-- Support Local Banner -->
<section class="bg-[var(--division-primary)] text-white py-12">
    <div class="max-w-7xl mx-auto px-4 text-center">
        <h2 class="text-3xl font-bold mb-4">Support Local Businesses 🇧🇩</h2>
        <p class="text-lg opacity-90 mb-6 max-w-2xl mx-auto">Every purchase supports a local vendor in Bangladesh. Together, we build stronger communities.</p>
        <a href="{{ route('divisions.show', 'dhaka') }}" class="inline-block bg-white text-[var(--division-primary)] px-8 py-3 rounded-lg font-semibold hover:bg-gray-100 transition">
            Explore Local Vendors
        </a>
    </div>
</section>

<!-- Newsletter Signup -->
<section class="max-w-7xl mx-auto px-4 py-12">
    <div class="bg-gray-100 rounded-2xl p-8 text-center">
        <h3 class="text-2xl font-bold text-gray-800 mb-2">Stay Updated</h3>
        <p class="text-gray-600 mb-6">Get notifications about new deals and products from your division.</p>
        <form action="#" method="POST" class="flex flex-col sm:flex-row gap-3 max-w-md mx-auto">
            @csrf
            <input type="email" name="email" placeholder="Enter your email" required class="flex-1 px-4 py-3 rounded-lg border border-gray-300 focus:ring-2 focus:ring-[var(--division-primary)] focus:border-transparent">
            <button type="submit" class="bg-[var(--division-primary)] text-white px-6 py-3 rounded-lg font-semibold hover:opacity-90 transition">
                Subscribe
            </button>
        </form>
    </div>
</section>
@endsection
