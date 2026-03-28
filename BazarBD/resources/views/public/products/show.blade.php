@extends('layouts.app')

@section('title', ($product->meta_title ?? $product->name) . ' – BazarBD')
@section('meta_description', $product->meta_description ?? Str::limit($product->short_description, 160))

@section('content')
<div class="max-w-7xl mx-auto px-4 py-8">
    @include('components.breadcrumb', ['items' => [
        ['label' => 'Home', 'url' => '/'],
        ['label' => $product->category->name ?? 'Products', 'url' => route('categories.show', $product->category->slug ?? '')],
        ['label' => $product->name]
    ]])

    <div class="grid lg:grid-cols-2 gap-8 mb-12">
        <!-- Image Gallery -->
        <div>
            <div id="product-image-container" class="overflow-hidden rounded-xl bg-gray-100 mb-4 cursor-crosshair">
                <img id="main-product-image"
                     src="{{ $product->images->first() ? asset('storage/' . $product->images->first()->path) : asset('images/placeholder.png') }}"
                     alt="{{ $product->name }}"
                     class="w-full h-96 object-contain transition-transform duration-200">
            </div>
            <div class="flex gap-2 overflow-x-auto pb-2">
                @foreach($product->images as $image)
                <button class="product-thumbnail flex-none w-20 h-20 rounded-lg overflow-hidden border-2 {{ $loop->first ? 'ring-2 ring-[var(--division-primary)]' : 'border-gray-200' }} hover:border-[var(--division-primary)] transition"
                        data-full="{{ asset('storage/' . $image->path) }}">
                    <img src="{{ asset('storage/' . $image->path) }}" alt="{{ $product->name }}" class="w-full h-full object-cover">
                </button>
                @endforeach
            </div>
        </div>

        <!-- Product Info -->
        <div>
            <h1 class="text-2xl sm:text-3xl font-bold text-gray-900 mb-2">{{ $product->name }}</h1>

            <!-- Rating -->
            <div class="flex items-center gap-2 mb-4">
                @include('components.star-rating', ['rating' => $product->reviews_avg_rating ?? 0])
                <span class="text-sm text-gray-500">({{ $product->reviews_count ?? 0 }} reviews)</span>
                @if($product->vendor)
                    <span class="text-gray-300">|</span>
                    <a href="{{ route('store.show', $product->vendor->slug ?? '') }}" class="text-sm text-[var(--division-primary)] hover:underline">
                        {{ $product->vendor->store_name }}
                    </a>
                @endif
            </div>

            <!-- Price -->
            <div class="flex items-baseline gap-3 mb-6">
                @if($product->sale_price && $product->sale_price < $product->price)
                    <span id="product-price" class="text-3xl font-bold text-[var(--division-primary)]">৳{{ number_format($product->sale_price) }}</span>
                    <span class="text-xl text-gray-400 line-through">৳{{ number_format($product->price) }}</span>
                    <span class="bg-red-100 text-red-600 text-sm font-semibold px-2 py-0.5 rounded">
                        -{{ round((($product->price - $product->sale_price) / $product->price) * 100) }}%
                    </span>
                @else
                    <span id="product-price" class="text-3xl font-bold text-[var(--division-primary)]">৳{{ number_format($product->price) }}</span>
                @endif
            </div>

            <!-- Sale Countdown -->
            @if($product->sale_end && $product->sale_end > now())
            <div class="bg-red-50 border border-red-200 rounded-lg p-3 mb-4 flex items-center gap-3">
                <span class="text-red-600 font-semibold text-sm">Sale ends in:</span>
                <div class="text-red-600 font-mono font-bold" data-countdown="{{ $product->sale_end->toISOString() }}">
                    <span data-cd-hours>00</span>:<span data-cd-minutes>00</span>:<span data-cd-seconds>00</span>
                </div>
            </div>
            @endif

            <!-- Stock -->
            <div class="mb-4">
                @if($product->stock > 10)
                    <span id="product-stock" class="text-green-600 font-medium text-sm">✓ In Stock</span>
                @elseif($product->stock > 0)
                    <span id="product-stock" class="text-orange-500 font-medium text-sm">⚠ Only {{ $product->stock }} left</span>
                @else
                    <span id="product-stock" class="text-red-600 font-medium text-sm">✗ Out of Stock</span>
                @endif
            </div>

            <!-- Short Description -->
            @if($product->short_description)
            <p class="text-gray-600 mb-6">{{ $product->short_description }}</p>
            @endif

            <!-- Variant Selector -->
            @if($product->variants->count())
            <div class="space-y-4 mb-6">
                @php
                    $attributes = $product->variants->groupBy('attribute_name');
                @endphp
                @foreach($attributes as $name => $variants)
                <div data-variant-group="{{ $name }}">
                    <h4 class="text-sm font-semibold text-gray-700 mb-2">{{ $name }}</h4>
                    <div class="flex flex-wrap gap-2">
                        @foreach($variants as $variant)
                        <button type="button" data-variant="{{ $variant->id }}" data-price="{{ $variant->price }}" data-stock="{{ $variant->stock }}"
                                class="px-4 py-2 border-2 border-gray-200 rounded-lg text-sm font-medium hover:border-[var(--division-primary)] transition {{ $loop->first ? 'ring-2 ring-[var(--division-primary)]' : '' }}">
                            {{ $variant->attribute_value }}
                        </button>
                        @endforeach
                    </div>
                </div>
                @endforeach
                <input type="hidden" id="selected-variant" value="{{ $product->variants->first()->id ?? '' }}">
            </div>
            @endif

            <!-- Quantity & Add to Cart -->
            @if($product->stock > 0)
            <div class="flex items-center gap-4 mb-6">
                <div class="flex items-center border rounded-lg" data-quantity-group>
                    <button data-quantity-decrement class="px-3 py-2 text-gray-600 hover:bg-gray-100 transition">−</button>
                    <input type="number" value="1" min="1" max="{{ $product->stock }}" class="w-16 text-center border-x py-2 focus:outline-none">
                    <button data-quantity-increment class="px-3 py-2 text-gray-600 hover:bg-gray-100 transition">+</button>
                </div>
                <button onclick="addToCart({{ $product->id }}, document.querySelector('[data-quantity-group] input').value, document.getElementById('selected-variant')?.value || null)"
                        class="flex-1 bg-[var(--division-primary)] text-white py-3 rounded-lg font-semibold hover:opacity-90 transition flex items-center justify-center gap-2">
                    <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 3h2l.4 2M7 13h10l4-8H5.4M7 13L5.4 5M7 13l-2.293 2.293c-.63.63-.184 1.707.707 1.707H17m0 0a2 2 0 100 4 2 2 0 000-4zm-8 2a2 2 0 100 4 2 2 0 000-4z"/></svg>
                    Add to Cart
                </button>
            </div>
            <a href="{{ route('checkout.index') }}" onclick="addToCart({{ $product->id }})" class="block w-full text-center border-2 border-[var(--division-primary)] text-[var(--division-primary)] py-3 rounded-lg font-semibold hover:bg-[var(--division-primary)] hover:text-white transition mb-6">
                Buy Now
            </a>
            @endif

            <!-- Wishlist & Share -->
            <div class="flex items-center gap-4 mb-6">
                <button data-wishlist="{{ $product->id }}" class="flex items-center gap-2 text-gray-400 hover:text-red-500 transition">
                    <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4.318 6.318a4.5 4.5 0 000 6.364L12 20.364l7.682-7.682a4.5 4.5 0 00-6.364-6.364L12 7.636l-1.318-1.318a4.5 4.5 0 00-6.364 0z"/></svg>
                    Add to Wishlist
                </button>
                <a href="https://www.facebook.com/sharer/sharer.php?u={{ urlencode(request()->url()) }}" target="_blank" rel="noopener" class="text-blue-600 hover:text-blue-700">
                    <svg class="w-5 h-5" fill="currentColor" viewBox="0 0 24 24"><path d="M18.77 7.46H14.5v-1.9c0-.9.6-1.1 1-1.1h3V.5h-4.33C10.24.5 9.5 3.44 9.5 5.32v2.15h-3v4h3v12h5v-12h3.85l.42-4z"/></svg>
                </a>
                <a href="https://wa.me/?text={{ urlencode($product->name . ' - ' . request()->url()) }}" target="_blank" rel="noopener" class="text-green-600 hover:text-green-700">
                    <svg class="w-5 h-5" fill="currentColor" viewBox="0 0 24 24"><path d="M17.472 14.382c-.297-.149-1.758-.867-2.03-.967-.273-.099-.471-.148-.67.15-.197.297-.767.966-.94 1.164-.173.199-.347.223-.644.075-.297-.15-1.255-.463-2.39-1.475-.883-.788-1.48-1.761-1.653-2.059-.173-.297-.018-.458.13-.606.134-.133.298-.347.446-.52.149-.174.198-.298.298-.497.099-.198.05-.371-.025-.52-.075-.149-.669-1.612-.916-2.207-.242-.579-.487-.5-.669-.51-.173-.008-.371-.01-.57-.01-.198 0-.52.074-.792.372-.272.297-1.04 1.016-1.04 2.479 0 1.462 1.065 2.875 1.213 3.074.149.198 2.096 3.2 5.077 4.487.709.306 1.262.489 1.694.625.712.227 1.36.195 1.871.118.571-.085 1.758-.719 2.006-1.413.248-.694.248-1.289.173-1.413-.074-.124-.272-.198-.57-.347z"/><path d="M12 0C5.373 0 0 5.373 0 12c0 2.625.846 5.059 2.284 7.034L.789 23.492l4.647-1.516A11.94 11.94 0 0012 24c6.627 0 12-5.373 12-12S18.627 0 12 0zm0 22c-2.387 0-4.592-.758-6.397-2.046l-.459-.298-2.761.901.87-2.682-.326-.479A9.955 9.955 0 012 12C2 6.486 6.486 2 12 2s10 4.486 10 10-4.486 10-10 10z"/></svg>
                </a>
            </div>

            <!-- Vendor Mini-Card -->
            @if($product->vendor)
            <div class="bg-gray-50 rounded-xl p-4 flex items-center gap-4">
                <div class="w-12 h-12 rounded-full bg-gray-200 flex items-center justify-center flex-shrink-0 overflow-hidden">
                    @if($product->vendor->logo)
                        <img src="{{ asset('storage/' . $product->vendor->logo) }}" alt="{{ $product->vendor->store_name }}" class="w-full h-full object-cover">
                    @else
                        <span class="text-xl">🏪</span>
                    @endif
                </div>
                <div class="flex-1 min-w-0">
                    <h4 class="font-semibold text-gray-800 truncate">
                        {{ $product->vendor->store_name }}
                        @if($product->vendor->is_verified)
                            <span class="text-blue-500 text-sm" title="Verified">✅</span>
                        @endif
                    </h4>
                    <div class="flex items-center gap-2 text-sm text-gray-500">
                        @include('components.star-rating', ['rating' => $product->vendor->reviews_avg ?? 0, 'size' => 'sm'])
                        <span>{{ $product->vendor->products_count ?? 0 }} products</span>
                    </div>
                </div>
                <div class="flex gap-2">
                    <a href="{{ route('store.show', $product->vendor->slug) }}" class="px-4 py-2 bg-[var(--division-primary)] text-white text-sm rounded-lg hover:opacity-90 transition">
                        Visit Store
                    </a>
                    @if($product->vendor->whatsapp)
                    <a href="https://wa.me/{{ $product->vendor->whatsapp }}" target="_blank" rel="noopener" class="p-2 text-green-600 border border-green-200 rounded-lg hover:bg-green-50 transition">
                        <svg class="w-5 h-5" fill="currentColor" viewBox="0 0 24 24"><path d="M17.472 14.382c-.297-.149-1.758-.867-2.03-.967-.273-.099-.471-.148-.67.15-.197.297-.767.966-.94 1.164-.173.199-.347.223-.644.075-.297-.15-1.255-.463-2.39-1.475-.883-.788-1.48-1.761-1.653-2.059-.173-.297-.018-.458.13-.606.134-.133.298-.347.446-.52.149-.174.198-.298.298-.497.099-.198.05-.371-.025-.52-.075-.149-.669-1.612-.916-2.207-.242-.579-.487-.5-.669-.51-.173-.008-.371-.01-.57-.01-.198 0-.52.074-.792.372-.272.297-1.04 1.016-1.04 2.479 0 1.462 1.065 2.875 1.213 3.074.149.198 2.096 3.2 5.077 4.487.709.306 1.262.489 1.694.625.712.227 1.36.195 1.871.118.571-.085 1.758-.719 2.006-1.413.248-.694.248-1.289.173-1.413-.074-.124-.272-.198-.57-.347z"/></svg>
                    </a>
                    @endif
                </div>
            </div>
            @endif
        </div>
    </div>

    <!-- Tabs -->
    <div class="mb-12" x-data="{ tab: 'description' }">
        <div class="border-b flex gap-6 overflow-x-auto">
            <button @click="tab='description'" :class="tab === 'description' ? 'border-[var(--division-primary)] text-[var(--division-primary)]' : 'border-transparent text-gray-500'" class="pb-3 border-b-2 font-medium text-sm whitespace-nowrap transition">Description</button>
            <button @click="tab='specifications'" :class="tab === 'specifications' ? 'border-[var(--division-primary)] text-[var(--division-primary)]' : 'border-transparent text-gray-500'" class="pb-3 border-b-2 font-medium text-sm whitespace-nowrap transition">Specifications</button>
            <button @click="tab='reviews'" :class="tab === 'reviews' ? 'border-[var(--division-primary)] text-[var(--division-primary)]' : 'border-transparent text-gray-500'" class="pb-3 border-b-2 font-medium text-sm whitespace-nowrap transition">Reviews ({{ $product->reviews_count ?? 0 }})</button>
            <button @click="tab='shipping'" :class="tab === 'shipping' ? 'border-[var(--division-primary)] text-[var(--division-primary)]' : 'border-transparent text-gray-500'" class="pb-3 border-b-2 font-medium text-sm whitespace-nowrap transition">Shipping Info</button>
        </div>

        <div class="py-6">
            <div x-show="tab === 'description'" class="prose max-w-none">
                {!! $product->description !!}
            </div>

            <div x-show="tab === 'specifications'" x-cloak>
                @if($product->specifications)
                <table class="w-full">
                    <tbody>
                        @foreach(json_decode($product->specifications, true) ?? [] as $key => $value)
                        <tr class="border-b">
                            <td class="py-3 px-4 font-medium text-gray-700 bg-gray-50 w-1/3">{{ $key }}</td>
                            <td class="py-3 px-4 text-gray-600">{{ $value }}</td>
                        </tr>
                        @endforeach
                    </tbody>
                </table>
                @else
                <p class="text-gray-500">No specifications available.</p>
                @endif
            </div>

            <div x-show="tab === 'reviews'" x-cloak>
                @if(isset($reviews) && $reviews->count())
                    <div class="space-y-6">
                        @foreach($reviews as $review)
                            @include('components.review-card', ['review' => $review])
                        @endforeach
                    </div>
                    <div class="mt-6">{{ $reviews->fragment('reviews')->links() }}</div>
                @else
                    <p class="text-gray-500">No reviews yet. Be the first to review this product!</p>
                @endif
            </div>

            <div x-show="tab === 'shipping'" x-cloak>
                <div class="space-y-4">
                    <div class="flex items-start gap-3">
                        <span class="text-2xl">🚚</span>
                        <div>
                            <h4 class="font-semibold text-gray-800">Standard Delivery</h4>
                            <p class="text-gray-600 text-sm">3–5 business days within your division</p>
                        </div>
                    </div>
                    <div class="flex items-start gap-3">
                        <span class="text-2xl">⚡</span>
                        <div>
                            <h4 class="font-semibold text-gray-800">Express Delivery</h4>
                            <p class="text-gray-600 text-sm">1–2 business days (available in select districts)</p>
                        </div>
                    </div>
                    <div class="flex items-start gap-3">
                        <span class="text-2xl">↩️</span>
                        <div>
                            <h4 class="font-semibold text-gray-800">Easy Returns</h4>
                            <p class="text-gray-600 text-sm">7-day return policy from delivery date</p>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <!-- Related Products -->
    @if(isset($relatedProducts) && $relatedProducts->count())
    <section>
        <h2 class="text-2xl font-bold text-gray-800 mb-6">Related Products</h2>
        <div class="grid grid-cols-2 md:grid-cols-3 lg:grid-cols-5 gap-6">
            @foreach($relatedProducts as $related)
                @include('components.product-card', ['product' => $related])
            @endforeach
        </div>
    </section>
    @endif
</div>
@endsection

@section('scripts')
<script src="{{ asset('js/product.js') }}"></script>
<script src="{{ asset('js/countdown.js') }}"></script>
@endsection
