@extends('layouts.admin')

@section('title', 'Orders – BazarBD Admin')

@section('content')
<div class="space-y-6">
    <h1 class="text-2xl font-bold text-gray-900">All Orders</h1>

    @include('components.flash-message')

    <div class="bg-white rounded-xl shadow-sm border p-4">
        <form method="GET" class="flex flex-wrap gap-3 items-end">
            <div>
                <label class="text-xs text-gray-500">Status</label>
                <select name="status" class="border rounded-lg px-3 py-2 text-sm">
                    <option value="">All</option>
                    @foreach(['pending','confirmed','processing','shipped','delivered','cancelled','returned'] as $s)
                    <option value="{{ $s }}" {{ request('status') == $s ? 'selected' : '' }}>{{ ucfirst($s) }}</option>
                    @endforeach
                </select>
            </div>
            <div>
                <label class="text-xs text-gray-500">From</label>
                <input type="date" name="from" value="{{ request('from') }}" class="border rounded-lg px-3 py-2 text-sm">
            </div>
            <div>
                <label class="text-xs text-gray-500">To</label>
                <input type="date" name="to" value="{{ request('to') }}" class="border rounded-lg px-3 py-2 text-sm">
            </div>
            <div>
                <label class="text-xs text-gray-500">Search</label>
                <input type="text" name="q" value="{{ request('q') }}" placeholder="Order # or buyer" class="border rounded-lg px-3 py-2 text-sm">
            </div>
            <button type="submit" class="bg-indigo-600 text-white px-4 py-2 rounded-lg text-sm">Filter</button>
            <a href="{{ route('admin.orders.index') }}" class="text-sm text-gray-500 hover:underline">Clear</a>
        </form>
    </div>

    <div class="bg-white rounded-xl shadow-sm border overflow-hidden">
        <div class="overflow-x-auto">
            <table class="min-w-full">
                <thead class="bg-gray-50 border-b">
                    <tr>
                        <th class="px-4 py-3 text-left text-xs font-semibold text-gray-600">Order</th>
                        <th class="px-4 py-3 text-left text-xs font-semibold text-gray-600">Buyer</th>
                        <th class="px-4 py-3 text-left text-xs font-semibold text-gray-600">Vendor</th>
                        <th class="px-4 py-3 text-right text-xs font-semibold text-gray-600">Total</th>
                        <th class="px-4 py-3 text-center text-xs font-semibold text-gray-600">Payment</th>
                        <th class="px-4 py-3 text-center text-xs font-semibold text-gray-600">Status</th>
                        <th class="px-4 py-3 text-left text-xs font-semibold text-gray-600">Date</th>
                    </tr>
                </thead>
                <tbody class="divide-y">
                    @forelse($orders ?? [] as $order)
                    <tr class="hover:bg-gray-50">
                        <td class="px-4 py-3 font-semibold text-sm">#{{ $order->order_number }}</td>
                        <td class="px-4 py-3 text-sm">{{ $order->user->name ?? 'N/A' }}</td>
                        <td class="px-4 py-3 text-sm text-gray-500">{{ $order->vendor->store_name ?? 'N/A' }}</td>
                        <td class="px-4 py-3 text-right font-semibold text-sm">৳{{ number_format($order->total, 2) }}</td>
                        <td class="px-4 py-3 text-center">
                            <span class="px-2 py-0.5 rounded-full text-xs font-semibold {{ $order->payment_status === 'paid' ? 'bg-green-100 text-green-700' : 'bg-yellow-100 text-yellow-700' }}">{{ ucfirst($order->payment_status) }}</span>
                        </td>
                        <td class="px-4 py-3 text-center">
                            @php $oc = ['pending'=>'bg-yellow-100 text-yellow-700','confirmed'=>'bg-blue-100 text-blue-700','processing'=>'bg-indigo-100 text-indigo-700','shipped'=>'bg-purple-100 text-purple-700','delivered'=>'bg-green-100 text-green-700','cancelled'=>'bg-red-100 text-red-700','returned'=>'bg-orange-100 text-orange-700']; @endphp
                            <span class="px-2 py-0.5 rounded-full text-xs font-semibold {{ $oc[$order->status] ?? '' }}">{{ ucfirst($order->status) }}</span>
                        </td>
                        <td class="px-4 py-3 text-sm text-gray-500">{{ $order->created_at->format('M d, Y') }}</td>
                    </tr>
                    @empty
                    <tr><td colspan="7" class="px-4 py-12 text-center text-gray-400">No orders found.</td></tr>
                    @endforelse
                </tbody>
            </table>
        </div>
        @if(isset($orders) && $orders->hasPages())
        <div class="px-4 py-3 border-t">{{ $orders->withQueryString()->links() }}</div>
        @endif
    </div>
</div>
@endsection
