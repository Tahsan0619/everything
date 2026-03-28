@extends('layouts.admin')

@section('title', 'Commissions – BazarBD Admin')

@section('content')
<div class="space-y-6">
    <h1 class="text-2xl font-bold text-gray-900">Commission Management</h1>

    @include('components.flash-message')

    <!-- Summary -->
    <div class="grid md:grid-cols-3 gap-4">
        <div class="bg-white rounded-xl shadow-sm border p-5">
            <p class="text-sm text-gray-500">Total Commission Earned</p>
            <p class="text-2xl font-bold text-gray-900 mt-1">৳{{ number_format($totalCommission ?? 0, 2) }}</p>
        </div>
        <div class="bg-white rounded-xl shadow-sm border p-5">
            <p class="text-sm text-gray-500">This Month</p>
            <p class="text-2xl font-bold text-gray-900 mt-1">৳{{ number_format($thisMonthCommission ?? 0, 2) }}</p>
        </div>
        <div class="bg-white rounded-xl shadow-sm border p-5">
            <p class="text-sm text-gray-500">Default Rate</p>
            <p class="text-2xl font-bold text-gray-900 mt-1">{{ $defaultRate ?? 10 }}%</p>
        </div>
    </div>

    <!-- Default Rate -->
    <div class="bg-white rounded-xl shadow-sm border p-6">
        <h2 class="font-bold text-gray-800 mb-4">Default Commission Rate</h2>
        <form method="POST" action="{{ route('admin.commissions.updateDefault') }}" class="flex gap-3 items-end">
            @csrf @method('PUT')
            <div>
                <label class="text-xs text-gray-500">Rate (%)</label>
                <input type="number" name="default_rate" value="{{ old('default_rate', $defaultRate ?? 10) }}" min="0" max="100" step="0.1" class="border rounded-lg px-4 py-2.5 w-32">
            </div>
            <button type="submit" class="bg-indigo-600 text-white px-6 py-2.5 rounded-lg text-sm font-semibold hover:bg-indigo-700 transition">Update</button>
        </form>
    </div>

    <!-- Vendor Commissions -->
    <div class="bg-white rounded-xl shadow-sm border overflow-hidden">
        <div class="px-6 py-4 border-b"><h2 class="font-bold text-gray-800">Vendor Commission Rates</h2></div>
        <div class="overflow-x-auto">
            <table class="min-w-full">
                <thead class="bg-gray-50 border-b">
                    <tr>
                        <th class="px-4 py-3 text-left text-xs font-semibold text-gray-600">Vendor</th>
                        <th class="px-4 py-3 text-center text-xs font-semibold text-gray-600">Commission Rate</th>
                        <th class="px-4 py-3 text-right text-xs font-semibold text-gray-600">Total Revenue</th>
                        <th class="px-4 py-3 text-right text-xs font-semibold text-gray-600">Commission Earned</th>
                        <th class="px-4 py-3 text-center text-xs font-semibold text-gray-600">Update Rate</th>
                    </tr>
                </thead>
                <tbody class="divide-y">
                    @forelse($vendors ?? [] as $vendor)
                    <tr class="hover:bg-gray-50">
                        <td class="px-4 py-3 font-semibold text-sm">{{ $vendor->store_name }}</td>
                        <td class="px-4 py-3 text-center">
                            <span class="font-bold text-indigo-600">{{ $vendor->commission_rate ?? $defaultRate ?? 10 }}%</span>
                        </td>
                        <td class="px-4 py-3 text-right text-sm">৳{{ number_format($vendor->total_revenue ?? 0) }}</td>
                        <td class="px-4 py-3 text-right text-sm font-semibold">৳{{ number_format($vendor->total_commission ?? 0) }}</td>
                        <td class="px-4 py-3">
                            <form method="POST" action="{{ route('admin.vendors.commission', $vendor) }}" class="flex items-center justify-center gap-2">
                                @csrf @method('PATCH')
                                <input type="number" name="commission_rate" value="{{ $vendor->commission_rate ?? $defaultRate ?? 10 }}" min="0" max="100" step="0.1" class="w-20 border rounded-lg px-2 py-1.5 text-sm text-center">
                                <button class="bg-indigo-600 text-white px-3 py-1.5 rounded-lg text-xs hover:bg-indigo-700 transition">Save</button>
                            </form>
                        </td>
                    </tr>
                    @empty
                    <tr><td colspan="5" class="px-4 py-12 text-center text-gray-400">No vendors.</td></tr>
                    @endforelse
                </tbody>
            </table>
        </div>
        @if(isset($vendors) && $vendors->hasPages())
        <div class="px-4 py-3 border-t">{{ $vendors->withQueryString()->links() }}</div>
        @endif
    </div>
</div>
@endsection
