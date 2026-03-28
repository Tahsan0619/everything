@extends('layouts.admin')

@section('title', 'Coupons – BazarBD Admin')

@section('content')
<div class="space-y-6">
    <h1 class="text-2xl font-bold text-gray-900">Platform Coupons</h1>

    @include('components.flash-message')

    <!-- Create Coupon -->
    <div class="bg-white rounded-xl shadow-sm border p-6" x-data="{ open: false }">
        <div class="flex items-center justify-between mb-4">
            <h2 class="font-bold text-gray-800">Create Coupon</h2>
            <button @click="open = !open" class="text-sm text-indigo-600 hover:underline" x-text="open ? 'Close' : '+ New Coupon'"></button>
        </div>
        <form method="POST" action="{{ route('admin.coupons.store') }}" x-show="open" x-cloak class="space-y-4">
            @csrf
            <div class="grid md:grid-cols-3 gap-4">
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Coupon Code</label>
                    <input type="text" name="code" value="{{ old('code') }}" required class="w-full border rounded-lg px-4 py-2.5 uppercase @error('code') border-red-500 @enderror" placeholder="SAVE20">
                    @error('code') <p class="text-red-500 text-xs mt-1">{{ $message }}</p> @enderror
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Discount Type</label>
                    <select name="discount_type" class="w-full border rounded-lg px-4 py-2.5">
                        <option value="percentage" {{ old('discount_type') == 'percentage' ? 'selected' : '' }}>Percentage (%)</option>
                        <option value="fixed" {{ old('discount_type') == 'fixed' ? 'selected' : '' }}>Fixed Amount (৳)</option>
                    </select>
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Discount Value</label>
                    <input type="number" name="discount_value" value="{{ old('discount_value') }}" required min="1" step="0.01" class="w-full border rounded-lg px-4 py-2.5 @error('discount_value') border-red-500 @enderror">
                    @error('discount_value') <p class="text-red-500 text-xs mt-1">{{ $message }}</p> @enderror
                </div>
            </div>
            <div class="grid md:grid-cols-3 gap-4">
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Minimum Order (৳)</label>
                    <input type="number" name="min_order" value="{{ old('min_order', 0) }}" min="0" class="w-full border rounded-lg px-4 py-2.5">
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Max Discount (৳)</label>
                    <input type="number" name="max_discount" value="{{ old('max_discount') }}" min="0" class="w-full border rounded-lg px-4 py-2.5" placeholder="Leave empty for no cap">
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Usage Limit</label>
                    <input type="number" name="usage_limit" value="{{ old('usage_limit') }}" min="1" class="w-full border rounded-lg px-4 py-2.5" placeholder="Default: Unlimited">
                </div>
            </div>
            <div class="grid md:grid-cols-2 gap-4">
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Valid From</label>
                    <input type="datetime-local" name="starts_at" value="{{ old('starts_at') }}" required class="w-full border rounded-lg px-4 py-2.5">
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Valid Until</label>
                    <input type="datetime-local" name="expires_at" value="{{ old('expires_at') }}" required class="w-full border rounded-lg px-4 py-2.5">
                </div>
            </div>
            <div>
                <label class="block text-sm font-medium text-gray-700 mb-1">Scope</label>
                <select name="scope" class="w-full border rounded-lg px-4 py-2.5 md:w-1/3">
                    <option value="global" {{ old('scope') == 'global' ? 'selected' : '' }}>Global (All products)</option>
                    <option value="category" {{ old('scope') == 'category' ? 'selected' : '' }}>Specific Category</option>
                </select>
            </div>
            <button type="submit" class="bg-indigo-600 text-white px-6 py-2.5 rounded-lg text-sm font-semibold hover:bg-indigo-700 transition">Create Coupon</button>
        </form>
    </div>

    <!-- Active Coupons -->
    <div class="bg-white rounded-xl shadow-sm border overflow-hidden">
        <h2 class="font-bold text-gray-800 px-6 pt-6 pb-3">All Coupons</h2>
        <div class="overflow-x-auto">
            <table class="w-full text-sm">
                <thead class="bg-gray-50 text-gray-500 text-xs uppercase">
                    <tr>
                        <th class="px-6 py-3 text-left">Code</th>
                        <th class="px-6 py-3 text-left">Discount</th>
                        <th class="px-6 py-3 text-left">Min Order</th>
                        <th class="px-6 py-3 text-left">Usage</th>
                        <th class="px-6 py-3 text-left">Validity</th>
                        <th class="px-6 py-3 text-left">Status</th>
                        <th class="px-6 py-3 text-left">Actions</th>
                    </tr>
                </thead>
                <tbody class="divide-y">
                    @forelse($coupons ?? [] as $coupon)
                    <tr class="hover:bg-gray-50">
                        <td class="px-6 py-4 font-semibold">{{ $coupon->code }}</td>
                        <td class="px-6 py-4">
                            @if($coupon->discount_type === 'percentage')
                                {{ $coupon->discount_value }}%
                                @if($coupon->max_discount) <span class="text-xs text-gray-400">(max ৳{{ number_format($coupon->max_discount) }})</span> @endif
                            @else
                                ৳{{ number_format($coupon->discount_value) }}
                            @endif
                        </td>
                        <td class="px-6 py-4">৳{{ number_format($coupon->min_order ?? 0) }}</td>
                        <td class="px-6 py-4">{{ $coupon->used_count ?? 0 }} / {{ $coupon->usage_limit ?? '∞' }}</td>
                        <td class="px-6 py-4 text-xs">
                            <div>{{ \Carbon\Carbon::parse($coupon->starts_at)->format('d M Y') }}</div>
                            <div class="text-gray-400">to {{ \Carbon\Carbon::parse($coupon->expires_at)->format('d M Y') }}</div>
                        </td>
                        <td class="px-6 py-4">
                            @if($coupon->expires_at && now()->gt($coupon->expires_at))
                                <span class="px-2 py-0.5 rounded-full text-xs bg-gray-100 text-gray-600">Expired</span>
                            @elseif($coupon->is_active)
                                <span class="px-2 py-0.5 rounded-full text-xs bg-green-100 text-green-700">Active</span>
                            @else
                                <span class="px-2 py-0.5 rounded-full text-xs bg-yellow-100 text-yellow-700">Disabled</span>
                            @endif
                        </td>
                        <td class="px-6 py-4 flex gap-2">
                            <form method="POST" action="{{ route('admin.coupons.toggle', $coupon) }}">@csrf @method('PATCH')
                                <button class="text-sm text-indigo-600 hover:underline">{{ $coupon->is_active ? 'Disable' : 'Enable' }}</button>
                            </form>
                            <form method="POST" action="{{ route('admin.coupons.destroy', $coupon) }}" onsubmit="return confirm('Delete coupon?')">@csrf @method('DELETE')
                                <button class="text-sm text-red-500 hover:underline">Delete</button>
                            </form>
                        </td>
                    </tr>
                    @empty
                    <tr><td colspan="7" class="px-6 py-12 text-center text-gray-400">No coupons created yet.</td></tr>
                    @endforelse
                </tbody>
            </table>
        </div>
        @if(isset($coupons) && $coupons->hasPages())
        <div class="px-6 py-4 border-t">{{ $coupons->links() }}</div>
        @endif
    </div>
</div>
@endsection
