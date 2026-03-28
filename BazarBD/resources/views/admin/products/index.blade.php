@extends('layouts.admin')

@section('title', 'Products – BazarBD Admin')

@section('content')
<div class="space-y-6">
    <h1 class="text-2xl font-bold text-gray-900">All Products</h1>

    @include('components.flash-message')

    <div class="bg-white rounded-xl shadow-sm border p-4">
        <form method="GET" class="flex flex-wrap gap-3 items-end">
            <div>
                <label class="text-xs text-gray-500">Status</label>
                <select name="status" class="border rounded-lg px-3 py-2 text-sm">
                    <option value="">All</option>
                    <option value="active" {{ request('status') == 'active' ? 'selected' : '' }}>Active</option>
                    <option value="pending" {{ request('status') == 'pending' ? 'selected' : '' }}>Pending</option>
                    <option value="rejected" {{ request('status') == 'rejected' ? 'selected' : '' }}>Rejected</option>
                    <option value="draft" {{ request('status') == 'draft' ? 'selected' : '' }}>Draft</option>
                </select>
            </div>
            <div>
                <label class="text-xs text-gray-500">Search</label>
                <input type="text" name="q" value="{{ request('q') }}" placeholder="Product name or vendor" class="border rounded-lg px-3 py-2 text-sm">
            </div>
            <button type="submit" class="bg-indigo-600 text-white px-4 py-2 rounded-lg text-sm">Filter</button>
            <a href="{{ route('admin.products.index') }}" class="text-sm text-gray-500 hover:underline">Clear</a>
        </form>
    </div>

    <div class="bg-white rounded-xl shadow-sm border overflow-hidden">
        <div class="overflow-x-auto">
            <table class="min-w-full">
                <thead class="bg-gray-50 border-b">
                    <tr>
                        <th class="px-4 py-3 text-left text-xs font-semibold text-gray-600">Product</th>
                        <th class="px-4 py-3 text-left text-xs font-semibold text-gray-600">Vendor</th>
                        <th class="px-4 py-3 text-left text-xs font-semibold text-gray-600">Category</th>
                        <th class="px-4 py-3 text-right text-xs font-semibold text-gray-600">Price</th>
                        <th class="px-4 py-3 text-center text-xs font-semibold text-gray-600">Stock</th>
                        <th class="px-4 py-3 text-center text-xs font-semibold text-gray-600">Status</th>
                        <th class="px-4 py-3 text-center text-xs font-semibold text-gray-600">Actions</th>
                    </tr>
                </thead>
                <tbody class="divide-y">
                    @forelse($products ?? [] as $product)
                    <tr class="hover:bg-gray-50">
                        <td class="px-4 py-3">
                            <div class="flex items-center gap-3">
                                @if($product->images->first())
                                <img src="{{ asset('storage/' . $product->images->first()->path) }}" class="w-10 h-10 rounded-lg object-cover">
                                @else
                                <div class="w-10 h-10 bg-gray-100 rounded-lg"></div>
                                @endif
                                <span class="text-sm font-semibold">{{ Str::limit($product->name, 35) }}</span>
                            </div>
                        </td>
                        <td class="px-4 py-3 text-sm">{{ $product->vendor->store_name ?? 'N/A' }}</td>
                        <td class="px-4 py-3 text-sm text-gray-500">{{ $product->category->name ?? '–' }}</td>
                        <td class="px-4 py-3 text-sm text-right font-semibold">৳{{ number_format($product->price) }}</td>
                        <td class="px-4 py-3 text-center">
                            <span class="text-sm {{ $product->stock <= 0 ? 'text-red-600 font-bold' : ($product->stock < 10 ? 'text-yellow-600' : 'text-gray-700') }}">{{ $product->stock }}</span>
                        </td>
                        <td class="px-4 py-3 text-center">
                            @php $sc = ['active'=>'bg-green-100 text-green-700','pending'=>'bg-yellow-100 text-yellow-700','rejected'=>'bg-red-100 text-red-700','draft'=>'bg-gray-100 text-gray-600']; @endphp
                            <span class="px-2 py-0.5 rounded-full text-xs font-semibold {{ $sc[$product->status] ?? 'bg-gray-100' }}">{{ ucfirst($product->status) }}</span>
                        </td>
                        <td class="px-4 py-3 text-center">
                            <div class="flex items-center justify-center gap-2">
                                @if($product->status === 'pending')
                                <form method="POST" action="{{ route('admin.products.approve', $product) }}">@csrf @method('PATCH')
                                    <button class="text-green-600 text-sm hover:underline">Approve</button>
                                </form>
                                <form method="POST" action="{{ route('admin.products.reject', $product) }}">@csrf @method('PATCH')
                                    <button class="text-red-600 text-sm hover:underline">Reject</button>
                                </form>
                                @endif
                                <form method="POST" action="{{ route('admin.products.destroy', $product) }}" onsubmit="return confirm('Delete this product?')">
                                    @csrf @method('DELETE')
                                    <button class="text-red-400 text-sm hover:underline">Delete</button>
                                </form>
                            </div>
                        </td>
                    </tr>
                    @empty
                    <tr><td colspan="7" class="px-4 py-12 text-center text-gray-400">No products found.</td></tr>
                    @endforelse
                </tbody>
            </table>
        </div>
        @if(isset($products) && $products->hasPages())
        <div class="px-4 py-3 border-t">{{ $products->withQueryString()->links() }}</div>
        @endif
    </div>
</div>
@endsection
