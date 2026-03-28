@extends('layouts.app')

@section('title', 'Search: ' . request('q', '') . ' – BazarBD')

@section('content')
<div class="max-w-7xl mx-auto px-4 py-8">
    @include('components.breadcrumb', ['items' => [['label' => 'Home', 'url' => '/'], ['label' => 'Search Results']]])

    <div class="mb-6">
        <h1 class="text-2xl font-bold text-gray-900">
            Search results for "<span class="text-[var(--division-primary)]">{{ request('q', '') }}</span>"
        </h1>
        <p class="text-gray-500 text-sm mt-1">{{ isset($products) ? $products->total() : 0 }} results found</p>
    </div>

    <div class="flex flex-col lg:flex-row gap-8">
        <!-- Filter Sidebar -->
        <aside class="w-full lg:w-64 flex-shrink-0" x-data="{ open: false }">
            <button @click="open = !open" class="lg:hidden w-full flex items-center justify-between bg-white border rounded-lg px-4 py-3 mb-4">
                <span class="font-medium">Filters</span>
                <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 4a1 1 0 011-1h16a1 1 0 010 2H4a1 1 0 01-1-1zm4 6a1 1 0 011-1h8a1 1 0 010 2H8a1 1 0 01-1-1zm2 6a1 1 0 011-1h4a1 1 0 010 2h-4a1 1 0 01-1-1z"/></svg>
            </button>
            <div :class="open ? '' : 'hidden lg:block'">
                <form method="GET" action="{{ route('search') }}" class="bg-white rounded-xl shadow-sm border p-6 space-y-6">
                    <input type="hidden" name="q" value="{{ request('q') }}">
                    <div>
                        <h4 class="font-semibold text-gray-700 mb-3">Price Range</h4>
                        <div class="flex gap-2">
                            <input type="number" name="min_price" value="{{ request('min_price') }}" placeholder="Min" class="w-full px-3 py-2 border rounded-lg text-sm">
                            <span class="self-center text-gray-400">–</span>
                            <input type="number" name="max_price" value="{{ request('max_price') }}" placeholder="Max" class="w-full px-3 py-2 border rounded-lg text-sm">
                        </div>
                    </div>
                    <div>
                        <h4 class="font-semibold text-gray-700 mb-3">Category</h4>
                        <select name="category" class="w-full px-3 py-2 border rounded-lg text-sm">
                            <option value="">All Categories</option>
                            @foreach($categories ?? [] as $cat)
                                <option value="{{ $cat->slug }}" {{ request('category') == $cat->slug ? 'selected' : '' }}>{{ $cat->name }}</option>
                            @endforeach
                        </select>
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

        <!-- Results -->
        <div class="flex-1">
            <div class="flex items-center justify-between mb-6">
                <div class="flex flex-wrap gap-2">
                    @foreach(['relevance' => 'Relevance', 'newest' => 'Newest', 'price_low' => 'Price ↑', 'price_high' => 'Price ↓', 'top_rated' => 'Top Rated'] as $key => $label)
                    <a href="{{ request()->fullUrlWithQuery(['sort' => $key]) }}" class="px-3 py-1 rounded-full text-sm {{ request('sort', 'relevance') === $key ? 'bg-[var(--division-primary)] text-white' : 'bg-gray-100 text-gray-700 hover:bg-gray-200' }} transition">{{ $label }}</a>
                    @endforeach
                </div>
            </div>

            @if(isset($products) && $products->count())
            <div class="grid grid-cols-2 md:grid-cols-3 lg:grid-cols-4 gap-6">
                @foreach($products as $product)
                    @include('components.product-card', ['product' => $product])
                @endforeach
            </div>
            <div class="mt-8">{{ $products->withQueryString()->links() }}</div>
            @else
                @include('components.empty-state', [
                    'message' => 'No products found for "' . request('q') . '". Try different keywords.',
                    'icon' => '🔍',
                    'action_url' => route('products.index'),
                    'action_label' => 'Browse All Products'
                ])
            @endif
        </div>
    </div>
</div>
@endsection
