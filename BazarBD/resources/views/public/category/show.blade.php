@extends('layouts.app')

@section('title', ($category->name ?? 'Category') . ' – BazarBD')

@section('content')
<div class="max-w-7xl mx-auto px-4 py-8">
    @include('components.breadcrumb', ['items' => array_merge(
        [['label' => 'Home', 'url' => '/']],
        isset($category->parent) ? [['label' => $category->parent->name, 'url' => route('categories.show', $category->parent->slug)]] : [],
        [['label' => $category->name]]
    )])

    <!-- Category Hero -->
    @if($category->image)
    <div class="rounded-xl overflow-hidden mb-8 h-40 bg-gradient-to-r from-[var(--division-primary)] to-[var(--division-accent)]">
        <img src="{{ asset('storage/' . $category->image) }}" alt="{{ $category->name }}" class="w-full h-full object-cover">
    </div>
    @endif

    <h1 class="text-3xl font-bold text-gray-900 mb-2">{{ $category->name }}</h1>
    @if($category->description)
        <p class="text-gray-600 mb-6">{{ $category->description }}</p>
    @endif

    <!-- Subcategories Nav -->
    @if(isset($subcategories) && $subcategories->count())
    <div class="flex flex-wrap gap-2 mb-6">
        @foreach($subcategories as $sub)
        <a href="{{ route('categories.show', $sub->slug) }}" class="px-4 py-2 bg-gray-100 rounded-full text-sm font-medium text-gray-700 hover:bg-[var(--division-primary)] hover:text-white transition">
            {{ $sub->name }}
        </a>
        @endforeach
    </div>
    @endif

    <div class="flex flex-col lg:flex-row gap-8">
        <!-- Filter Sidebar -->
        <aside class="w-full lg:w-64 flex-shrink-0" x-data="{ open: false }">
            <button @click="open = !open" class="lg:hidden w-full flex items-center justify-between bg-white border rounded-lg px-4 py-3 mb-4">
                <span class="font-medium">Filters</span>
                <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 6V4m0 2a2 2 0 100 4m0-4a2 2 0 110 4m-6 8a2 2 0 100-4m0 4a2 2 0 110-4m0 4v2m0-6V4m6 6v10m6-2a2 2 0 100-4m0 4a2 2 0 110-4m0 4v2m0-6V4"/></svg>
            </button>
            <div :class="open ? '' : 'hidden lg:block'">
                <form method="GET" action="{{ route('categories.show', $category->slug) }}" class="bg-white rounded-xl shadow-sm border p-6 space-y-6">
                    <div>
                        <h4 class="font-semibold text-gray-700 mb-3">Price Range</h4>
                        <div class="flex gap-2">
                            <input type="number" name="min_price" value="{{ request('min_price') }}" placeholder="Min" class="w-full px-3 py-2 border rounded-lg text-sm">
                            <span class="self-center text-gray-400">–</span>
                            <input type="number" name="max_price" value="{{ request('max_price') }}" placeholder="Max" class="w-full px-3 py-2 border rounded-lg text-sm">
                        </div>
                    </div>
                    <div>
                        <h4 class="font-semibold text-gray-700 mb-3">Division</h4>
                        <select name="division" class="w-full px-3 py-2 border rounded-lg text-sm">
                            <option value="">All Divisions</option>
                            @foreach($divisions ?? [] as $division)
                                <option value="{{ $division->slug }}" {{ request('division') == $division->slug ? 'selected' : '' }}>{{ $division->name }}</option>
                            @endforeach
                        </select>
                    </div>
                    <label class="flex items-center gap-2 cursor-pointer">
                        <input type="checkbox" name="in_stock" value="1" {{ request('in_stock') ? 'checked' : '' }} class="rounded text-[var(--division-primary)]">
                        <span class="text-sm text-gray-700">In Stock Only</span>
                    </label>
                    <button type="submit" class="w-full bg-[var(--division-primary)] text-white py-2 rounded-lg font-medium hover:opacity-90 transition">Apply</button>
                </form>
            </div>
        </aside>

        <!-- Products -->
        <div class="flex-1">
            <div class="flex items-center justify-between mb-6">
                <p class="text-gray-600 text-sm">{{ isset($products) ? $products->total() : 0 }} products</p>
                <select onchange="window.location.href=this.value" class="px-3 py-2 border rounded-lg text-sm bg-white">
                    <option value="{{ request()->fullUrlWithQuery(['sort' => 'relevance']) }}" {{ request('sort') == 'relevance' ? 'selected' : '' }}>Relevance</option>
                    <option value="{{ request()->fullUrlWithQuery(['sort' => 'newest']) }}" {{ request('sort') == 'newest' ? 'selected' : '' }}>Newest</option>
                    <option value="{{ request()->fullUrlWithQuery(['sort' => 'price_low']) }}" {{ request('sort') == 'price_low' ? 'selected' : '' }}>Price: Low → High</option>
                    <option value="{{ request()->fullUrlWithQuery(['sort' => 'price_high']) }}" {{ request('sort') == 'price_high' ? 'selected' : '' }}>Price: High → Low</option>
                    <option value="{{ request()->fullUrlWithQuery(['sort' => 'top_rated']) }}" {{ request('sort') == 'top_rated' ? 'selected' : '' }}>Top Rated</option>
                </select>
            </div>

            @if(isset($products) && $products->count())
            <div class="grid grid-cols-2 md:grid-cols-3 lg:grid-cols-4 gap-6">
                @foreach($products as $product)
                    @include('components.product-card', ['product' => $product])
                @endforeach
            </div>
            <div class="mt-8">{{ $products->withQueryString()->links() }}</div>
            @else
                @include('components.empty-state', ['message' => 'No products found in this category.', 'icon' => '📂'])
            @endif
        </div>
    </div>
</div>
@endsection
