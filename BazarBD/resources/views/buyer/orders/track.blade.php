@extends('layouts.buyer')

@section('title', 'Track Order #' . ($order->order_number ?? '') . ' – BazarBD')

@section('content')
<div class="space-y-6">
    <div>
        <a href="{{ route('buyer.orders.show', $order->id) }}" class="text-sm text-gray-500 hover:text-[var(--division-primary)]">← Back to Order Details</a>
        <h1 class="text-2xl font-bold text-gray-900 mt-1">Track Order #{{ $order->order_number }}</h1>
    </div>

    <!-- Tracking Info -->
    <div class="bg-white rounded-xl shadow-sm border p-6">
        <div class="flex items-center justify-between mb-6">
            <div>
                <p class="text-sm text-gray-500">Courier</p>
                <p class="font-bold text-gray-800 text-lg">{{ ucfirst($order->courier ?? 'Steadfast') }}</p>
            </div>
            @if($order->tracking_number)
            <div class="text-right">
                <p class="text-sm text-gray-500">Tracking Number</p>
                <p class="font-mono font-bold text-gray-800">{{ $order->tracking_number }}</p>
            </div>
            @endif
        </div>

        <!-- Progress Bar -->
        @php
        $stages = [
            ['key' => 'processing', 'label' => 'Order Processed', 'icon' => '📋'],
            ['key' => 'shipped', 'label' => 'Shipped', 'icon' => '📦'],
            ['key' => 'in_transit', 'label' => 'In Transit', 'icon' => '🚚'],
            ['key' => 'out_for_delivery', 'label' => 'Out for Delivery', 'icon' => '🏃'],
            ['key' => 'delivered', 'label' => 'Delivered', 'icon' => '✅'],
        ];
        $statusMap = ['processing' => 0, 'shipped' => 1, 'in_transit' => 2, 'out_for_delivery' => 3, 'delivered' => 4];
        $currentStage = $statusMap[$order->status] ?? -1;
        @endphp

        <div class="relative">
            <!-- Progress Line -->
            <div class="absolute top-5 left-5 right-5 h-0.5 bg-gray-200">
                <div class="h-full bg-green-500 transition-all" style="width: {{ $currentStage >= 0 ? ($currentStage / (count($stages) - 1)) * 100 : 0 }}%"></div>
            </div>

            <div class="relative flex justify-between">
                @foreach($stages as $i => $stage)
                <div class="flex flex-col items-center w-20">
                    <div class="w-10 h-10 rounded-full flex items-center justify-center text-lg z-10 {{ $i <= $currentStage ? 'bg-green-500 text-white' : 'bg-gray-200' }}">
                        {{ $stage['icon'] }}
                    </div>
                    <p class="text-xs mt-2 text-center {{ $i <= $currentStage ? 'text-green-700 font-medium' : 'text-gray-400' }}">{{ $stage['label'] }}</p>
                </div>
                @endforeach
            </div>
        </div>
    </div>

    <!-- Tracking Timeline -->
    <div class="bg-white rounded-xl shadow-sm border p-6">
        <h2 class="font-bold text-gray-800 mb-4">Tracking History</h2>
        @if(isset($trackingHistory) && count($trackingHistory))
        <div class="space-y-0">
            @foreach($trackingHistory as $event)
            <div class="flex gap-4">
                <div class="flex flex-col items-center">
                    <div class="w-3 h-3 rounded-full {{ $loop->first ? 'bg-green-500' : 'bg-gray-300' }}"></div>
                    @unless($loop->last)
                    <div class="w-0.5 h-12 bg-gray-200"></div>
                    @endunless
                </div>
                <div class="pb-6">
                    <p class="font-medium text-gray-800">{{ $event['description'] }}</p>
                    <p class="text-sm text-gray-500">{{ $event['location'] ?? '' }}</p>
                    <p class="text-xs text-gray-400 mt-1">{{ \Carbon\Carbon::parse($event['timestamp'])->format('M d, Y h:i A') }}</p>
                </div>
            </div>
            @endforeach
        </div>
        @else
        <div class="space-y-0">
            <div class="flex gap-4">
                <div class="flex flex-col items-center">
                    <div class="w-3 h-3 rounded-full bg-green-500"></div>
                    <div class="w-0.5 h-12 bg-gray-200"></div>
                </div>
                <div class="pb-6">
                    <p class="font-medium text-gray-800">Order {{ ucfirst(str_replace('_', ' ', $order->status)) }}</p>
                    <p class="text-xs text-gray-400 mt-1">{{ $order->updated_at->format('M d, Y h:i A') }}</p>
                </div>
            </div>
            <div class="flex gap-4">
                <div class="flex flex-col items-center">
                    <div class="w-3 h-3 rounded-full bg-gray-300"></div>
                </div>
                <div>
                    <p class="font-medium text-gray-800">Order Placed</p>
                    <p class="text-xs text-gray-400 mt-1">{{ $order->created_at->format('M d, Y h:i A') }}</p>
                </div>
            </div>
        </div>
        @endif
    </div>

    <!-- Delivery Estimate -->
    <div class="bg-blue-50 border border-blue-200 rounded-xl p-4 flex items-center gap-3">
        <span class="text-2xl">📅</span>
        <div>
            <p class="font-medium text-blue-800">Estimated Delivery</p>
            <p class="text-sm text-blue-600">{{ isset($order->estimated_delivery) ? $order->estimated_delivery->format('M d, Y') : $order->created_at->addDays(5)->format('M d, Y') }}</p>
        </div>
    </div>
</div>
@endsection
