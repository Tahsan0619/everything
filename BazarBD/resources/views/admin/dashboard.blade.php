@extends('layouts.admin')

@section('title', 'Admin Dashboard – BazarBD')

@section('content')
<div class="space-y-6">
    <div class="flex items-center justify-between">
        <h1 class="text-2xl font-bold text-gray-900">Dashboard</h1>
        <select class="border rounded-lg px-3 py-2 text-sm" onchange="window.location.href='{{ route('admin.dashboard') }}?days='+this.value">
            <option value="7" {{ request('days') == 7 ? 'selected' : '' }}>Last 7 Days</option>
            <option value="30" {{ request('days', 30) == 30 ? 'selected' : '' }}>Last 30 Days</option>
            <option value="90" {{ request('days') == 90 ? 'selected' : '' }}>Last 90 Days</option>
        </select>
    </div>

    <!-- Stats -->
    <div class="grid md:grid-cols-4 gap-4">
        <div class="bg-white rounded-xl shadow-sm border p-5">
            <p class="text-sm text-gray-500">Total Revenue</p>
            <p class="text-2xl font-bold text-gray-900 mt-1">৳{{ number_format($totalRevenue ?? 0, 2) }}</p>
            <p class="text-xs mt-1 {{ ($revenueChange ?? 0) >= 0 ? 'text-green-600' : 'text-red-600' }}">{{ ($revenueChange ?? 0) >= 0 ? '+' : '' }}{{ $revenueChange ?? 0 }}%</p>
        </div>
        <div class="bg-white rounded-xl shadow-sm border p-5">
            <p class="text-sm text-gray-500">Total Orders</p>
            <p class="text-2xl font-bold text-gray-900 mt-1">{{ number_format($totalOrders ?? 0) }}</p>
            <p class="text-xs mt-1 {{ ($ordersChange ?? 0) >= 0 ? 'text-green-600' : 'text-red-600' }}">{{ ($ordersChange ?? 0) >= 0 ? '+' : '' }}{{ $ordersChange ?? 0 }}%</p>
        </div>
        <div class="bg-white rounded-xl shadow-sm border p-5">
            <p class="text-sm text-gray-500">Total Users</p>
            <p class="text-2xl font-bold text-gray-900 mt-1">{{ number_format($totalUsers ?? 0) }}</p>
            <p class="text-xs text-green-600 mt-1">+{{ $newUsers ?? 0 }} new</p>
        </div>
        <div class="bg-white rounded-xl shadow-sm border p-5">
            <p class="text-sm text-gray-500">Active Vendors</p>
            <p class="text-2xl font-bold text-gray-900 mt-1">{{ $activeVendors ?? 0 }}</p>
            <p class="text-xs text-yellow-600 mt-1">{{ $pendingVendors ?? 0 }} pending</p>
        </div>
    </div>

    <!-- Commission -->
    <div class="grid md:grid-cols-3 gap-4">
        <div class="bg-gradient-to-r from-indigo-500 to-purple-600 rounded-xl p-5 text-white">
            <p class="text-sm opacity-80">Platform Commission</p>
            <p class="text-2xl font-bold mt-1">৳{{ number_format($totalCommission ?? 0, 2) }}</p>
        </div>
        <div class="bg-gradient-to-r from-green-500 to-emerald-600 rounded-xl p-5 text-white">
            <p class="text-sm opacity-80">Pending Payouts</p>
            <p class="text-2xl font-bold mt-1">৳{{ number_format($pendingPayouts ?? 0, 2) }}</p>
        </div>
        <div class="bg-gradient-to-r from-orange-500 to-red-500 rounded-xl p-5 text-white">
            <p class="text-sm opacity-80">Open Disputes</p>
            <p class="text-2xl font-bold mt-1">{{ $openDisputes ?? 0 }}</p>
        </div>
    </div>

    <!-- Revenue Chart -->
    <div class="bg-white rounded-xl shadow-sm border p-6">
        <h2 class="font-bold text-gray-800 mb-4">Revenue Overview</h2>
        <canvas id="revenueChart" height="80"></canvas>
    </div>

    <div class="grid lg:grid-cols-2 gap-6">
        <!-- Recent Orders -->
        <div class="bg-white rounded-xl shadow-sm border overflow-hidden">
            <div class="px-6 py-4 border-b flex items-center justify-between">
                <h2 class="font-bold text-gray-800">Recent Orders</h2>
                <a href="{{ route('admin.orders.index') }}" class="text-sm text-indigo-600 hover:underline">View All</a>
            </div>
            <div class="divide-y">
                @forelse($recentOrders ?? [] as $order)
                <div class="px-6 py-3 flex items-center justify-between">
                    <div>
                        <p class="font-semibold text-sm">#{{ $order->order_number }}</p>
                        <p class="text-xs text-gray-500">{{ $order->user->name ?? 'N/A' }} • {{ $order->created_at->diffForHumans() }}</p>
                    </div>
                    <div class="text-right">
                        <p class="font-semibold text-sm">৳{{ number_format($order->total, 2) }}</p>
                        @php $oc = ['pending'=>'text-yellow-600','confirmed'=>'text-blue-600','shipped'=>'text-purple-600','delivered'=>'text-green-600','cancelled'=>'text-red-600']; @endphp
                        <p class="text-xs {{ $oc[$order->status] ?? 'text-gray-500' }}">{{ ucfirst($order->status) }}</p>
                    </div>
                </div>
                @empty
                <div class="px-6 py-8 text-center text-gray-400 text-sm">No recent orders</div>
                @endforelse
            </div>
        </div>

        <!-- Pending Actions -->
        <div class="bg-white rounded-xl shadow-sm border p-6">
            <h2 class="font-bold text-gray-800 mb-4">Pending Actions</h2>
            <div class="space-y-3">
                <a href="{{ route('admin.kyc.index') }}" class="flex items-center justify-between p-3 bg-yellow-50 rounded-lg hover:bg-yellow-100 transition">
                    <div class="flex items-center gap-3">
                        <span class="text-xl">📋</span>
                        <span class="text-sm font-semibold">KYC Verifications</span>
                    </div>
                    <span class="bg-yellow-200 text-yellow-800 px-2 py-0.5 rounded-full text-xs font-bold">{{ $pendingKyc ?? 0 }}</span>
                </a>
                <a href="{{ route('admin.products.review') }}" class="flex items-center justify-between p-3 bg-blue-50 rounded-lg hover:bg-blue-100 transition">
                    <div class="flex items-center gap-3">
                        <span class="text-xl">📦</span>
                        <span class="text-sm font-semibold">Product Reviews</span>
                    </div>
                    <span class="bg-blue-200 text-blue-800 px-2 py-0.5 rounded-full text-xs font-bold">{{ $pendingProducts ?? 0 }}</span>
                </a>
                <a href="{{ route('admin.payouts.index') }}" class="flex items-center justify-between p-3 bg-green-50 rounded-lg hover:bg-green-100 transition">
                    <div class="flex items-center gap-3">
                        <span class="text-xl">💰</span>
                        <span class="text-sm font-semibold">Payout Requests</span>
                    </div>
                    <span class="bg-green-200 text-green-800 px-2 py-0.5 rounded-full text-xs font-bold">{{ $pendingPayoutRequests ?? 0 }}</span>
                </a>
                <a href="{{ route('admin.disputes.index') }}" class="flex items-center justify-between p-3 bg-red-50 rounded-lg hover:bg-red-100 transition">
                    <div class="flex items-center gap-3">
                        <span class="text-xl">⚠️</span>
                        <span class="text-sm font-semibold">Open Disputes</span>
                    </div>
                    <span class="bg-red-200 text-red-800 px-2 py-0.5 rounded-full text-xs font-bold">{{ $openDisputes ?? 0 }}</span>
                </a>
            </div>
        </div>
    </div>

    <!-- Top Vendors -->
    <div class="bg-white rounded-xl shadow-sm border p-6">
        <h2 class="font-bold text-gray-800 mb-4">Top Vendors</h2>
        <div class="overflow-x-auto">
            <table class="min-w-full">
                <thead class="bg-gray-50">
                    <tr>
                        <th class="px-4 py-2 text-left text-xs font-semibold text-gray-600">#</th>
                        <th class="px-4 py-2 text-left text-xs font-semibold text-gray-600">Store</th>
                        <th class="px-4 py-2 text-right text-xs font-semibold text-gray-600">Revenue</th>
                        <th class="px-4 py-2 text-right text-xs font-semibold text-gray-600">Orders</th>
                        <th class="px-4 py-2 text-right text-xs font-semibold text-gray-600">Products</th>
                    </tr>
                </thead>
                <tbody class="divide-y">
                    @foreach($topVendors ?? [] as $i => $v)
                    <tr>
                        <td class="px-4 py-2 text-sm">{{ $i + 1 }}</td>
                        <td class="px-4 py-2 text-sm font-semibold">{{ $v->store_name }}</td>
                        <td class="px-4 py-2 text-sm text-right">৳{{ number_format($v->total_revenue ?? 0) }}</td>
                        <td class="px-4 py-2 text-sm text-right">{{ $v->total_orders ?? 0 }}</td>
                        <td class="px-4 py-2 text-sm text-right">{{ $v->products_count ?? 0 }}</td>
                    </tr>
                    @endforeach
                </tbody>
            </table>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
<script>
new Chart(document.getElementById('revenueChart').getContext('2d'), {
    type: 'line',
    data: {
        labels: {!! json_encode($chartLabels ?? []) !!},
        datasets: [{
            label: 'Revenue (৳)',
            data: {!! json_encode($chartData ?? []) !!},
            borderColor: '#6366f1',
            backgroundColor: '#6366f120',
            fill: true,
            tension: .3,
        }]
    },
    options: { responsive: true, plugins: { legend: { display: false } }, scales: { y: { beginAtZero: true, ticks: { callback: v => '৳' + v } } } }
});
</script>
@endsection
