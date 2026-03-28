@extends('layouts.admin')

@section('title', 'Reports – BazarBD Admin')

@section('content')
<div class="space-y-6">
    <h1 class="text-2xl font-bold text-gray-900">Reports & Analytics</h1>

    <!-- Date Filter -->
    <div class="bg-white rounded-xl shadow-sm border p-6">
        <form method="GET" action="{{ route('admin.reports.index') }}" class="flex flex-wrap gap-4 items-end">
            <div>
                <label class="block text-sm font-medium text-gray-700 mb-1">From</label>
                <input type="date" name="from" value="{{ request('from', now()->subDays(30)->format('Y-m-d')) }}" class="border rounded-lg px-4 py-2.5">
            </div>
            <div>
                <label class="block text-sm font-medium text-gray-700 mb-1">To</label>
                <input type="date" name="to" value="{{ request('to', now()->format('Y-m-d')) }}" class="border rounded-lg px-4 py-2.5">
            </div>
            <div>
                <label class="block text-sm font-medium text-gray-700 mb-1">Report Type</label>
                <select name="type" class="border rounded-lg px-4 py-2.5">
                    <option value="sales" {{ request('type') == 'sales' ? 'selected' : '' }}>Sales Report</option>
                    <option value="vendors" {{ request('type') == 'vendors' ? 'selected' : '' }}>Vendor Report</option>
                    <option value="users" {{ request('type') == 'users' ? 'selected' : '' }}>User Report</option>
                    <option value="products" {{ request('type') == 'products' ? 'selected' : '' }}>Product Report</option>
                    <option value="divisions" {{ request('type') == 'divisions' ? 'selected' : '' }}>Division Report</option>
                </select>
            </div>
            <button type="submit" class="bg-indigo-600 text-white px-6 py-2.5 rounded-lg text-sm font-semibold hover:bg-indigo-700 transition">Generate Report</button>
            <a href="{{ route('admin.reports.export', request()->query()) }}" class="bg-green-600 text-white px-6 py-2.5 rounded-lg text-sm font-semibold hover:bg-green-700 transition">Export CSV</a>
        </form>
    </div>

    <!-- KPI Cards -->
    <div class="grid grid-cols-2 md:grid-cols-4 gap-4">
        <div class="bg-white rounded-xl shadow-sm border p-5">
            <p class="text-xs text-gray-500 uppercase">Total Revenue</p>
            <p class="text-2xl font-bold text-indigo-600 mt-1">৳{{ number_format($totalRevenue ?? 0) }}</p>
        </div>
        <div class="bg-white rounded-xl shadow-sm border p-5">
            <p class="text-xs text-gray-500 uppercase">Total Orders</p>
            <p class="text-2xl font-bold text-gray-900 mt-1">{{ number_format($totalOrders ?? 0) }}</p>
        </div>
        <div class="bg-white rounded-xl shadow-sm border p-5">
            <p class="text-xs text-gray-500 uppercase">Avg. Order Value</p>
            <p class="text-2xl font-bold text-gray-900 mt-1">৳{{ number_format($avgOrder ?? 0) }}</p>
        </div>
        <div class="bg-white rounded-xl shadow-sm border p-5">
            <p class="text-xs text-gray-500 uppercase">Commission Earned</p>
            <p class="text-2xl font-bold text-green-600 mt-1">৳{{ number_format($commissionEarned ?? 0) }}</p>
        </div>
    </div>

    <!-- Revenue Chart -->
    <div class="bg-white rounded-xl shadow-sm border p-6">
        <h2 class="font-bold text-gray-800 mb-4">Revenue Trend</h2>
        <canvas id="revenueChart" class="w-full" height="80"></canvas>
    </div>

    <!-- Sales Report Table -->
    @if(request('type', 'sales') === 'sales')
    <div class="bg-white rounded-xl shadow-sm border overflow-hidden">
        <h2 class="font-bold text-gray-800 px-6 pt-6 pb-3">Sales Breakdown</h2>
        <div class="overflow-x-auto">
            <table class="w-full text-sm">
                <thead class="bg-gray-50 text-gray-500 text-xs uppercase">
                    <tr>
                        <th class="px-6 py-3 text-left">Date</th>
                        <th class="px-6 py-3 text-left">Orders</th>
                        <th class="px-6 py-3 text-left">Revenue</th>
                        <th class="px-6 py-3 text-left">Commission</th>
                        <th class="px-6 py-3 text-left">Refunds</th>
                        <th class="px-6 py-3 text-left">Net</th>
                    </tr>
                </thead>
                <tbody class="divide-y">
                    @forelse($salesData ?? [] as $row)
                    <tr class="hover:bg-gray-50">
                        <td class="px-6 py-4">{{ $row->date }}</td>
                        <td class="px-6 py-4">{{ $row->orders_count }}</td>
                        <td class="px-6 py-4">৳{{ number_format($row->revenue) }}</td>
                        <td class="px-6 py-4">৳{{ number_format($row->commission) }}</td>
                        <td class="px-6 py-4 text-red-500">৳{{ number_format($row->refunds ?? 0) }}</td>
                        <td class="px-6 py-4 font-semibold">৳{{ number_format($row->revenue - ($row->refunds ?? 0)) }}</td>
                    </tr>
                    @empty
                    <tr><td colspan="6" class="px-6 py-12 text-center text-gray-400">No sales data for this period.</td></tr>
                    @endforelse
                </tbody>
            </table>
        </div>
    </div>
    @endif

    <!-- Vendor Report Table -->
    @if(request('type') === 'vendors')
    <div class="bg-white rounded-xl shadow-sm border overflow-hidden">
        <h2 class="font-bold text-gray-800 px-6 pt-6 pb-3">Vendor Performance</h2>
        <div class="overflow-x-auto">
            <table class="w-full text-sm">
                <thead class="bg-gray-50 text-gray-500 text-xs uppercase">
                    <tr>
                        <th class="px-6 py-3 text-left">Vendor</th>
                        <th class="px-6 py-3 text-left">Products</th>
                        <th class="px-6 py-3 text-left">Orders</th>
                        <th class="px-6 py-3 text-left">Revenue</th>
                        <th class="px-6 py-3 text-left">Rating</th>
                        <th class="px-6 py-3 text-left">Commission Paid</th>
                    </tr>
                </thead>
                <tbody class="divide-y">
                    @forelse($vendorData ?? [] as $vendor)
                    <tr class="hover:bg-gray-50">
                        <td class="px-6 py-4 font-medium">{{ $vendor->shop_name }}</td>
                        <td class="px-6 py-4">{{ $vendor->products_count }}</td>
                        <td class="px-6 py-4">{{ $vendor->orders_count }}</td>
                        <td class="px-6 py-4">৳{{ number_format($vendor->total_revenue) }}</td>
                        <td class="px-6 py-4">{{ number_format($vendor->avg_rating, 1) }} ★</td>
                        <td class="px-6 py-4">৳{{ number_format($vendor->commission_paid) }}</td>
                    </tr>
                    @empty
                    <tr><td colspan="6" class="px-6 py-12 text-center text-gray-400">No vendor data for this period.</td></tr>
                    @endforelse
                </tbody>
            </table>
        </div>
    </div>
    @endif

    <!-- User Report Table -->
    @if(request('type') === 'users')
    <div class="bg-white rounded-xl shadow-sm border overflow-hidden">
        <h2 class="font-bold text-gray-800 px-6 pt-6 pb-3">User Activity</h2>
        <div class="overflow-x-auto">
            <table class="w-full text-sm">
                <thead class="bg-gray-50 text-gray-500 text-xs uppercase">
                    <tr>
                        <th class="px-6 py-3 text-left">Date</th>
                        <th class="px-6 py-3 text-left">New Registrations</th>
                        <th class="px-6 py-3 text-left">New Vendors</th>
                        <th class="px-6 py-3 text-left">Active Buyers</th>
                        <th class="px-6 py-3 text-left">New Reviews</th>
                    </tr>
                </thead>
                <tbody class="divide-y">
                    @forelse($userData ?? [] as $row)
                    <tr class="hover:bg-gray-50">
                        <td class="px-6 py-4">{{ $row->date }}</td>
                        <td class="px-6 py-4">{{ $row->new_users }}</td>
                        <td class="px-6 py-4">{{ $row->new_vendors }}</td>
                        <td class="px-6 py-4">{{ $row->active_buyers }}</td>
                        <td class="px-6 py-4">{{ $row->new_reviews }}</td>
                    </tr>
                    @empty
                    <tr><td colspan="5" class="px-6 py-12 text-center text-gray-400">No user data for this period.</td></tr>
                    @endforelse
                </tbody>
            </table>
        </div>
    </div>
    @endif

    <!-- Product Report Table -->
    @if(request('type') === 'products')
    <div class="bg-white rounded-xl shadow-sm border overflow-hidden">
        <h2 class="font-bold text-gray-800 px-6 pt-6 pb-3">Top Products</h2>
        <div class="overflow-x-auto">
            <table class="w-full text-sm">
                <thead class="bg-gray-50 text-gray-500 text-xs uppercase">
                    <tr>
                        <th class="px-6 py-3 text-left">Product</th>
                        <th class="px-6 py-3 text-left">Vendor</th>
                        <th class="px-6 py-3 text-left">Units Sold</th>
                        <th class="px-6 py-3 text-left">Revenue</th>
                        <th class="px-6 py-3 text-left">Views</th>
                        <th class="px-6 py-3 text-left">Conversion Rate</th>
                    </tr>
                </thead>
                <tbody class="divide-y">
                    @forelse($productData ?? [] as $product)
                    <tr class="hover:bg-gray-50">
                        <td class="px-6 py-4 font-medium">{{ Str::limit($product->name, 40) }}</td>
                        <td class="px-6 py-4 text-xs text-gray-500">{{ $product->vendor_name }}</td>
                        <td class="px-6 py-4">{{ $product->units_sold }}</td>
                        <td class="px-6 py-4">৳{{ number_format($product->revenue) }}</td>
                        <td class="px-6 py-4">{{ number_format($product->views) }}</td>
                        <td class="px-6 py-4">{{ $product->views > 0 ? number_format(($product->units_sold / $product->views) * 100, 1) : 0 }}%</td>
                    </tr>
                    @empty
                    <tr><td colspan="6" class="px-6 py-12 text-center text-gray-400">No product data for this period.</td></tr>
                    @endforelse
                </tbody>
            </table>
        </div>
    </div>
    @endif

    <!-- Division Report -->
    @if(request('type') === 'divisions')
    <div class="bg-white rounded-xl shadow-sm border overflow-hidden">
        <h2 class="font-bold text-gray-800 px-6 pt-6 pb-3">Division-wise Sales</h2>
        <div class="overflow-x-auto">
            <table class="w-full text-sm">
                <thead class="bg-gray-50 text-gray-500 text-xs uppercase">
                    <tr>
                        <th class="px-6 py-3 text-left">Division</th>
                        <th class="px-6 py-3 text-left">Orders</th>
                        <th class="px-6 py-3 text-left">Revenue</th>
                        <th class="px-6 py-3 text-left">Avg. Order</th>
                        <th class="px-6 py-3 text-left">Top District</th>
                    </tr>
                </thead>
                <tbody class="divide-y">
                    @forelse($divisionData ?? [] as $div)
                    <tr class="hover:bg-gray-50">
                        <td class="px-6 py-4 font-medium">{{ $div->name }}</td>
                        <td class="px-6 py-4">{{ number_format($div->orders_count) }}</td>
                        <td class="px-6 py-4">৳{{ number_format($div->revenue) }}</td>
                        <td class="px-6 py-4">৳{{ number_format($div->avg_order) }}</td>
                        <td class="px-6 py-4 text-xs text-gray-500">{{ $div->top_district ?? '-' }}</td>
                    </tr>
                    @empty
                    <tr><td colspan="5" class="px-6 py-12 text-center text-gray-400">No division data for this period.</td></tr>
                    @endforelse
                </tbody>
            </table>
        </div>
    </div>
    @endif
</div>

<script src="https://cdn.jsdelivr.net/npm/chart.js@4/dist/chart.umd.min.js"></script>
<script>
document.addEventListener('DOMContentLoaded', function() {
    const labels = @json($chartLabels ?? []);
    const data = @json($chartData ?? []);

    if (labels.length) {
        new Chart(document.getElementById('revenueChart'), {
            type: 'line',
            data: {
                labels: labels,
                datasets: [{
                    label: 'Revenue (৳)',
                    data: data,
                    borderColor: '#4f46e5',
                    backgroundColor: 'rgba(79,70,229,0.08)',
                    fill: true,
                    tension: 0.3,
                    pointRadius: 2,
                }]
            },
            options: {
                responsive: true,
                plugins: { legend: { display: false } },
                scales: { y: { beginAtZero: true } }
            }
        });
    }
});
</script>
@endsection
