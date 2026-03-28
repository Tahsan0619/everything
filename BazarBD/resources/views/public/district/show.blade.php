@extends('layouts.app')

@section('title', ($district->name ?? 'District') . ' – BazarBD')

@section('content')
<div class="bg-gradient-to-r from-[var(--division-primary)] to-[var(--division-accent)] text-white py-12">
    <div class="max-w-7xl mx-auto px-4">
        @include('components.breadcrumb', ['items' => [
            ['label' => 'Home', 'url' => '/'],
            ['label' => $district->division->name ?? 'Division', 'url' => route('divisions.show', $district->division->slug ?? '')],
            ['label' => $district->name]
        ]])
        <h1 class="text-4xl font-bold mb-2">{{ $district->name }}</h1>
        <p class="text-lg opacity-90">{{ $district->tagline }}</p>
    </div>
</div>

<div class="max-w-7xl mx-auto px-4 py-8">
    <!-- Stats -->
    <div class="grid grid-cols-2 sm:grid-cols-4 gap-4 -mt-12 mb-8">
        <div class="bg-white rounded-xl shadow-lg p-4 text-center">
            <p class="text-2xl font-bold text-[var(--division-primary)]">{{ $district->vendors_count ?? 0 }}</p>
            <p class="text-sm text-gray-500">Vendors</p>
        </div>
        <div class="bg-white rounded-xl shadow-lg p-4 text-center">
            <p class="text-2xl font-bold text-[var(--division-primary)]">{{ $district->products_count ?? 0 }}</p>
            <p class="text-sm text-gray-500">Products</p>
        </div>
        <div class="bg-white rounded-xl shadow-lg p-4 text-center">
            <p class="text-2xl font-bold text-[var(--division-primary)]">{{ number_format($district->avg_rating ?? 0, 1) }}</p>
            <p class="text-sm text-gray-500">Avg Rating</p>
        </div>
        <div class="bg-white rounded-xl shadow-lg p-4 text-center">
            <p class="text-2xl font-bold text-[var(--division-primary)]">{{ $district->orders_this_month ?? 0 }}</p>
            <p class="text-sm text-gray-500">Orders This Month</p>
        </div>
    </div>

    @if($district->description)
    <p class="text-gray-600 mb-8">{{ $district->description }}</p>
    @endif

    <!-- Featured Categories -->
    @if(isset($topCategories) && $topCategories->count())
    <section class="mb-12">
        <h2 class="text-2xl font-bold text-gray-800 mb-6">Local Specialties</h2>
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

    <!-- Vendor Grid -->
    <section class="mb-12">
        <div class="flex items-center justify-between mb-6">
            <h2 class="text-2xl font-bold text-gray-800">Local Vendors</h2>
            <div class="flex gap-2">
                @foreach(['all' => 'All', 'verified' => '✅ Verified', 'new' => '🆕 New', 'top_rated' => '⭐ Top Rated'] as $key => $label)
                <a href="{{ route('districts.show', ['slug' => $district->slug, 'filter' => $key]) }}"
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
            @include('components.empty-state', ['message' => 'No vendors found in ' . $district->name . ' yet.', 'icon' => '🏪'])
        @endif
    </section>

    <!-- Top Products -->
    @if(isset($topProducts) && $topProducts->count())
    <section>
        <h2 class="text-2xl font-bold text-gray-800 mb-6">Top Products from {{ $district->name }}</h2>
        <div class="grid grid-cols-2 md:grid-cols-3 lg:grid-cols-5 gap-6">
            @foreach($topProducts as $product)
            <div class="relative">
                <span class="absolute top-2 left-2 z-10 bg-[var(--division-primary)] text-white text-xs font-bold px-2 py-1 rounded">Local Pride</span>
                @include('components.product-card', ['product' => $product])
            </div>
            @endforeach
        </div>
    </section>
    @endif
</div>
@endsection
