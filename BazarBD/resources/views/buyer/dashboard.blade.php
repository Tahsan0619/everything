@extends('layouts.buyer')

@section('title', 'Dashboard – BazarBD')

@section('content')
<div class="space-y-6">
    <!-- Welcome -->
    <div class="bg-gradient-to-r from-[var(--division-primary)] to-[var(--division-accent)] rounded-xl p-6 text-white">
        <h1 class="text-2xl font-bold">Welcome back, {{ auth()->user()->name }}! 👋</h1>
        <p class="opacity-90 mt-1">Here's what's happening with your account.</p>
    </div>

    <!-- Stats -->
    <div class="grid grid-cols-2 lg:grid-cols-4 gap-4">
        @php
        $stats = [
            ['label' => 'Total Orders', 'value' => $totalOrders ?? 0, 'icon' => '📦', 'color' => 'blue'],
            ['label' => 'Wishlist Items', 'value' => $wishlistCount ?? 0, 'icon' => '❤️', 'color' => 'red'],
            ['label' => 'Pending Reviews', 'value' => $pendingReviews ?? 0, 'icon' => '⭐', 'color' => 'yellow'],
            ['label' => 'Loyalty Points', 'value' => $loyaltyPoints ?? 0, 'icon' => '🎯', 'color' => 'green'],
        ];
        @endphp
        @foreach($stats as $stat)
        <div class="bg-white rounded-xl shadow-sm border p-4">
            <div class="flex items-center justify-between mb-2">
                <span class="text-2xl">{{ $stat['icon'] }}</span>
            </div>
            <p class="text-2xl font-bold text-gray-800">{{ number_format($stat['value']) }}</p>
            <p class="text-sm text-gray-500">{{ $stat['label'] }}</p>
        </div>
        @endforeach
    </div>

    <!-- Recent Orders -->
    <div class="bg-white rounded-xl shadow-sm border">
        <div class="flex items-center justify-between p-4 border-b">
            <h2 class="font-bold text-gray-800">Recent Orders</h2>
            <a href="{{ route('buyer.orders.index') }}" class="text-sm text-[var(--division-primary)] hover:underline">View All →</a>
        </div>
        @if(isset($recentOrders) && $recentOrders->count())
        <div class="divide-y">
            @foreach($recentOrders as $order)
            <a href="{{ route('buyer.orders.show', $order->id) }}" class="flex items-center justify-between p-4 hover:bg-gray-50 transition">
                <div class="flex items-center gap-3">
                    <div class="w-10 h-10 bg-gray-100 rounded-lg flex items-center justify-center text-lg">📦</div>
                    <div>
                        <p class="font-medium text-gray-800">#{{ $order->order_number }}</p>
                        <p class="text-xs text-gray-500">{{ $order->created_at->format('M d, Y') }}</p>
                    </div>
                </div>
                <div class="text-right">
                    <p class="font-semibold text-gray-800">৳{{ number_format($order->total) }}</p>
                    @include('components.badge', ['text' => ucfirst($order->status), 'color' => match($order->status) { 'delivered' => 'green', 'shipped', 'in_transit' => 'blue', 'processing' => 'yellow', 'cancelled' => 'red', default => 'gray' }])
                </div>
            </a>
            @endforeach
        </div>
        @else
        <div class="p-6 text-center text-gray-500">
            <p>No orders yet. <a href="{{ route('products.index') }}" class="text-[var(--division-primary)] hover:underline">Start shopping!</a></p>
        </div>
        @endif
    </div>

    <div class="grid md:grid-cols-2 gap-6">
        <!-- Recent Notifications -->
        <div class="bg-white rounded-xl shadow-sm border">
            <div class="flex items-center justify-between p-4 border-b">
                <h2 class="font-bold text-gray-800">Notifications</h2>
                <a href="{{ route('buyer.notifications') }}" class="text-sm text-[var(--division-primary)] hover:underline">View All →</a>
            </div>
            @if(isset($notifications) && $notifications->count())
            <div class="divide-y max-h-64 overflow-y-auto">
                @foreach($notifications->take(5) as $notification)
                <div class="p-3 flex gap-3 {{ $notification->read_at ? '' : 'bg-blue-50' }}">
                    <div class="text-lg flex-shrink-0">🔔</div>
                    <div>
                        <p class="text-sm text-gray-800">{{ $notification->message }}</p>
                        <p class="text-xs text-gray-400">{{ $notification->created_at->diffForHumans() }}</p>
                    </div>
                </div>
                @endforeach
            </div>
            @else
            <div class="p-6 text-center text-gray-500 text-sm">No notifications</div>
            @endif
        </div>

        <!-- Quick Actions -->
        <div class="bg-white rounded-xl shadow-sm border p-4">
            <h2 class="font-bold text-gray-800 mb-4">Quick Actions</h2>
            <div class="grid grid-cols-2 gap-3">
                @php
                $actions = [
                    ['label' => 'My Orders', 'icon' => '📦', 'route' => 'buyer.orders.index'],
                    ['label' => 'Wishlist', 'icon' => '❤️', 'route' => 'buyer.wishlist'],
                    ['label' => 'Addresses', 'icon' => '📍', 'route' => 'buyer.addresses'],
                    ['label' => 'Reviews', 'icon' => '⭐', 'route' => 'buyer.reviews'],
                    ['label' => 'Loyalty Points', 'icon' => '🎯', 'route' => 'buyer.points'],
                    ['label' => 'Settings', 'icon' => '⚙️', 'route' => 'buyer.settings'],
                ];
                @endphp
                @foreach($actions as $action)
                <a href="{{ route($action['route']) }}" class="flex items-center gap-2 p-3 rounded-lg border hover:bg-gray-50 transition">
                    <span class="text-xl">{{ $action['icon'] }}</span>
                    <span class="text-sm font-medium text-gray-700">{{ $action['label'] }}</span>
                </a>
                @endforeach
            </div>
        </div>
    </div>
</div>
@endsection
