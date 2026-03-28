@extends('layouts.app')

@section('title', 'Order Confirmed – BazarBD')

@section('content')
<div class="max-w-2xl mx-auto px-4 py-16 text-center">
    <div class="bg-white rounded-xl shadow-sm border p-8">
        <div class="w-20 h-20 bg-green-100 rounded-full flex items-center justify-center mx-auto mb-4">
            <svg class="w-10 h-10 text-green-500" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M5 13l4 4L19 7"/></svg>
        </div>

        <h1 class="text-3xl font-bold text-gray-900 mb-2">Order Confirmed! 🎉</h1>
        <p class="text-gray-500 mb-6">Thank you for your order. We've sent a confirmation to your email.</p>

        @if(isset($order))
        <div class="bg-gray-50 rounded-lg p-4 mb-6 inline-block">
            <p class="text-sm text-gray-500">Order Number</p>
            <p class="text-2xl font-bold text-gray-800">#{{ $order->order_number }}</p>
        </div>

        <div class="text-sm text-gray-600 space-y-1 mb-6">
            <p>Payment: {{ ucfirst(str_replace('_', ' ', $order->payment_method)) }}</p>
            <p>Total: <strong>৳{{ number_format($order->total) }}</strong></p>
            @if($order->payment_method === 'cod')
            <p class="text-yellow-600">💵 Cash on Delivery – Please keep exact change ready.</p>
            @endif
        </div>
        @endif

        <div class="flex flex-col sm:flex-row gap-3 justify-center">
            <a href="{{ isset($order) ? route('buyer.orders.show', $order->id) : route('buyer.orders.index') }}" class="bg-[var(--division-primary)] text-white px-6 py-2.5 rounded-lg hover:opacity-90 transition">View Order Details</a>
            <a href="{{ route('products.index') }}" class="bg-gray-100 text-gray-700 px-6 py-2.5 rounded-lg hover:bg-gray-200 transition">Continue Shopping</a>
        </div>
    </div>
</div>
@endsection
