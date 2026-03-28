@extends('layouts.buyer')

@section('title', 'Return Order #' . ($order->order_number ?? '') . ' – BazarBD')

@section('content')
<div class="space-y-6">
    <div>
        <a href="{{ route('buyer.orders.show', $order->id) }}" class="text-sm text-gray-500 hover:text-[var(--division-primary)]">← Back to Order</a>
        <h1 class="text-2xl font-bold text-gray-900 mt-1">Return Request – #{{ $order->order_number }}</h1>
    </div>

    <div class="bg-yellow-50 border border-yellow-200 rounded-lg p-4">
        <p class="text-yellow-800 text-sm"><strong>Note:</strong> Returns are accepted within 7 days of delivery. Products must be unused and in original packaging.</p>
    </div>

    <div class="grid lg:grid-cols-3 gap-6">
        <div class="lg:col-span-2">
            <form method="POST" action="{{ route('buyer.orders.return.store', $order->id) }}" enctype="multipart/form-data" class="bg-white rounded-xl shadow-sm border p-6">
                @csrf

                <!-- Select Items to Return -->
                <h2 class="font-bold text-gray-800 mb-4">Select Items to Return</h2>
                <div class="space-y-3 mb-6">
                    @foreach($order->items as $item)
                    <label class="flex items-center gap-4 p-3 border rounded-lg cursor-pointer hover:bg-gray-50 transition">
                        <input type="checkbox" name="items[]" value="{{ $item->id }}" class="rounded border-gray-300 text-[var(--division-primary)] focus:ring-[var(--division-primary)]">
                        <div class="w-12 h-12 flex-shrink-0 rounded bg-gray-100 overflow-hidden">
                            @if($item->product && $item->product->primaryImage)
                                <img src="{{ asset('storage/' . $item->product->primaryImage->image_path) }}" class="w-full h-full object-cover">
                            @else
                                <div class="w-full h-full flex items-center justify-center">📦</div>
                            @endif
                        </div>
                        <div class="flex-1 min-w-0">
                            <p class="font-medium text-gray-800 text-sm line-clamp-1">{{ $item->product->name ?? 'Product' }}</p>
                            <p class="text-xs text-gray-500">Qty: {{ $item->quantity }} × ৳{{ number_format($item->price) }}</p>
                        </div>
                    </label>
                    @endforeach
                </div>
                @error('items') <p class="text-red-500 text-xs mb-4">{{ $message }}</p> @enderror

                <!-- Reason -->
                <div class="mb-4">
                    <label for="reason" class="block text-sm font-medium text-gray-700 mb-1">Return Reason</label>
                    <select name="reason" id="reason" required class="w-full border rounded-lg px-4 py-2.5 focus:ring-2 focus:ring-[var(--division-primary)] @error('reason') border-red-500 @enderror">
                        <option value="">Select a reason</option>
                        <option value="wrong_item" {{ old('reason') == 'wrong_item' ? 'selected' : '' }}>Wrong item received</option>
                        <option value="defective" {{ old('reason') == 'defective' ? 'selected' : '' }}>Defective / Damaged product</option>
                        <option value="not_as_described" {{ old('reason') == 'not_as_described' ? 'selected' : '' }}>Product not as described</option>
                        <option value="size_issue" {{ old('reason') == 'size_issue' ? 'selected' : '' }}>Size doesn't fit</option>
                        <option value="changed_mind" {{ old('reason') == 'changed_mind' ? 'selected' : '' }}>Changed my mind</option>
                        <option value="other" {{ old('reason') == 'other' ? 'selected' : '' }}>Other</option>
                    </select>
                    @error('reason') <p class="text-red-500 text-xs mt-1">{{ $message }}</p> @enderror
                </div>

                <!-- Description -->
                <div class="mb-4">
                    <label for="description" class="block text-sm font-medium text-gray-700 mb-1">Description</label>
                    <textarea name="description" id="description" rows="4" required
                        class="w-full border rounded-lg px-4 py-2.5 focus:ring-2 focus:ring-[var(--division-primary)] @error('description') border-red-500 @enderror"
                        placeholder="Please describe the issue in detail...">{{ old('description') }}</textarea>
                    @error('description') <p class="text-red-500 text-xs mt-1">{{ $message }}</p> @enderror
                </div>

                <!-- Photos -->
                <div class="mb-6">
                    <label class="block text-sm font-medium text-gray-700 mb-1">Upload Photos (Optional but recommended)</label>
                    <input type="file" name="photos[]" multiple accept="image/*"
                        class="w-full border rounded-lg px-4 py-2 text-sm @error('photos') border-red-500 @enderror">
                    <p class="text-xs text-gray-400 mt-1">Upload up to 5 photos. Max 5MB each.</p>
                    @error('photos') <p class="text-red-500 text-xs mt-1">{{ $message }}</p> @enderror
                    @error('photos.*') <p class="text-red-500 text-xs mt-1">{{ $message }}</p> @enderror
                </div>

                <button type="submit" class="w-full bg-red-600 text-white py-3 rounded-lg font-semibold hover:bg-red-700 transition">
                    Submit Return Request
                </button>
            </form>
        </div>

        <!-- Order Info -->
        <div class="space-y-4">
            <div class="bg-white rounded-xl shadow-sm border p-4">
                <h3 class="font-bold text-gray-800 mb-3">Order Info</h3>
                <div class="text-sm text-gray-600 space-y-2">
                    <p><span class="text-gray-500">Order:</span> #{{ $order->order_number }}</p>
                    <p><span class="text-gray-500">Ordered:</span> {{ $order->created_at->format('M d, Y') }}</p>
                    <p><span class="text-gray-500">Delivered:</span> {{ $order->delivered_at ? $order->delivered_at->format('M d, Y') : 'N/A' }}</p>
                    <p><span class="text-gray-500">Total:</span> ৳{{ number_format($order->total) }}</p>
                </div>
            </div>

            <div class="bg-white rounded-xl shadow-sm border p-4">
                <h3 class="font-bold text-gray-800 mb-3">Return Policy</h3>
                <ul class="text-xs text-gray-600 space-y-2">
                    <li>• 7-day return window from delivery</li>
                    <li>• Items must be unused & in original packaging</li>
                    <li>• Refund processed in 5-10 business days</li>
                    <li>• Return shipping is free for vendor errors</li>
                </ul>
                <a href="{{ route('return-policy') }}" class="text-xs text-[var(--division-primary)] hover:underline mt-2 inline-block">Full Return Policy →</a>
            </div>
        </div>
    </div>
</div>
@endsection
