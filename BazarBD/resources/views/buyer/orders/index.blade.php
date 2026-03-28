@extends('layouts.buyer')

@section('title', 'My Orders – BazarBD')

@section('content')
<div class="space-y-6">
    <div class="flex items-center justify-between">
        <h1 class="text-2xl font-bold text-gray-900">My Orders</h1>
    </div>

    <!-- Filters -->
    <div class="bg-white rounded-xl shadow-sm border p-4">
        <form method="GET" action="{{ route('buyer.orders.index') }}" class="flex flex-wrap gap-3">
            <select name="status" class="border rounded-lg px-3 py-2 text-sm focus:ring-2 focus:ring-[var(--division-primary)]">
                <option value="">All Status</option>
                @foreach(['pending', 'processing', 'shipped', 'in_transit', 'delivered', 'cancelled', 'returned'] as $status)
                <option value="{{ $status }}" {{ request('status') == $status ? 'selected' : '' }}>{{ ucfirst(str_replace('_', ' ', $status)) }}</option>
                @endforeach
            </select>
            <input type="text" name="search" value="{{ request('search') }}" placeholder="Search by order #" class="border rounded-lg px-3 py-2 text-sm focus:ring-2 focus:ring-[var(--division-primary)]">
            <button type="submit" class="bg-[var(--division-primary)] text-white px-4 py-2 rounded-lg text-sm hover:opacity-90 transition">Filter</button>
            @if(request()->hasAny(['status', 'search']))
            <a href="{{ route('buyer.orders.index') }}" class="text-gray-500 text-sm py-2 hover:underline">Clear</a>
            @endif
        </form>
    </div>

    <!-- Orders List -->
    @if(isset($orders) && $orders->count())
    <div class="space-y-4">
        @foreach($orders as $order)
        <div class="bg-white rounded-xl shadow-sm border overflow-hidden">
            <div class="flex items-center justify-between p-4 bg-gray-50 border-b">
                <div class="flex items-center gap-4">
                    <div>
                        <span class="font-bold text-gray-800">#{{ $order->order_number }}</span>
                        <span class="text-sm text-gray-500 ml-2">{{ $order->created_at->format('M d, Y h:i A') }}</span>
                    </div>
                </div>
                <div class="flex items-center gap-3">
                    @include('components.badge', ['text' => ucfirst(str_replace('_', ' ', $order->status)), 'color' => match($order->status) { 'delivered' => 'green', 'shipped', 'in_transit' => 'blue', 'processing' => 'yellow', 'cancelled' => 'red', 'returned' => 'purple', default => 'gray' }])
                    <span class="font-bold text-gray-800">৳{{ number_format($order->total) }}</span>
                </div>
            </div>
            <div class="p-4">
                <div class="divide-y">
                    @foreach($order->items as $item)
                    <div class="flex items-center gap-4 py-3">
                        <div class="w-14 h-14 flex-shrink-0 rounded-lg overflow-hidden bg-gray-100">
                            @if($item->product && $item->product->primaryImage)
                                <img src="{{ asset('storage/' . $item->product->primaryImage->image_path) }}" alt="{{ $item->product->name }}" class="w-full h-full object-cover">
                            @else
                                <div class="w-full h-full flex items-center justify-center">📦</div>
                            @endif
                        </div>
                        <div class="flex-1 min-w-0">
                            <p class="font-medium text-gray-800 line-clamp-1">{{ $item->product->name ?? 'Product' }}</p>
                            <p class="text-sm text-gray-500">Qty: {{ $item->quantity }} × ৳{{ number_format($item->price) }}</p>
                        </div>
                        <p class="font-semibold text-gray-800">৳{{ number_format($item->price * $item->quantity) }}</p>
                    </div>
                    @endforeach
                </div>
                <div class="flex justify-end gap-2 mt-3 pt-3 border-t">
                    <a href="{{ route('buyer.orders.show', $order->id) }}" class="bg-gray-100 text-gray-700 px-4 py-2 rounded-lg text-sm hover:bg-gray-200 transition">View Details</a>
                    @if(in_array($order->status, ['shipped', 'in_transit']))
                    <a href="{{ route('buyer.orders.track', $order->id) }}" class="bg-blue-50 text-blue-700 px-4 py-2 rounded-lg text-sm hover:bg-blue-100 transition">Track Order</a>
                    @endif
                    @if($order->status === 'delivered')
                    <a href="{{ route('buyer.orders.return', $order->id) }}" class="bg-red-50 text-red-700 px-4 py-2 rounded-lg text-sm hover:bg-red-100 transition">Return</a>
                    @endif
                </div>
            </div>
        </div>
        @endforeach
    </div>
    <div class="mt-6">{{ $orders->links() }}</div>
    @else
        @include('components.empty-state', ['message' => 'No orders found.', 'icon' => '📦'])
    @endif
</div>
@endsection
