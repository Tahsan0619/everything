@extends('layouts.app')

@section('title', 'Flash Deals – BazarBD')

@section('content')
<div class="max-w-7xl mx-auto px-4 py-8">
    @include('components.breadcrumb', ['items' => [['label' => 'Home', 'url' => '/'], ['label' => 'Flash Deals']]])

    <h1 class="text-3xl font-bold text-gray-900 mb-8">⚡ Flash Deals</h1>

    <!-- Live Now -->
    @if(isset($activeDeals) && $activeDeals->count())
    <section class="mb-12">
        <div class="flex items-center gap-3 mb-6">
            <h2 class="text-xl font-bold text-red-600">🔴 Live Now</h2>
            <span class="bg-red-100 text-red-600 text-xs font-semibold px-2 py-1 rounded-full animate-pulse">LIVE</span>
        </div>
        <div class="grid grid-cols-2 md:grid-cols-3 lg:grid-cols-4 gap-6">
            @foreach($activeDeals as $deal)
            <div class="bg-white rounded-xl shadow-sm border overflow-hidden group">
                <div class="relative">
                    @if($deal->product && $deal->product->images->count())
                        <img src="{{ asset('storage/' . $deal->product->images->first()->path) }}" alt="{{ $deal->product->name }}" class="w-full h-48 object-cover group-hover:scale-105 transition-transform duration-300">
                    @else
                        <div class="w-full h-48 bg-gray-100 flex items-center justify-center"><span class="text-4xl">📦</span></div>
                    @endif
                    <span class="absolute top-2 left-2 bg-red-600 text-white text-xs font-bold px-2 py-1 rounded">
                        -{{ $deal->product ? round((($deal->product->price - $deal->sale_price) / $deal->product->price) * 100) : 0 }}%
                    </span>
                </div>
                <div class="p-4">
                    <h3 class="font-semibold text-gray-800 text-sm truncate">{{ $deal->product->name ?? 'Product' }}</h3>
                    <div class="flex items-baseline gap-2 mt-1">
                        <span class="text-lg font-bold text-[var(--division-primary)]">৳{{ number_format($deal->sale_price) }}</span>
                        <span class="text-sm text-gray-400 line-through">৳{{ number_format($deal->product->price ?? 0) }}</span>
                    </div>
                    <!-- Stock Progress -->
                    <div class="mt-3">
                        @php
                            $soldPercent = $deal->stock_limit > 0 ? min(100, ($deal->sold_count / $deal->stock_limit) * 100) : 0;
                        @endphp
                        <div class="w-full bg-gray-200 rounded-full h-2">
                            <div class="bg-red-500 h-2 rounded-full transition-all" style="width: {{ $soldPercent }}%"></div>
                        </div>
                        <p class="text-xs text-gray-500 mt-1">{{ $deal->sold_count ?? 0 }}/{{ $deal->stock_limit ?? 0 }} sold</p>
                    </div>
                    <!-- Countdown -->
                    <div class="mt-3 text-center">
                        <div class="text-red-600 font-mono font-bold text-sm" data-countdown="{{ $deal->end_time ? $deal->end_time->toISOString() : '' }}">
                            <span data-cd-hours>00</span>:<span data-cd-minutes>00</span>:<span data-cd-seconds>00</span>
                        </div>
                    </div>
                    <a href="{{ route('products.show', $deal->product->slug ?? $deal->product_id) }}" class="block mt-3 text-center bg-[var(--division-primary)] text-white py-2 rounded-lg text-sm font-medium hover:opacity-90 transition">
                        Buy Now
                    </a>
                </div>
            </div>
            @endforeach
        </div>
    </section>
    @endif

    <!-- Coming Soon -->
    @if(isset($upcomingDeals) && $upcomingDeals->count())
    <section class="mb-12">
        <h2 class="text-xl font-bold text-gray-800 mb-6">🕐 Coming Soon</h2>
        <div class="grid grid-cols-2 md:grid-cols-3 lg:grid-cols-4 gap-6">
            @foreach($upcomingDeals as $deal)
            <div class="bg-white rounded-xl shadow-sm border overflow-hidden opacity-80">
                <div class="relative">
                    @if($deal->product && $deal->product->images->count())
                        <img src="{{ asset('storage/' . $deal->product->images->first()->path) }}" alt="{{ $deal->product->name ?? '' }}" class="w-full h-48 object-cover grayscale">
                    @else
                        <div class="w-full h-48 bg-gray-100 flex items-center justify-center"><span class="text-4xl">📦</span></div>
                    @endif
                    <span class="absolute top-2 left-2 bg-blue-600 text-white text-xs font-bold px-2 py-1 rounded">UPCOMING</span>
                </div>
                <div class="p-4">
                    <h3 class="font-semibold text-gray-800 text-sm truncate">{{ $deal->product->name ?? 'Product' }}</h3>
                    <div class="flex items-baseline gap-2 mt-1">
                        <span class="text-lg font-bold text-blue-600">৳{{ number_format($deal->sale_price) }}</span>
                        <span class="text-sm text-gray-400 line-through">৳{{ number_format($deal->product->price ?? 0) }}</span>
                    </div>
                    <p class="text-xs text-blue-600 mt-2 font-medium">Starts: {{ $deal->start_time ? $deal->start_time->format('M d, h:i A') : 'TBA' }}</p>
                    <div class="mt-2 text-center text-blue-600 font-mono text-sm" data-countdown="{{ $deal->start_time ? $deal->start_time->toISOString() : '' }}" data-countdown-expired="reload">
                        <span data-cd-days>00</span>d <span data-cd-hours>00</span>:<span data-cd-minutes>00</span>:<span data-cd-seconds>00</span>
                    </div>
                </div>
            </div>
            @endforeach
        </div>
    </section>
    @endif

    <!-- Ended -->
    @if(isset($endedDeals) && $endedDeals->count())
    <section>
        <h2 class="text-xl font-bold text-gray-400 mb-6">Ended Deals</h2>
        <div class="grid grid-cols-2 md:grid-cols-3 lg:grid-cols-4 gap-6 opacity-50">
            @foreach($endedDeals as $deal)
            <div class="bg-white rounded-xl shadow-sm border overflow-hidden">
                <div class="relative">
                    @if($deal->product && $deal->product->images->count())
                        <img src="{{ asset('storage/' . $deal->product->images->first()->path) }}" alt="{{ $deal->product->name ?? '' }}" class="w-full h-48 object-cover grayscale">
                    @else
                        <div class="w-full h-48 bg-gray-100 flex items-center justify-center"><span class="text-4xl">📦</span></div>
                    @endif
                    <span class="absolute top-2 left-2 bg-gray-600 text-white text-xs font-bold px-2 py-1 rounded">ENDED</span>
                </div>
                <div class="p-4">
                    <h3 class="font-semibold text-gray-500 text-sm truncate">{{ $deal->product->name ?? 'Product' }}</h3>
                    <p class="text-xs text-gray-400 mt-1">Ended {{ $deal->end_time ? $deal->end_time->diffForHumans() : '' }}</p>
                </div>
            </div>
            @endforeach
        </div>
    </section>
    @endif
</div>
@endsection

@section('scripts')
<script src="{{ asset('js/countdown.js') }}"></script>
@endsection
