@extends('layouts.app')

@section('title', 'Products – BazarBD')

@section('content')
<div class="max-w-7xl mx-auto px-4 py-8">
    @include('components.breadcrumb', ['items' => [['label' => 'Home', 'url' => '/'], ['label' => 'Products']]])

    <div class="flex flex-col lg:flex-row gap-8">
        <!-- Filter Sidebar -->
        <aside class="w-full lg:w-64 flex-shrink-0" x-data="{ open: false }">
            <button @click="open = !open" class="lg:hidden w-full flex items-center justify-between bg-white border rounded-lg px-4 py-3 mb-4">
                <span class="font-medium">Filters</span>
                <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 4a1 1 0 011-1h16a1 1 0 010 2H4a1 1 0 01-1-1zm4 6a1 1 0 011-1h8a1 1 0 010 2H8a1 1 0 01-1-1zm2 6a1 1 0 011-1h4a1 1 0 010 2h-4a1 1 0 01-1-1z"/></svg>
            </button>

            <div :class="open ? '' : 'hidden lg:block'">
                <form method="GET" action="{{ route('products.index') }}" class="bg-white rounded-xl shadow-sm border p-6 space-y-6">
                    <!-- Price Range -->
                    <div>
                        <h4 class="font-semibold text-gray-700 mb-3">Price Range</h4>
                        <div class="flex gap-2">
                            <input type="number" name="min_price" value="{{ request('min_price') }}" placeholder="Min" class="w-full px-3 py-2 border rounded-lg text-sm">
                            <span class="self-center text-gray-400">–</span>
                            <input type="number" name="max_price" value="{{ request('max_price') }}" placeholder="Max" class="w-full px-3 py-2 border rounded-lg text-sm">
                        </div>
                    </div>

                    <!-- Rating -->
                    <div>
                        <h4 class="font-semibold text-gray-700 mb-3">Rating</h4>
                        @for($i = 5; $i >= 1; $i--)
                        <label class="flex items-center gap-2 mb-1 cursor-pointer">
                            <input type="radio" name="rating" value="{{ $i }}" {{ request('rating') == $i ? 'checked' : '' }} class="text-[var(--division-primary)]">
                            <div class="flex">
                                @for($s = 1; $s <= 5; $s++)
                                    <svg class="w-4 h-4 {{ $s <= $i ? 'text-yellow-400' : 'text-gray-300' }}" fill="currentColor" viewBox="0 0 20 20"><path d="M9.049 2.927c.3-.921 1.603-.921 1.902 0l1.07 3.292a1 1 0 00.95.69h3.462c.969 0 1.371 1.24.588 1.81l-2.8 2.034a1 1 0 00-.364 1.118l1.07 3.292c.3.921-.755 1.688-1.54 1.118l-2.8-2.034a1 1 0 00-1.175 0l-2.8 2.034c-.784.57-1.838-.197-1.539-1.118l1.07-3.292a1 1 0 00-.364-1.118L2.98 8.72c-.783-.57-.38-1.81.588-1.81h3.461a1 1 0 00.951-.69l1.07-3.292z"/></svg>
                                @endfor
                            </div>
                            <span class="text-sm text-gray-500">& up</span>
                        </label>
                        @endfor
                    </div>

                    <!-- Division -->
                    <div>
                        <h4 class="font-semibold text-gray-700 mb-3">Division</h4>
                        <select name="division" class="w-full px-3 py-2 border rounded-lg text-sm">
                            <option value="">All Divisions</option>
                            @foreach($divisions ?? [] as $division)
                                <option value="{{ $division->slug }}" {{ request('division') == $division->slug ? 'selected' : '' }}>{{ $division->name }}</option>
                            @endforeach
                        </select>
                    </div>

                    <!-- Category -->
                    <div>
                        <h4 class="font-semibold text-gray-700 mb-3">Category</h4>
                        <select name="category" class="w-full px-3 py-2 border rounded-lg text-sm">
                            <option value="">All Categories</option>
                            @foreach($allCategories ?? [] as $cat)
                                <option value="{{ $cat->slug }}" {{ request('category') == $cat->slug ? 'selected' : '' }}>{{ $cat->name }}</option>
                            @endforeach
                        </select>
                    </div>

                    <!-- In Stock -->
                    <label class="flex items-center gap-2 cursor-pointer">
                        <input type="checkbox" name="in_stock" value="1" {{ request('in_stock') ? 'checked' : '' }} class="rounded text-[var(--division-primary)]">
                        <span class="text-sm text-gray-700">In Stock Only</span>
                    </label>

                    <!-- Has Discount -->
                    <label class="flex items-center gap-2 cursor-pointer">
                        <input type="checkbox" name="has_discount" value="1" {{ request('has_discount') ? 'checked' : '' }} class="rounded text-[var(--division-primary)]">
                        <span class="text-sm text-gray-700">On Sale</span>
                    </label>

                    <button type="submit" class="w-full bg-[var(--division-primary)] text-white py-2 rounded-lg font-medium hover:opacity-90 transition">
                        Apply Filters
                    </button>
                    <a href="{{ route('products.index') }}" class="block text-center text-sm text-gray-500 hover:text-gray-700">
                        Clear All Filters
                    </a>
                </form>
            </div>
        </aside>

        <!-- Product Grid -->
        <div class="flex-1">
            <div class="flex flex-col sm:flex-row items-start sm:items-center justify-between gap-4 mb-6">
                <p class="text-gray-600">
                    @if(isset($products))
                        Showing <span class="font-semibold">{{ $products->count() }}</span> of <span class="font-semibold">{{ $products->total() }}</span> products
                    @endif
                </p>
                <div class="flex items-center gap-3">
                    <select name="sort" onchange="window.location.href=this.value" class="px-3 py-2 border rounded-lg text-sm bg-white">
                        <option value="{{ request()->fullUrlWithQuery(['sort' => 'relevance']) }}" {{ request('sort') == 'relevance' ? 'selected' : '' }}>Relevance</option>
                        <option value="{{ request()->fullUrlWithQuery(['sort' => 'price_low']) }}" {{ request('sort') == 'price_low' ? 'selected' : '' }}>Price: Low → High</option>
                        <option value="{{ request()->fullUrlWithQuery(['sort' => 'price_high']) }}" {{ request('sort') == 'price_high' ? 'selected' : '' }}>Price: High → Low</option>
                        <option value="{{ request()->fullUrlWithQuery(['sort' => 'newest']) }}" {{ request('sort') == 'newest' ? 'selected' : '' }}>Newest</option>
                        <option value="{{ request()->fullUrlWithQuery(['sort' => 'top_rated']) }}" {{ request('sort') == 'top_rated' ? 'selected' : '' }}>Top Rated</option>
                    </select>
                    <div class="flex border rounded-lg overflow-hidden" x-data="{ view: '{{ request('view', 'grid') }}' }">
                        <button @click="view='grid'" :class="view === 'grid' ? 'bg-[var(--division-primary)] text-white' : 'bg-white text-gray-600'" class="px-3 py-2"
                                onclick="window.location.href='{{ request()->fullUrlWithQuery(['view' => 'grid']) }}'">
                            <svg class="w-4 h-4" fill="currentColor" viewBox="0 0 20 20"><path d="M5 3a2 2 0 00-2 2v2a2 2 0 002 2h2a2 2 0 002-2V5a2 2 0 00-2-2H5zm0 8a2 2 0 00-2 2v2a2 2 0 002 2h2a2 2 0 002-2v-2a2 2 0 00-2-2H5zm6-6a2 2 0 012-2h2a2 2 0 012 2v2a2 2 0 01-2 2h-2a2 2 0 01-2-2V5zm0 8a2 2 0 012-2h2a2 2 0 012 2v2a2 2 0 01-2 2h-2a2 2 0 01-2-2v-2z"/></svg>
                        </button>
                        <button @click="view='list'" :class="view === 'list' ? 'bg-[var(--division-primary)] text-white' : 'bg-white text-gray-600'" class="px-3 py-2"
                                onclick="window.location.href='{{ request()->fullUrlWithQuery(['view' => 'list']) }}'">
                            <svg class="w-4 h-4" fill="currentColor" viewBox="0 0 20 20"><path fill-rule="evenodd" d="M3 4a1 1 0 011-1h12a1 1 0 010 2H4a1 1 0 01-1-1zm0 4a1 1 0 011-1h12a1 1 0 010 2H4a1 1 0 01-1-1zm0 4a1 1 0 011-1h12a1 1 0 010 2H4a1 1 0 01-1-1z" clip-rule="evenodd"/></svg>
                        </button>
                    </div>
                </div>
            </div>

            @if(isset($products) && $products->count())
                <div class="{{ request('view') === 'list' ? 'space-y-4' : 'grid grid-cols-2 md:grid-cols-3 lg:grid-cols-4 gap-6' }}">
                    @foreach($products as $product)
                        @include('components.product-card', ['product' => $product])
                    @endforeach
                </div>

                <div class="mt-8">
                    {{ $products->withQueryString()->links() }}
                </div>
            @else
                @include('components.empty-state', ['message' => 'No products found matching your criteria.', 'icon' => '🔍', 'action_url' => route('products.index'), 'action_label' => 'Clear Filters'])
            @endif
        </div>
    </div>
</div>
@endsection
