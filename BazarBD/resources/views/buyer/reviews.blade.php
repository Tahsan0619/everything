@extends('layouts.buyer')

@section('title', 'My Reviews – BazarBD')

@section('content')
<div class="space-y-6">
    <h1 class="text-2xl font-bold text-gray-900">My Reviews</h1>

    <!-- Pending Reviews -->
    @if(isset($pendingProducts) && $pendingProducts->count())
    <div class="bg-white rounded-xl shadow-sm border">
        <h2 class="font-bold text-gray-800 p-4 border-b">Pending Reviews</h2>
        <div class="divide-y">
            @foreach($pendingProducts as $product)
            <div class="p-4" x-data="{ showForm: false }">
                <div class="flex items-center justify-between">
                    <div class="flex items-center gap-3">
                        <div class="w-12 h-12 rounded-lg bg-gray-100 overflow-hidden flex-shrink-0">
                            @if($product->primaryImage)
                                <img src="{{ asset('storage/' . $product->primaryImage->image_path) }}" class="w-full h-full object-cover">
                            @else
                                <div class="w-full h-full flex items-center justify-center">📦</div>
                            @endif
                        </div>
                        <div>
                            <a href="{{ route('products.show', $product->slug) }}" class="font-medium text-gray-800 hover:text-[var(--division-primary)]">{{ $product->name }}</a>
                            <p class="text-xs text-gray-500">Purchased {{ $product->pivot->created_at ?? '' }}</p>
                        </div>
                    </div>
                    <button @click="showForm = !showForm" class="bg-[var(--division-primary)] text-white px-4 py-2 rounded-lg text-sm hover:opacity-90 transition">Write Review</button>
                </div>

                <!-- Review Form -->
                <div x-show="showForm" x-collapse class="mt-4 border-t pt-4">
                    <form method="POST" action="{{ route('buyer.reviews.store') }}">
                        @csrf
                        <input type="hidden" name="product_id" value="{{ $product->id }}">

                        <div class="mb-3" x-data="{ rating: 0 }">
                            <label class="block text-sm font-medium text-gray-700 mb-1">Rating</label>
                            <div class="flex gap-1">
                                @for($i = 1; $i <= 5; $i++)
                                <button type="button" @click="rating = {{ $i }}" class="text-2xl focus:outline-none" :class="rating >= {{ $i }} ? 'text-yellow-400' : 'text-gray-300'">★</button>
                                @endfor
                            </div>
                            <input type="hidden" name="rating" :value="rating">
                        </div>

                        <div class="mb-3">
                            <label class="block text-sm font-medium text-gray-700 mb-1">Your Review</label>
                            <textarea name="comment" rows="3" required class="w-full border rounded-lg px-3 py-2 text-sm focus:ring-2 focus:ring-[var(--division-primary)]" placeholder="Share your experience..."></textarea>
                        </div>

                        <button type="submit" class="bg-[var(--division-primary)] text-white px-6 py-2 rounded-lg text-sm hover:opacity-90 transition">Submit Review</button>
                    </form>
                </div>
            </div>
            @endforeach
        </div>
    </div>
    @endif

    <!-- My Reviews -->
    @if(isset($reviews) && $reviews->count())
    <div class="bg-white rounded-xl shadow-sm border">
        <h2 class="font-bold text-gray-800 p-4 border-b">My Reviews</h2>
        <div class="divide-y">
            @foreach($reviews as $review)
            <div class="p-4">
                <div class="flex items-start gap-3">
                    <div class="w-12 h-12 rounded-lg bg-gray-100 overflow-hidden flex-shrink-0">
                        @if($review->product && $review->product->primaryImage)
                            <img src="{{ asset('storage/' . $review->product->primaryImage->image_path) }}" class="w-full h-full object-cover">
                        @else
                            <div class="w-full h-full flex items-center justify-center">📦</div>
                        @endif
                    </div>
                    <div class="flex-1">
                        <a href="{{ $review->product ? route('products.show', $review->product->slug) : '#' }}" class="font-medium text-gray-800 hover:text-[var(--division-primary)]">{{ $review->product->name ?? 'Product' }}</a>
                        <div class="flex items-center gap-2 mt-1">
                            @include('components.star-rating', ['rating' => $review->rating])
                            <span class="text-xs text-gray-400">{{ $review->created_at->format('M d, Y') }}</span>
                        </div>
                        <p class="text-sm text-gray-600 mt-2">{{ $review->comment }}</p>
                        @if($review->vendor_reply)
                        <div class="bg-gray-50 rounded-lg p-3 mt-2">
                            <p class="text-xs text-gray-500 font-medium">Vendor Reply:</p>
                            <p class="text-sm text-gray-600">{{ $review->vendor_reply }}</p>
                        </div>
                        @endif
                    </div>
                </div>
            </div>
            @endforeach
        </div>
    </div>
    <div class="mt-4">{{ $reviews->links() }}</div>
    @elseif(!isset($pendingProducts) || !$pendingProducts->count())
        @include('components.empty-state', ['message' => 'No reviews yet. Purchase products to leave reviews!', 'icon' => '⭐'])
    @endif
</div>
@endsection
