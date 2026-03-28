@extends('layouts.buyer')

@section('title', 'Order #' . ($order->order_number ?? '') . ' – BazarBD')

@section('content')
<div class="space-y-6">
    <div class="flex items-center justify-between">
        <div>
            <a href="{{ route('buyer.orders.index') }}" class="text-sm text-gray-500 hover:text-[var(--division-primary)]">← Back to Orders</a>
            <h1 class="text-2xl font-bold text-gray-900 mt-1">Order #{{ $order->order_number }}</h1>
        </div>
        @include('components.badge', ['text' => ucfirst(str_replace('_', ' ', $order->status)), 'color' => match($order->status) { 'delivered' => 'green', 'shipped', 'in_transit' => 'blue', 'processing' => 'yellow', 'cancelled' => 'red', default => 'gray' }])
    </div>

    <!-- Order Timeline -->
    <div class="bg-white rounded-xl shadow-sm border p-6">
        <h2 class="font-bold text-gray-800 mb-4">Order Status</h2>
        @php
        $statuses = ['pending', 'processing', 'shipped', 'in_transit', 'delivered'];
        $currentIndex = array_search($order->status, $statuses);
        if ($currentIndex === false) $currentIndex = -1;
        @endphp
        <div class="flex items-center justify-between">
            @foreach($statuses as $i => $s)
            <div class="flex flex-col items-center flex-1">
                <div class="w-8 h-8 rounded-full flex items-center justify-center text-sm font-bold {{ $i <= $currentIndex ? 'bg-green-500 text-white' : 'bg-gray-200 text-gray-500' }}">
                    @if($i < $currentIndex) ✓ @else {{ $i + 1 }} @endif
                </div>
                <p class="text-xs mt-1 {{ $i <= $currentIndex ? 'text-green-700 font-medium' : 'text-gray-400' }}">{{ ucfirst(str_replace('_', ' ', $s)) }}</p>
            </div>
            @if($i < count($statuses) - 1)
            <div class="flex-1 h-0.5 {{ $i < $currentIndex ? 'bg-green-500' : 'bg-gray-200' }} -mt-5"></div>
            @endif
            @endforeach
        </div>
    </div>

    <div class="grid lg:grid-cols-3 gap-6">
        <!-- Order Items -->
        <div class="lg:col-span-2 bg-white rounded-xl shadow-sm border">
            <h2 class="font-bold text-gray-800 p-4 border-b">Order Items</h2>
            <div class="divide-y">
                @foreach($order->items as $item)
                <div class="flex gap-4 p-4">
                    <div class="w-16 h-16 flex-shrink-0 rounded-lg overflow-hidden bg-gray-100">
                        @if($item->product && $item->product->primaryImage)
                            <img src="{{ asset('storage/' . $item->product->primaryImage->image_path) }}" alt="{{ $item->product->name }}" class="w-full h-full object-cover">
                        @else
                            <div class="w-full h-full flex items-center justify-center">📦</div>
                        @endif
                    </div>
                    <div class="flex-1">
                        <a href="{{ $item->product ? route('products.show', $item->product->slug) : '#' }}" class="font-medium text-gray-800 hover:text-[var(--division-primary)] transition">{{ $item->product->name ?? 'Product' }}</a>
                        @if($item->variant_info)
                        <p class="text-xs text-gray-500">{{ $item->variant_info }}</p>
                        @endif
                        <p class="text-sm text-gray-500 mt-1">{{ $item->quantity }} × ৳{{ number_format($item->price) }}</p>
                    </div>
                    <div class="text-right">
                        <p class="font-bold text-gray-800">৳{{ number_format($item->price * $item->quantity) }}</p>
                        @if($order->status === 'delivered' && !$item->reviewed)
                        <a href="{{ route('buyer.reviews.index') }}?product={{ $item->product_id }}" class="text-xs text-[var(--division-primary)] hover:underline">Write Review</a>
                        @endif
                    </div>
                </div>
                @endforeach
            </div>
        </div>

        <!-- Order Summary -->
        <div class="space-y-6">
            <div class="bg-white rounded-xl shadow-sm border p-4">
                <h3 class="font-bold text-gray-800 mb-3">Order Summary</h3>
                <div class="space-y-2 text-sm">
                    <div class="flex justify-between"><span class="text-gray-500">Subtotal</span><span>৳{{ number_format($order->subtotal) }}</span></div>
                    <div class="flex justify-between"><span class="text-gray-500">Shipping</span><span>৳{{ number_format($order->shipping_cost ?? 0) }}</span></div>
                    @if($order->discount > 0)
                    <div class="flex justify-between text-green-600"><span>Discount</span><span>-৳{{ number_format($order->discount) }}</span></div>
                    @endif
                    <div class="flex justify-between font-bold text-lg border-t pt-2"><span>Total</span><span>৳{{ number_format($order->total) }}</span></div>
                </div>
            </div>

            <div class="bg-white rounded-xl shadow-sm border p-4">
                <h3 class="font-bold text-gray-800 mb-3">Shipping Address</h3>
                <div class="text-sm text-gray-600">
                    <p class="font-medium text-gray-800">{{ $order->shipping_name ?? auth()->user()->name }}</p>
                    <p>{{ $order->shipping_address }}</p>
                    <p>{{ $order->shipping_city }}, {{ $order->shipping_district }}</p>
                    <p>{{ $order->shipping_phone }}</p>
                </div>
            </div>

            <div class="bg-white rounded-xl shadow-sm border p-4">
                <h3 class="font-bold text-gray-800 mb-3">Payment</h3>
                <div class="text-sm text-gray-600">
                    <p><span class="text-gray-500">Method:</span> {{ ucfirst(str_replace('_', ' ', $order->payment_method ?? 'N/A')) }}</p>
                    <p><span class="text-gray-500">Status:</span> {{ ucfirst($order->payment_status ?? 'pending') }}</p>
                    @if($order->transaction_id)
                    <p><span class="text-gray-500">Transaction ID:</span> {{ $order->transaction_id }}</p>
                    @endif
                </div>
            </div>

            <!-- Actions -->
            <div class="space-y-2">
                @if(in_array($order->status, ['shipped', 'in_transit']))
                <a href="{{ route('buyer.orders.track', $order->id) }}" class="block w-full bg-blue-600 text-white text-center py-2 rounded-lg hover:bg-blue-700 transition text-sm">Track Order</a>
                @endif
                @if($order->status === 'delivered')
                <a href="{{ route('buyer.orders.return', $order->id) }}" class="block w-full bg-red-50 text-red-700 text-center py-2 rounded-lg hover:bg-red-100 transition text-sm">Request Return</a>
                @endif
                @if($order->status === 'pending')
                <form method="POST" action="{{ route('buyer.orders.cancel', $order->id) }}" onsubmit="return confirm('Are you sure you want to cancel this order?')">
                    @csrf @method('PATCH')
                    <button type="submit" class="w-full bg-red-50 text-red-700 py-2 rounded-lg hover:bg-red-100 transition text-sm">Cancel Order</button>
                </form>
                @endif
            </div>
        </div>
    </div>
</div>
@endsection
