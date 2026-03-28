@extends('layouts.admin')

@section('title', 'Vendors – BazarBD Admin')

@section('content')
<div class="space-y-6">
    <div class="flex items-center justify-between">
        <h1 class="text-2xl font-bold text-gray-900">Vendors</h1>
    </div>

    @include('components.flash-message')

    <!-- Filters -->
    <div class="bg-white rounded-xl shadow-sm border p-4">
        <form method="GET" class="flex flex-wrap gap-3 items-end">
            <div>
                <label class="text-xs text-gray-500">Status</label>
                <select name="status" class="border rounded-lg px-3 py-2 text-sm">
                    <option value="">All</option>
                    <option value="active" {{ request('status') == 'active' ? 'selected' : '' }}>Active</option>
                    <option value="pending" {{ request('status') == 'pending' ? 'selected' : '' }}>Pending</option>
                    <option value="suspended" {{ request('status') == 'suspended' ? 'selected' : '' }}>Suspended</option>
                </select>
            </div>
            <div>
                <label class="text-xs text-gray-500">Search</label>
                <input type="text" name="q" value="{{ request('q') }}" placeholder="Store name or email" class="border rounded-lg px-3 py-2 text-sm">
            </div>
            <button type="submit" class="bg-indigo-600 text-white px-4 py-2 rounded-lg text-sm hover:bg-indigo-700 transition">Filter</button>
            <a href="{{ route('admin.vendors.index') }}" class="text-sm text-gray-500 hover:underline">Clear</a>
        </form>
    </div>

    <!-- Vendors Table -->
    <div class="bg-white rounded-xl shadow-sm border overflow-hidden">
        <div class="overflow-x-auto">
            <table class="min-w-full">
                <thead class="bg-gray-50 border-b">
                    <tr>
                        <th class="px-4 py-3 text-left text-xs font-semibold text-gray-600 uppercase">Store</th>
                        <th class="px-4 py-3 text-left text-xs font-semibold text-gray-600 uppercase">Owner</th>
                        <th class="px-4 py-3 text-center text-xs font-semibold text-gray-600 uppercase">Products</th>
                        <th class="px-4 py-3 text-right text-xs font-semibold text-gray-600 uppercase">Revenue</th>
                        <th class="px-4 py-3 text-center text-xs font-semibold text-gray-600 uppercase">KYC</th>
                        <th class="px-4 py-3 text-center text-xs font-semibold text-gray-600 uppercase">Status</th>
                        <th class="px-4 py-3 text-left text-xs font-semibold text-gray-600 uppercase">Joined</th>
                        <th class="px-4 py-3 text-center text-xs font-semibold text-gray-600 uppercase">Actions</th>
                    </tr>
                </thead>
                <tbody class="divide-y">
                    @forelse($vendors ?? [] as $vendor)
                    <tr class="hover:bg-gray-50">
                        <td class="px-4 py-3">
                            <div class="flex items-center gap-3">
                                @if($vendor->logo)
                                <img src="{{ asset('storage/' . $vendor->logo) }}" class="w-10 h-10 rounded-lg object-cover">
                                @else
                                <div class="w-10 h-10 rounded-lg bg-indigo-100 flex items-center justify-center text-indigo-500 font-bold">{{ strtoupper(substr($vendor->store_name, 0, 1)) }}</div>
                                @endif
                                <span class="font-semibold text-sm">{{ $vendor->store_name }}</span>
                            </div>
                        </td>
                        <td class="px-4 py-3 text-sm">
                            <p>{{ $vendor->user->name ?? 'N/A' }}</p>
                            <p class="text-xs text-gray-400">{{ $vendor->user->email ?? '' }}</p>
                        </td>
                        <td class="px-4 py-3 text-center text-sm">{{ $vendor->products_count ?? 0 }}</td>
                        <td class="px-4 py-3 text-right text-sm font-semibold">৳{{ number_format($vendor->total_revenue ?? 0) }}</td>
                        <td class="px-4 py-3 text-center">
                            @php $kc = ['verified'=>'bg-green-100 text-green-700','submitted'=>'bg-yellow-100 text-yellow-700','rejected'=>'bg-red-100 text-red-700','pending'=>'bg-gray-100 text-gray-600']; @endphp
                            <span class="px-2 py-0.5 rounded-full text-xs font-semibold {{ $kc[$vendor->kyc_status] ?? 'bg-gray-100 text-gray-600' }}">{{ ucfirst($vendor->kyc_status ?? 'pending') }}</span>
                        </td>
                        <td class="px-4 py-3 text-center">
                            <span class="px-2 py-0.5 rounded-full text-xs font-semibold {{ $vendor->is_active ? 'bg-green-100 text-green-700' : 'bg-red-100 text-red-700' }}">{{ $vendor->is_active ? 'Active' : 'Suspended' }}</span>
                        </td>
                        <td class="px-4 py-3 text-sm text-gray-500">{{ $vendor->created_at->format('M d, Y') }}</td>
                        <td class="px-4 py-3 text-center">
                            <a href="{{ route('admin.vendors.show', $vendor) }}" class="text-indigo-600 text-sm hover:underline">View</a>
                        </td>
                    </tr>
                    @empty
                    <tr><td colspan="8" class="px-4 py-12 text-center text-gray-400">No vendors found.</td></tr>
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
