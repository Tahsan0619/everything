@extends('layouts.admin')

@section('title', $vendor->store_name . ' – BazarBD Admin')

@section('content')
<div class="space-y-6">
    <div class="flex items-center justify-between">
        <div>
            <a href="{{ route('admin.vendors.index') }}" class="text-sm text-gray-500 hover:text-indigo-600">← Back to Vendors</a>
            <h1 class="text-2xl font-bold text-gray-900 mt-1">{{ $vendor->store_name }}</h1>
        </div>
        <div class="flex gap-2">
            @if($vendor->is_active)
            <form method="POST" action="{{ route('admin.vendors.suspend', $vendor) }}" onsubmit="return confirm('Suspend this vendor?')">
                @csrf @method('PATCH')
                <button type="submit" class="bg-red-100 text-red-700 px-4 py-2 rounded-lg text-sm font-semibold hover:bg-red-200 transition">Suspend</button>
            </form>
            @else
            <form method="POST" action="{{ route('admin.vendors.activate', $vendor) }}">
                @csrf @method('PATCH')
                <button type="submit" class="bg-green-100 text-green-700 px-4 py-2 rounded-lg text-sm font-semibold hover:bg-green-200 transition">Activate</button>
            </form>
            @endif
        </div>
    </div>

    @include('components.flash-message')

    <!-- Vendor Stats -->
    <div class="grid md:grid-cols-4 gap-4">
        <div class="bg-white rounded-xl shadow-sm border p-5">
            <p class="text-sm text-gray-500">Total Revenue</p>
            <p class="text-2xl font-bold text-gray-900">৳{{ number_format($vendor->total_revenue ?? 0, 2) }}</p>
        </div>
        <div class="bg-white rounded-xl shadow-sm border p-5">
            <p class="text-sm text-gray-500">Total Orders</p>
            <p class="text-2xl font-bold text-gray-900">{{ $vendor->orders_count ?? 0 }}</p>
        </div>
        <div class="bg-white rounded-xl shadow-sm border p-5">
            <p class="text-sm text-gray-500">Products</p>
            <p class="text-2xl font-bold text-gray-900">{{ $vendor->products_count ?? 0 }}</p>
        </div>
        <div class="bg-white rounded-xl shadow-sm border p-5">
            <p class="text-sm text-gray-500">Avg Rating</p>
            <p class="text-2xl font-bold text-gray-900">{{ number_format($vendor->avg_rating ?? 0, 1) }} ★</p>
        </div>
    </div>

    <div class="grid lg:grid-cols-3 gap-6">
        <div class="lg:col-span-2 space-y-6">
            <!-- Store Info -->
            <div class="bg-white rounded-xl shadow-sm border p-6">
                <h2 class="font-bold text-gray-800 mb-4">Store Information</h2>
                @if($vendor->banner)
                <img src="{{ asset('storage/' . $vendor->banner) }}" class="w-full h-32 object-cover rounded-lg mb-4">
                @endif
                <div class="grid md:grid-cols-2 gap-4 text-sm">
                    <div><span class="text-gray-500">Store Name:</span> <span class="font-semibold">{{ $vendor->store_name }}</span></div>
                    <div><span class="text-gray-500">Slug:</span> <span class="font-mono text-xs">{{ $vendor->slug }}</span></div>
                    <div><span class="text-gray-500">Contact Email:</span> {{ $vendor->contact_email ?? '–' }}</div>
                    <div><span class="text-gray-500">Contact Phone:</span> {{ $vendor->contact_phone ?? '–' }}</div>
                    <div><span class="text-gray-500">Division:</span> {{ $vendor->division->name ?? '–' }}</div>
                    <div><span class="text-gray-500">District:</span> {{ $vendor->district->name ?? '–' }}</div>
                    <div class="md:col-span-2"><span class="text-gray-500">Address:</span> {{ $vendor->address ?? '–' }}</div>
                    <div class="md:col-span-2"><span class="text-gray-500">Description:</span> {{ $vendor->description ?? '–' }}</div>
                </div>
            </div>

            <!-- Recent Orders -->
            <div class="bg-white rounded-xl shadow-sm border overflow-hidden">
                <div class="px-6 py-4 border-b"><h2 class="font-bold text-gray-800">Recent Orders</h2></div>
                <div class="divide-y">
                    @forelse($recentOrders ?? [] as $order)
                    <div class="px-6 py-3 flex items-center justify-between">
                        <div>
                            <p class="font-semibold text-sm">#{{ $order->order_number }}</p>
                            <p class="text-xs text-gray-500">{{ $order->created_at->format('M d, Y') }}</p>
                        </div>
                        <div class="text-right">
                            <p class="font-semibold text-sm">৳{{ number_format($order->total, 2) }}</p>
                            <p class="text-xs {{ $order->status === 'delivered' ? 'text-green-600' : 'text-gray-500' }}">{{ ucfirst($order->status) }}</p>
                        </div>
                    </div>
                    @empty
                    <div class="px-6 py-8 text-center text-gray-400 text-sm">No orders</div>
                    @endforelse
                </div>
            </div>

            <!-- Products -->
            <div class="bg-white rounded-xl shadow-sm border overflow-hidden">
                <div class="px-6 py-4 border-b"><h2 class="font-bold text-gray-800">Products</h2></div>
                <div class="divide-y">
                    @forelse($vendor->products ?? [] as $product)
                    <div class="px-6 py-3 flex items-center justify-between">
                        <div class="flex items-center gap-3">
                            @if($product->images->first())
                            <img src="{{ asset('storage/' . $product->images->first()->path) }}" class="w-10 h-10 rounded-lg object-cover">
                            @endif
                            <div>
                                <p class="font-semibold text-sm">{{ Str::limit($product->name, 40) }}</p>
                                <p class="text-xs text-gray-500">৳{{ number_format($product->price) }} • Stock: {{ $product->stock }}</p>
                            </div>
                        </div>
                        <span class="px-2 py-0.5 rounded-full text-xs font-semibold {{ $product->status === 'active' ? 'bg-green-100 text-green-700' : 'bg-yellow-100 text-yellow-700' }}">{{ ucfirst($product->status) }}</span>
                    </div>
                    @empty
                    <div class="px-6 py-8 text-center text-gray-400 text-sm">No products</div>
                    @endforelse
                </div>
            </div>
        </div>

        <!-- Sidebar -->
        <div class="space-y-6">
            <!-- Owner Info -->
            <div class="bg-white rounded-xl shadow-sm border p-6">
                <h3 class="font-bold text-gray-800 mb-3">Owner</h3>
                <div class="text-sm space-y-2">
                    <p class="font-semibold">{{ $vendor->user->name ?? 'N/A' }}</p>
                    <p class="text-gray-500">{{ $vendor->user->email ?? '' }}</p>
                    <p class="text-gray-500">{{ $vendor->user->phone ?? '' }}</p>
                    <p class="text-gray-400 text-xs">Joined: {{ $vendor->created_at->format('M d, Y') }}</p>
                </div>
            </div>

            <!-- KYC Status -->
            <div class="bg-white rounded-xl shadow-sm border p-6">
                <h3 class="font-bold text-gray-800 mb-3">KYC Verification</h3>
                @php $kycStatus = $vendor->kyc_status ?? 'pending'; @endphp
                <span class="px-3 py-1 rounded-full text-sm font-semibold {{ $kycStatus === 'verified' ? 'bg-green-100 text-green-700' : ($kycStatus === 'submitted' ? 'bg-yellow-100 text-yellow-700' : ($kycStatus === 'rejected' ? 'bg-red-100 text-red-700' : 'bg-gray-100 text-gray-600')) }}">{{ ucfirst($kycStatus) }}</span>
                @if($kycStatus === 'submitted')
                <div class="mt-4 space-y-2">
                    <form method="POST" action="{{ route('admin.kyc.approve', $vendor) }}">
                        @csrf @method('PATCH')
                        <button type="submit" class="w-full bg-green-600 text-white py-2 rounded-lg text-sm font-semibold hover:bg-green-700 transition">Approve KYC</button>
                    </form>
                    <form method="POST" action="{{ route('admin.kyc.reject', $vendor) }}" x-data="{ reason: '' }">
                        @csrf @method('PATCH')
                        <input type="text" name="reason" x-model="reason" placeholder="Rejection reason" class="w-full border rounded-lg px-3 py-2 text-sm mb-2">
                        <button type="submit" class="w-full bg-red-600 text-white py-2 rounded-lg text-sm font-semibold hover:bg-red-700 transition" :disabled="!reason">Reject KYC</button>
                    </form>
                </div>
                @endif
            </div>

            <!-- Commission -->
            <div class="bg-white rounded-xl shadow-sm border p-6">
                <h3 class="font-bold text-gray-800 mb-3">Commission</h3>
                <form method="POST" action="{{ route('admin.vendors.commission', $vendor) }}">
                    @csrf @method('PATCH')
                    <div class="flex items-center gap-2">
                        <input type="number" name="commission_rate" value="{{ old('commission_rate', $vendor->commission_rate ?? 10) }}" min="0" max="100" step="0.1" class="w-20 border rounded-lg px-3 py-2 text-sm">
                        <span class="text-sm text-gray-500">%</span>
                        <button type="submit" class="bg-indigo-600 text-white px-3 py-2 rounded-lg text-sm hover:bg-indigo-700 transition">Save</button>
                    </div>
                </form>
            </div>

            <!-- Balance -->
            <div class="bg-white rounded-xl shadow-sm border p-6">
                <h3 class="font-bold text-gray-800 mb-3">Balance</h3>
                <div class="text-sm space-y-1">
                    <div class="flex justify-between"><span class="text-gray-500">Available</span><span class="font-bold text-green-600">৳{{ number_format($vendor->balance ?? 0, 2) }}</span></div>
                    <div class="flex justify-between"><span class="text-gray-500">Total Paid</span><span>৳{{ number_format($vendor->total_paid ?? 0, 2) }}</span></div>
                </div>
            </div>
        </div>
    </div>
</div>
@endsection
