@extends('layouts.app')

@section('title', ($vendor->store_name ?? 'Store') . ' – BazarBD')

@section('content')
<div class="max-w-7xl mx-auto px-4 py-8">
    <!-- Store Banner -->
    <div class="relative rounded-xl overflow-hidden mb-8 h-48 sm:h-64 bg-gradient-to-r from-[var(--division-primary)] to-[var(--division-accent)]">
        @if($vendor->banner)
            <img src="{{ asset('storage/' . $vendor->banner) }}" alt="{{ $vendor->store_name }}" class="w-full h-full object-cover">
        @endif
        <div class="absolute inset-0 bg-black/30 flex items-end">
            <div class="p-6 flex items-center gap-4">
                <div class="w-20 h-20 rounded-full bg-white shadow-lg flex items-center justify-center overflow-hidden flex-shrink-0">
                    @if($vendor->logo)
                        <img src="{{ asset('storage/' . $vendor->logo) }}" alt="{{ $vendor->store_name }}" class="w-full h-full object-cover">
                    @else
                        <span class="text-3xl">🏪</span>
                    @endif
                </div>
                <div class="text-white">
                    <h1 class="text-2xl sm:text-3xl font-bold flex items-center gap-2">
                        {{ $vendor->store_name }}
                        @if($vendor->is_verified)
                            <span title="Verified Business">✅</span>
                        @endif
                    </h1>
                    @if($vendor->division)
                        <p class="opacity-90 text-sm">📍 {{ $vendor->district->name ?? '' }}, {{ $vendor->division->name ?? '' }}</p>
                    @endif
                </div>
            </div>
        </div>
    </div>

    <!-- Stats Row -->
    <div class="grid grid-cols-2 sm:grid-cols-4 gap-4 mb-8">
        <div class="bg-white rounded-xl shadow-sm border p-4 text-center">
            <p class="text-2xl font-bold text-[var(--division-primary)]">{{ $vendor->products_count ?? 0 }}</p>
            <p class="text-sm text-gray-500">Products</p>
        </div>
        <div class="bg-white rounded-xl shadow-sm border p-4 text-center">
            <p class="text-2xl font-bold text-[var(--division-primary)]">{{ $vendor->reviews_count ?? 0 }}</p>
            <p class="text-sm text-gray-500">Reviews</p>
        </div>
        <div class="bg-white rounded-xl shadow-sm border p-4 text-center">
            <p class="text-2xl font-bold text-[var(--division-primary)]">{{ number_format($vendor->reviews_avg ?? 0, 1) }}</p>
            <p class="text-sm text-gray-500">Avg Rating</p>
        </div>
        <div class="bg-white rounded-xl shadow-sm border p-4 text-center">
            <p class="text-2xl font-bold text-[var(--division-primary)]">{{ $vendor->created_at ? $vendor->created_at->diffForHumans(null, true) : 'N/A' }}</p>
            <p class="text-sm text-gray-500">Active Since</p>
        </div>
    </div>

    <!-- Contact & Actions -->
    <div class="flex flex-wrap items-center gap-3 mb-8">
        @if($vendor->phone)
        <a href="tel:{{ $vendor->phone }}" class="inline-flex items-center gap-2 px-4 py-2 border rounded-lg text-sm hover:bg-gray-50 transition">📞 Call</a>
        @endif
        @if($vendor->whatsapp)
        <a href="https://wa.me/{{ $vendor->whatsapp }}" target="_blank" rel="noopener" class="inline-flex items-center gap-2 px-4 py-2 border rounded-lg text-sm hover:bg-gray-50 transition text-green-600">💬 WhatsApp</a>
        @endif
        @if($vendor->email)
        <a href="mailto:{{ $vendor->email }}" class="inline-flex items-center gap-2 px-4 py-2 border rounded-lg text-sm hover:bg-gray-50 transition">✉️ Email</a>
        @endif
    </div>

    <!-- Filter & Products -->
    <div class="flex flex-col sm:flex-row items-start sm:items-center gap-4 mb-6">
        <div class="flex flex-wrap gap-2">
            <a href="{{ route('store.show', $vendor->slug) }}" class="px-4 py-2 rounded-full text-sm font-medium {{ !request('filter') ? 'bg-[var(--division-primary)] text-white' : 'bg-gray-100 text-gray-700 hover:bg-gray-200' }} transition">All</a>
            <a href="{{ route('store.show', ['slug' => $vendor->slug, 'filter' => 'top_rated']) }}" class="px-4 py-2 rounded-full text-sm font-medium {{ request('filter') === 'top_rated' ? 'bg-[var(--division-primary)] text-white' : 'bg-gray-100 text-gray-700 hover:bg-gray-200' }} transition">Top Rated</a>
            <a href="{{ route('store.show', ['slug' => $vendor->slug, 'filter' => 'in_stock']) }}" class="px-4 py-2 rounded-full text-sm font-medium {{ request('filter') === 'in_stock' ? 'bg-[var(--division-primary)] text-white' : 'bg-gray-100 text-gray-700 hover:bg-gray-200' }} transition">In Stock</a>
        </div>
        <div class="sm:ml-auto">
            <select onchange="window.location.href=this.value" class="px-3 py-2 border rounded-lg text-sm bg-white">
                <option value="{{ route('store.show', ['slug' => $vendor->slug, 'sort' => 'newest']) }}" {{ request('sort') === 'newest' ? 'selected' : '' }}>Newest</option>
                <option value="{{ route('store.show', ['slug' => $vendor->slug, 'sort' => 'price_low']) }}" {{ request('sort') === 'price_low' ? 'selected' : '' }}>Price: Low → High</option>
                <option value="{{ route('store.show', ['slug' => $vendor->slug, 'sort' => 'price_high']) }}" {{ request('sort') === 'price_high' ? 'selected' : '' }}>Price: High → Low</option>
            </select>
        </div>
    </div>

    @if(isset($products) && $products->count())
    <div class="grid grid-cols-2 md:grid-cols-3 lg:grid-cols-4 gap-6 mb-8">
        @foreach($products as $product)
            @include('components.product-card', ['product' => $product])
        @endforeach
    </div>
    {{ $products->withQueryString()->links() }}
    @else
        @include('components.empty-state', ['message' => 'This vendor has no products yet.', 'icon' => '📦'])
    @endif

    <!-- Vendor Reviews -->
    @if(isset($reviews) && $reviews->count())
    <section class="mt-12">
        <h2 class="text-2xl font-bold text-gray-800 mb-6">Latest Reviews</h2>
        <div class="space-y-4">
            @foreach($reviews as $review)
                @include('components.review-card', ['review' => $review])
            @endforeach
        </div>
    </section>
    @endif
</div>
@endsection
