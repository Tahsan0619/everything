@extends('layouts.app')

@section('title', ($division->name ?? 'Division') . ' – BazarBD')

@section('content')
<div class="bg-gradient-to-r from-[var(--division-primary)] to-[var(--division-accent)] text-white py-12">
    <div class="max-w-7xl mx-auto px-4">
        <h1 class="text-4xl font-bold mb-2">{{ $division->name }}</h1>
        <p class="text-lg opacity-90">{{ $division->tagline }}</p>
    </div>
</div>

<div class="max-w-7xl mx-auto px-4 py-8">
    <!-- Stats -->
    <div class="grid grid-cols-2 sm:grid-cols-4 gap-4 -mt-16 mb-8">
        <div class="bg-white rounded-xl shadow-lg p-4 text-center">
            <p class="text-2xl font-bold text-[var(--division-primary)]">{{ $division->vendors_count ?? 0 }}</p>
            <p class="text-sm text-gray-500">Vendors</p>
        </div>
        <div class="bg-white rounded-xl shadow-lg p-4 text-center">
            <p class="text-2xl font-bold text-[var(--division-primary)]">{{ $division->products_count ?? 0 }}</p>
            <p class="text-sm text-gray-500">Products</p>
        </div>
        <div class="bg-white rounded-xl shadow-lg p-4 text-center">
            <p class="text-2xl font-bold text-[var(--division-primary)]">{{ $division->categories_count ?? 0 }}</p>
            <p class="text-sm text-gray-500">Categories</p>
        </div>
        <div class="bg-white rounded-xl shadow-lg p-4 text-center">
            <p class="text-2xl font-bold text-[var(--division-primary)]">{{ number_format($division->avg_rating ?? 0, 1) }}</p>
            <p class="text-sm text-gray-500">Avg Rating</p>
        </div>
    </div>

    <!-- Featured Categories -->
    @if(isset($topCategories) && $topCategories->count())
    <section class="mb-12">
        <h2 class="text-2xl font-bold text-gray-800 mb-6">Featured Local Categories</h2>
        <div class="grid grid-cols-3 sm:grid-cols-6 gap-4">
            @foreach($topCategories as $cat)
            <a href="{{ route('categories.show', $cat->slug) }}" class="text-center group">
                <div class="w-16 h-16 mx-auto bg-gray-100 rounded-full flex items-center justify-center group-hover:bg-[var(--division-primary)] group-hover:text-white transition mb-2">
                    <span class="text-2xl">📦</span>
                </div>
                <span class="text-sm text-gray-700">{{ $cat->name }}</span>
            </a>
            @endforeach
        </div>
    </section>
    @endif

    <!-- Districts -->
    @if(isset($districts) && $districts->count())
    <section class="mb-12">
        <h2 class="text-2xl font-bold text-gray-800 mb-6">Districts</h2>
        <div class="grid grid-cols-2 sm:grid-cols-3 md:grid-cols-4 gap-4">
            @foreach($districts as $district)
            <a href="{{ route('districts.show', $district->slug) }}" class="bg-white rounded-xl shadow-sm border p-4 hover:shadow-md hover:border-[var(--division-primary)] transition group">
                <h3 class="font-semibold text-gray-800 group-hover:text-[var(--division-primary)]">{{ $district->name }}</h3>
                <p class="text-sm text-gray-500 mt-1">{{ $district->tagline }}</p>
                @include('components.district-badge', ['district' => $district])
            </a>
            @endforeach
        </div>
    </section>
    @endif

    <!-- Vendor Grid -->
    <section class="mb-12">
        <div class="flex items-center justify-between mb-6">
            <h2 class="text-2xl font-bold text-gray-800">Local Vendors</h2>
            <div class="flex gap-2">
                @foreach(['all' => 'All', 'verified' => '✅ Verified', 'new' => '🆕 New', 'top_rated' => '⭐ Top Rated'] as $key => $label)
                <a href="{{ route('divisions.show', ['slug' => $division->slug, 'filter' => $key]) }}"
                   class="px-3 py-1 rounded-full text-sm {{ request('filter', 'all') === $key ? 'bg-[var(--division-primary)] text-white' : 'bg-gray-100 text-gray-700 hover:bg-gray-200' }} transition">{{ $label }}</a>
                @endforeach
            </div>
        </div>
        @if(isset($vendors) && $vendors->count())
        <div class="grid grid-cols-2 md:grid-cols-3 lg:grid-cols-4 gap-6">
            @foreach($vendors as $vendor)
                @include('components.vendor-card', ['vendor' => $vendor])
            @endforeach
        </div>
        <div class="mt-8">{{ $vendors->withQueryString()->links() }}</div>
        @else
            @include('components.empty-state', ['message' => 'No vendors found in this division yet.', 'icon' => '🏪'])
        @endif
    </section>

    <!-- Top Products -->
    @if(isset($topProducts) && $topProducts->count())
    <section>
        <h2 class="text-2xl font-bold text-gray-800 mb-6">Top Products</h2>
        <div class="grid grid-cols-2 md:grid-cols-3 lg:grid-cols-5 gap-6">
            @foreach($topProducts as $product)
                @include('components.product-card', ['product' => $product])
            @endforeach
        </div>
    </section>
    @endif
</div>
@endsection
