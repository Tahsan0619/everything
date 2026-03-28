@extends('layouts.buyer')

@section('title', 'Loyalty Points – BazarBD')

@section('content')
<div class="space-y-6">
    <h1 class="text-2xl font-bold text-gray-900">Loyalty Points</h1>

    <!-- Points Balance -->
    <div class="bg-gradient-to-r from-[var(--division-primary)] to-[var(--division-accent)] rounded-xl p-6 text-white">
        <div class="flex items-center justify-between">
            <div>
                <p class="opacity-90 text-sm">Available Points</p>
                <p class="text-4xl font-bold mt-1">{{ number_format($totalPoints ?? 0) }}</p>
                <p class="opacity-75 text-sm mt-1">≈ ৳{{ number_format(($totalPoints ?? 0) * 0.1) }} value</p>
            </div>
            <div class="text-6xl opacity-50">🎯</div>
        </div>
    </div>

    <!-- How it Works -->
    <div class="bg-white rounded-xl shadow-sm border p-6">
        <h2 class="font-bold text-gray-800 mb-4">How It Works</h2>
        <div class="grid grid-cols-3 gap-4 text-center">
            <div>
                <div class="w-12 h-12 bg-blue-100 rounded-full flex items-center justify-center mx-auto mb-2"><span class="text-xl">🛒</span></div>
                <p class="text-sm font-medium text-gray-800">Shop</p>
                <p class="text-xs text-gray-500">Earn 1 point per ৳100 spent</p>
            </div>
            <div>
                <div class="w-12 h-12 bg-green-100 rounded-full flex items-center justify-center mx-auto mb-2"><span class="text-xl">📈</span></div>
                <p class="text-sm font-medium text-gray-800">Accumulate</p>
                <p class="text-xs text-gray-500">Points never expire while active</p>
            </div>
            <div>
                <div class="w-12 h-12 bg-yellow-100 rounded-full flex items-center justify-center mx-auto mb-2"><span class="text-xl">🎁</span></div>
                <p class="text-sm font-medium text-gray-800">Redeem</p>
                <p class="text-xs text-gray-500">Use points at checkout for discounts</p>
            </div>
        </div>
    </div>

    <!-- Points History -->
    <div class="bg-white rounded-xl shadow-sm border">
        <h2 class="font-bold text-gray-800 p-4 border-b">Points History</h2>
        @if(isset($pointsHistory) && $pointsHistory->count())
        <div class="divide-y">
            @foreach($pointsHistory as $point)
            <div class="flex items-center justify-between p-4">
                <div class="flex items-center gap-3">
                    <div class="w-10 h-10 rounded-full flex items-center justify-center {{ $point->points > 0 ? 'bg-green-100 text-green-600' : 'bg-red-100 text-red-600' }}">
                        {{ $point->points > 0 ? '+' : '-' }}
                    </div>
                    <div>
                        <p class="font-medium text-gray-800 text-sm">{{ $point->description }}</p>
                        <p class="text-xs text-gray-400">{{ $point->created_at->format('M d, Y h:i A') }}</p>
                    </div>
                </div>
                <span class="font-bold {{ $point->points > 0 ? 'text-green-600' : 'text-red-600' }}">
                    {{ $point->points > 0 ? '+' : '' }}{{ number_format($point->points) }}
                </span>
            </div>
            @endforeach
        </div>
        <div class="p-4 border-t">{{ $pointsHistory->links() }}</div>
        @else
        <div class="p-6 text-center text-gray-500 text-sm">
            No points history yet. Start shopping to earn points!
        </div>
        @endif
    </div>
</div>
@endsection
