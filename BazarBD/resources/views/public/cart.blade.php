@extends('layouts.app')

@section('title', 'Shopping Cart – BazarBD')

@section('content')
<div class="max-w-7xl mx-auto px-4 py-8">
    @include('components.breadcrumb', ['items' => [['label' => 'Home', 'url' => '/'], ['label' => 'Shopping Cart']]])

    <h1 class="text-3xl font-bold text-gray-900 mb-8">Shopping Cart</h1>

    @if(isset($cartItems) && count($cartItems) > 0)
    <div class="grid lg:grid-cols-3 gap-8">
        <!-- Cart Items -->
        <div class="lg:col-span-2 space-y-6">
            @php $groupedByVendor = collect($cartItems)->groupBy(fn($item) => $item->product->vendor->id ?? 0); @endphp

            @foreach($groupedByVendor as $vendorId => $items)
            <div class="bg-white rounded-xl shadow-sm border overflow-hidden">
                <!-- Vendor Header -->
                <div class="bg-gray-50 px-4 py-3 border-b flex items-center gap-2">
                    <span class="w-6 h-6 bg-[var(--division-primary)] text-white rounded-full flex items-center justify-center text-xs font-bold">
                        {{ strtoupper(substr($items->first()->product->vendor->store_name ?? 'S', 0, 1)) }}
                    </span>
                    <span class="font-semibold text-gray-800 text-sm">{{ $items->first()->product->vendor->store_name ?? 'BazarBD Seller' }}</span>
                </div>

                <!-- Items -->
                <div class="divide-y">
                    @foreach($items as $item)
                    <div class="p-4 flex gap-4" id="cart-item-{{ $item->id }}">
                        <!-- Product Image -->
                        <div class="w-20 h-20 flex-shrink-0 rounded-lg overflow-hidden bg-gray-100">
                            @if($item->product->primaryImage)
                                <img src="{{ asset('storage/' . $item->product->primaryImage->image_path) }}" alt="{{ $item->product->name }}" class="w-full h-full object-cover">
                            @else
                                <div class="w-full h-full flex items-center justify-center text-2xl">📦</div>
                            @endif
                        </div>

                        <!-- Details -->
                        <div class="flex-1 min-w-0">
                            <a href="{{ route('products.show', $item->product->slug) }}" class="font-semibold text-gray-800 hover:text-[var(--division-primary)] transition line-clamp-1">{{ $item->product->name }}</a>
                            @if($item->variant)
                            <p class="text-xs text-gray-500 mt-0.5">{{ $item->variant->name }}: {{ $item->variant->value }}</p>
                            @endif
                            <div class="flex items-center gap-2 mt-1">
                                <span class="text-lg font-bold text-[var(--division-primary)]">৳{{ number_format($item->product->sale_price ?? $item->product->price) }}</span>
                                @if($item->product->sale_price && $item->product->sale_price < $item->product->price)
                                <span class="text-sm text-gray-400 line-through">৳{{ number_format($item->product->price) }}</span>
                                @endif
                            </div>

                            <div class="flex items-center justify-between mt-2">
                                <!-- Quantity Controls -->
                                <div class="flex items-center border rounded-lg">
                                    <button onclick="updateCartQuantity({{ $item->id }}, {{ $item->quantity - 1 }})" class="px-3 py-1 text-gray-500 hover:bg-gray-100 transition {{ $item->quantity <= 1 ? 'opacity-50' : '' }}" {{ $item->quantity <= 1 ? 'disabled' : '' }}>−</button>
                                    <span class="px-3 py-1 text-sm font-medium border-x" id="qty-{{ $item->id }}">{{ $item->quantity }}</span>
                                    <button onclick="updateCartQuantity({{ $item->id }}, {{ $item->quantity + 1 }})" class="px-3 py-1 text-gray-500 hover:bg-gray-100 transition">+</button>
                                </div>

                                <!-- Remove -->
                                <button onclick="removeFromCart({{ $item->id }})" class="text-red-500 text-sm hover:underline flex items-center gap-1">
                                    <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 7l-.867 12.142A2 2 0 0116.138 21H7.862a2 2 0 01-1.995-1.858L5 7m5 4v6m4-6v6m1-10V4a1 1 0 00-1-1h-4a1 1 0 00-1 1v3M4 7h16"/></svg>
                                    Remove
                                </button>
                            </div>
                        </div>

                        <!-- Item Total -->
                        <div class="text-right flex-shrink-0">
                            <p class="font-bold text-gray-800">৳{{ number_format(($item->product->sale_price ?? $item->product->price) * $item->quantity) }}</p>
                        </div>
                    </div>
                    @endforeach
                </div>

                <!-- Vendor Coupon -->
                <div class="bg-gray-50 px-4 py-3 border-t">
                    <form action="{{ route('cart.apply-coupon') }}" method="POST" class="flex gap-2">
                        @csrf
                        <input type="hidden" name="vendor_id" value="{{ $vendorId }}">
                        <input type="text" name="coupon_code" placeholder="Vendor coupon code" class="flex-1 border rounded-lg px-3 py-2 text-sm focus:ring-2 focus:ring-[var(--division-primary)] focus:border-transparent">
                        <button type="submit" class="bg-gray-800 text-white px-4 py-2 rounded-lg text-sm hover:bg-gray-700 transition">Apply</button>
                    </form>
                </div>
            </div>
            @endforeach
        </div>

        <!-- Order Summary -->
        <div>
            <div class="bg-white rounded-xl shadow-sm border p-6 sticky top-24">
                <h2 class="font-bold text-gray-800 text-lg mb-4">Order Summary</h2>

                <div class="space-y-3 text-sm">
                    <div class="flex justify-between text-gray-600">
                        <span>Subtotal ({{ collect($cartItems)->sum('quantity') }} items)</span>
                        <span>৳{{ number_format(collect($cartItems)->sum(fn($item) => ($item->product->sale_price ?? $item->product->price) * $item->quantity)) }}</span>
                    </div>

                    @if(isset($discount) && $discount > 0)
                    <div class="flex justify-between text-green-600">
                        <span>Discount</span>
                        <span>-৳{{ number_format($discount) }}</span>
                    </div>
                    @endif

                    <div class="flex justify-between text-gray-600">
                        <span>Shipping</span>
                        <span class="text-gray-400">Calculated at checkout</span>
                    </div>

                    <div class="border-t pt-3 flex justify-between font-bold text-gray-900 text-lg">
                        <span>Estimated Total</span>
                        <span>৳{{ number_format(collect($cartItems)->sum(fn($item) => ($item->product->sale_price ?? $item->product->price) * $item->quantity) - ($discount ?? 0)) }}</span>
                    </div>
                </div>

                <a href="{{ route('checkout.index') }}" class="block w-full bg-[var(--division-primary)] text-white text-center py-3 rounded-lg mt-6 hover:opacity-90 transition font-semibold">
                    Proceed to Checkout
                </a>

                <a href="{{ route('products.index') }}" class="block text-center text-sm text-gray-500 hover:text-[var(--division-primary)] mt-3 transition">
                    Continue Shopping →
                </a>

                <!-- Accepted Payments -->
                <div class="mt-6 pt-4 border-t">
                    <p class="text-xs text-gray-400 mb-2">Accepted Payment Methods</p>
                    <div class="flex flex-wrap gap-2">
                        @foreach(['bKash', 'Nagad', 'SSL', 'COD'] as $method)
                        <span class="bg-gray-100 text-gray-600 text-xs px-2 py-1 rounded">{{ $method }}</span>
                        @endforeach
                    </div>
                </div>
            </div>
        </div>
    </div>
    @else
        <div class="text-center py-16">
            <div class="text-6xl mb-4">🛒</div>
            <h2 class="text-2xl font-bold text-gray-800 mb-2">Your cart is empty</h2>
            <p class="text-gray-500 mb-6">Looks like you haven't added any items to your cart yet.</p>
            <a href="{{ route('products.index') }}" class="inline-block bg-[var(--division-primary)] text-white px-8 py-3 rounded-lg hover:opacity-90 transition font-semibold">Start Shopping</a>
        </div>
    @endif
</div>

<script src="{{ asset('js/cart.js') }}"></script>
@endsection
