@extends('layouts.app')

@section('title', 'Checkout – BazarBD')

@section('content')
<div class="max-w-5xl mx-auto px-4 py-8">
    @include('components.breadcrumb', ['items' => [['label' => 'Home', 'url' => '/'], ['label' => 'Cart', 'url' => route('cart.index')], ['label' => 'Checkout']]])

    <h1 class="text-3xl font-bold text-gray-900 mb-8">Checkout</h1>

    <!-- Multi-Step Navigation -->
    <div class="flex items-center justify-center mb-8" x-data id="checkout-steps">
        @foreach(['Shipping', 'Payment', 'Review'] as $i => $step)
        <div class="flex items-center">
            <div class="flex items-center gap-2 checkout-step" data-step="{{ $i + 1 }}">
                <div class="w-8 h-8 rounded-full flex items-center justify-center text-sm font-bold transition
                    {{ $i === 0 ? 'bg-[var(--division-primary)] text-white' : 'bg-gray-200 text-gray-500' }}" id="step-circle-{{ $i + 1 }}">
                    {{ $i + 1 }}
                </div>
                <span class="text-sm font-medium {{ $i === 0 ? 'text-[var(--division-primary)]' : 'text-gray-400' }}" id="step-label-{{ $i + 1 }}">{{ $step }}</span>
            </div>
            @if($i < 2)
            <div class="w-16 h-0.5 mx-2 bg-gray-200" id="step-line-{{ $i + 1 }}"></div>
            @endif
        </div>
        @endforeach
    </div>

    <form method="POST" action="{{ route('checkout.store') }}" id="checkout-form">
        @csrf

        <div class="grid lg:grid-cols-3 gap-8">
            <div class="lg:col-span-2">
                <!-- Step 1: Shipping -->
                <div id="step-1" class="checkout-panel">
                    <div class="bg-white rounded-xl shadow-sm border p-6">
                        <h2 class="font-bold text-gray-800 text-lg mb-4">Shipping Address</h2>

                        @if(isset($addresses) && $addresses->count())
                        <div class="space-y-3 mb-4">
                            @foreach($addresses as $address)
                            <label class="flex items-start gap-3 p-3 border rounded-lg cursor-pointer hover:bg-gray-50 transition">
                                <input type="radio" name="address_id" value="{{ $address->id }}" {{ $address->is_default ? 'checked' : '' }}
                                    class="mt-1 text-[var(--division-primary)] focus:ring-[var(--division-primary)]">
                                <div>
                                    <p class="font-medium text-gray-800">{{ $address->name }} <span class="text-xs text-gray-400">({{ ucfirst($address->type) }})</span></p>
                                    <p class="text-sm text-gray-600">{{ $address->address_line_1 }}, {{ $address->city }}</p>
                                    <p class="text-sm text-gray-600">{{ $address->phone }}</p>
                                </div>
                            </label>
                            @endforeach
                        </div>
                        @endif

                        <div class="border-t pt-4 mt-4" x-data="{ showNew: {{ (isset($addresses) && $addresses->count()) ? 'false' : 'true' }} }">
                            @if(isset($addresses) && $addresses->count())
                            <button type="button" @click="showNew = !showNew" class="text-sm text-[var(--division-primary)] hover:underline mb-4">+ Use a different address</button>
                            @endif

                            <div x-show="showNew" x-collapse>
                                <div class="grid md:grid-cols-2 gap-4">
                                    <div>
                                        <label class="block text-sm font-medium text-gray-700 mb-1">Full Name</label>
                                        <input type="text" name="shipping_name" value="{{ old('shipping_name', auth()->user()->name) }}"
                                            class="w-full border rounded-lg px-3 py-2 text-sm @error('shipping_name') border-red-500 @enderror">
                                        @error('shipping_name') <p class="text-red-500 text-xs mt-1">{{ $message }}</p> @enderror
                                    </div>
                                    <div>
                                        <label class="block text-sm font-medium text-gray-700 mb-1">Phone</label>
                                        <input type="tel" name="shipping_phone" value="{{ old('shipping_phone', auth()->user()->phone) }}"
                                            class="w-full border rounded-lg px-3 py-2 text-sm @error('shipping_phone') border-red-500 @enderror">
                                        @error('shipping_phone') <p class="text-red-500 text-xs mt-1">{{ $message }}</p> @enderror
                                    </div>
                                    <div class="md:col-span-2">
                                        <label class="block text-sm font-medium text-gray-700 mb-1">Address</label>
                                        <input type="text" name="shipping_address" value="{{ old('shipping_address') }}" placeholder="House/Flat, Road, Area"
                                            class="w-full border rounded-lg px-3 py-2 text-sm @error('shipping_address') border-red-500 @enderror">
                                        @error('shipping_address') <p class="text-red-500 text-xs mt-1">{{ $message }}</p> @enderror
                                    </div>
                                    <div>
                                        <label class="block text-sm font-medium text-gray-700 mb-1">Division</label>
                                        <select name="shipping_division" id="checkout_division" class="w-full border rounded-lg px-3 py-2 text-sm">
                                            <option value="">Select</option>
                                            @foreach(['Dhaka', 'Chattogram', 'Rajshahi', 'Khulna', 'Sylhet', 'Barishal', 'Rangpur', 'Mymensingh'] as $div)
                                            <option value="{{ $div }}" {{ old('shipping_division') == $div ? 'selected' : '' }}>{{ $div }}</option>
                                            @endforeach
                                        </select>
                                    </div>
                                    <div>
                                        <label class="block text-sm font-medium text-gray-700 mb-1">District</label>
                                        <select name="shipping_district" id="checkout_district" class="w-full border rounded-lg px-3 py-2 text-sm">
                                            <option value="">Select</option>
                                        </select>
                                    </div>
                                    <div>
                                        <label class="block text-sm font-medium text-gray-700 mb-1">City</label>
                                        <input type="text" name="shipping_city" value="{{ old('shipping_city') }}" class="w-full border rounded-lg px-3 py-2 text-sm">
                                    </div>
                                    <div>
                                        <label class="block text-sm font-medium text-gray-700 mb-1">Postal Code</label>
                                        <input type="text" name="shipping_postal" value="{{ old('shipping_postal') }}" class="w-full border rounded-lg px-3 py-2 text-sm">
                                    </div>
                                </div>
                            </div>
                        </div>

                        <!-- Delivery Notes -->
                        <div class="mt-4">
                            <label class="block text-sm font-medium text-gray-700 mb-1">Delivery Notes (Optional)</label>
                            <textarea name="notes" rows="2" class="w-full border rounded-lg px-3 py-2 text-sm" placeholder="Special instructions for delivery...">{{ old('notes') }}</textarea>
                        </div>

                        <button type="button" onclick="goToStep(2)" class="mt-4 bg-[var(--division-primary)] text-white px-6 py-2.5 rounded-lg hover:opacity-90 transition">Continue to Payment →</button>
                    </div>
                </div>

                <!-- Step 2: Payment -->
                <div id="step-2" class="checkout-panel hidden">
                    <div class="bg-white rounded-xl shadow-sm border p-6">
                        <h2 class="font-bold text-gray-800 text-lg mb-4">Payment Method</h2>

                        <div class="space-y-3">
                            @php
                            $methods = [
                                ['value' => 'bkash', 'label' => 'bKash', 'icon' => '📱', 'desc' => 'Pay with bKash mobile wallet'],
                                ['value' => 'nagad', 'label' => 'Nagad', 'icon' => '📱', 'desc' => 'Pay with Nagad mobile wallet'],
                                ['value' => 'sslcommerz', 'label' => 'Card / Net Banking', 'icon' => '💳', 'desc' => 'Credit/Debit card via SSLCommerz'],
                                ['value' => 'cod', 'label' => 'Cash on Delivery', 'icon' => '💵', 'desc' => 'Pay when you receive your order'],
                            ];
                            @endphp
                            @foreach($methods as $method)
                            <label class="flex items-center gap-4 p-4 border rounded-lg cursor-pointer hover:bg-gray-50 transition">
                                <input type="radio" name="payment_method" value="{{ $method['value'] }}" {{ old('payment_method', 'cod') == $method['value'] ? 'checked' : '' }}
                                    class="text-[var(--division-primary)] focus:ring-[var(--division-primary)]">
                                <span class="text-2xl">{{ $method['icon'] }}</span>
                                <div>
                                    <p class="font-medium text-gray-800">{{ $method['label'] }}</p>
                                    <p class="text-xs text-gray-500">{{ $method['desc'] }}</p>
                                </div>
                            </label>
                            @endforeach
                        </div>
                        @error('payment_method') <p class="text-red-500 text-xs mt-2">{{ $message }}</p> @enderror

                        <!-- Coupon -->
                        <div class="mt-6 pt-4 border-t">
                            <label class="block text-sm font-medium text-gray-700 mb-1">Coupon Code</label>
                            <div class="flex gap-2">
                                <input type="text" name="coupon_code" value="{{ old('coupon_code') }}" placeholder="Enter coupon code" class="flex-1 border rounded-lg px-3 py-2 text-sm">
                                <button type="button" onclick="applyCoupon()" class="bg-gray-800 text-white px-4 py-2 rounded-lg text-sm hover:bg-gray-700 transition">Apply</button>
                            </div>
                        </div>

                        <div class="flex gap-2 mt-4">
                            <button type="button" onclick="goToStep(1)" class="bg-gray-100 text-gray-700 px-6 py-2.5 rounded-lg hover:bg-gray-200 transition">← Back</button>
                            <button type="button" onclick="goToStep(3)" class="bg-[var(--division-primary)] text-white px-6 py-2.5 rounded-lg hover:opacity-90 transition">Review Order →</button>
                        </div>
                    </div>
                </div>

                <!-- Step 3: Review -->
                <div id="step-3" class="checkout-panel hidden">
                    <div class="bg-white rounded-xl shadow-sm border p-6">
                        <h2 class="font-bold text-gray-800 text-lg mb-4">Review Your Order</h2>

                        <!-- Summary of items -->
                        @if(isset($cartItems))
                        <div class="divide-y mb-4">
                            @foreach($cartItems as $item)
                            <div class="flex items-center gap-3 py-3">
                                <div class="w-12 h-12 rounded bg-gray-100 overflow-hidden flex-shrink-0">
                                    @if($item->product->primaryImage)
                                        <img src="{{ asset('storage/' . $item->product->primaryImage->image_path) }}" class="w-full h-full object-cover">
                                    @else
                                        <div class="w-full h-full flex items-center justify-center text-lg">📦</div>
                                    @endif
                                </div>
                                <div class="flex-1 min-w-0">
                                    <p class="text-sm font-medium text-gray-800 line-clamp-1">{{ $item->product->name }}</p>
                                    <p class="text-xs text-gray-500">Qty: {{ $item->quantity }}</p>
                                </div>
                                <p class="font-semibold text-sm">৳{{ number_format(($item->product->sale_price ?? $item->product->price) * $item->quantity) }}</p>
                            </div>
                            @endforeach
                        </div>
                        @endif

                        <div class="bg-yellow-50 border border-yellow-200 rounded-lg p-3 mb-4">
                            <p class="text-yellow-800 text-sm">Please review your order carefully before placing it.</p>
                        </div>

                        <div class="flex gap-2">
                            <button type="button" onclick="goToStep(2)" class="bg-gray-100 text-gray-700 px-6 py-2.5 rounded-lg hover:bg-gray-200 transition">← Back</button>
                            <button type="submit" class="flex-1 bg-[var(--division-primary)] text-white py-3 rounded-lg font-semibold hover:opacity-90 transition">Place Order</button>
                        </div>
                    </div>
                </div>
            </div>

            <!-- Order Summary Sidebar -->
            <div>
                <div class="bg-white rounded-xl shadow-sm border p-4 sticky top-24">
                    <h3 class="font-bold text-gray-800 mb-4">Order Summary</h3>
                    <div class="space-y-2 text-sm">
                        <div class="flex justify-between text-gray-600">
                            <span>Subtotal</span>
                            <span>৳{{ number_format($subtotal ?? 0) }}</span>
                        </div>
                        <div class="flex justify-between text-gray-600">
                            <span>Shipping</span>
                            <span>৳{{ number_format($shipping ?? 0) }}</span>
                        </div>
                        <div id="discount-row" class="flex justify-between text-green-600 {{ ($discount ?? 0) > 0 ? '' : 'hidden' }}">
                            <span>Discount</span>
                            <span>-৳<span id="discount-amount">{{ number_format($discount ?? 0) }}</span></span>
                        </div>
                        <div class="border-t pt-2 flex justify-between font-bold text-lg">
                            <span>Total</span>
                            <span>৳{{ number_format(($subtotal ?? 0) + ($shipping ?? 0) - ($discount ?? 0)) }}</span>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </form>
</div>

<script src="{{ asset('js/checkout.js') }}"></script>
@endsection
