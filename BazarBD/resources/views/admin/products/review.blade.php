@extends('layouts.admin')

@section('title', 'Product Review Queue – BazarBD Admin')

@section('content')
<div class="space-y-6">
    <h1 class="text-2xl font-bold text-gray-900">Product Review Queue</h1>

    @include('components.flash-message')

    <div class="space-y-4">
        @forelse($products ?? [] as $product)
        <div class="bg-white rounded-xl shadow-sm border p-6">
            <div class="flex gap-6">
                <div class="flex-shrink-0">
                    @if($product->images->first())
                    <img src="{{ asset('storage/' . $product->images->first()->path) }}" class="w-32 h-32 rounded-lg object-cover">
                    @else
                    <div class="w-32 h-32 bg-gray-100 rounded-lg"></div>
                    @endif
                </div>
                <div class="flex-1">
                    <div class="flex items-start justify-between">
                        <div>
                            <h3 class="font-bold text-gray-800 text-lg">{{ $product->name }}</h3>
                            <p class="text-sm text-gray-500">by <strong>{{ $product->vendor->store_name ?? 'Unknown' }}</strong> • {{ $product->category->name ?? '–' }}</p>
                        </div>
                        <span class="px-3 py-1 rounded-full text-xs font-semibold bg-yellow-100 text-yellow-700">Pending Review</span>
                    </div>
                    <p class="text-sm text-gray-600 mt-2 line-clamp-2">{{ $product->description }}</p>
                    <div class="flex gap-6 mt-3 text-sm">
                        <span><strong>Price:</strong> ৳{{ number_format($product->price, 2) }}</span>
                        @if($product->sale_price) <span><strong>Sale:</strong> ৳{{ number_format($product->sale_price, 2) }}</span> @endif
                        <span><strong>Stock:</strong> {{ $product->stock }}</span>
                        <span><strong>SKU:</strong> {{ $product->sku ?? '–' }}</span>
                    </div>
                    @if($product->images->count() > 1)
                    <div class="flex gap-2 mt-3">
                        @foreach($product->images->skip(1)->take(5) as $img)
                        <img src="{{ asset('storage/' . $img->path) }}" class="w-16 h-16 rounded-lg object-cover border">
                        @endforeach
                    </div>
                    @endif
                    <div class="flex gap-3 mt-4">
                        <form method="POST" action="{{ route('admin.products.approve', $product) }}">
                            @csrf @method('PATCH')
                            <button type="submit" class="bg-green-600 text-white px-5 py-2 rounded-lg text-sm font-semibold hover:bg-green-700 transition">Approve</button>
                        </form>
                        <form method="POST" action="{{ route('admin.products.reject', $product) }}" class="flex gap-2">
                            @csrf @method('PATCH')
                            <input type="text" name="reason" placeholder="Rejection reason (optional)" class="border rounded-lg px-3 py-2 text-sm w-64">
                            <button type="submit" class="bg-red-600 text-white px-5 py-2 rounded-lg text-sm font-semibold hover:bg-red-700 transition">Reject</button>
                        </form>
                    </div>
                </div>
            </div>
        </div>
        @empty
        <div class="bg-white rounded-xl shadow-sm border p-12 text-center">
            <div class="text-4xl mb-2">✅</div>
            <p class="text-gray-500">All products reviewed! No pending products.</p>
        </div>
        @endforelse
    </div>

    @if(isset($products) && $products->hasPages())
    <div>{{ $products->withQueryString()->links() }}</div>
    @endif
</div>
@endsection
