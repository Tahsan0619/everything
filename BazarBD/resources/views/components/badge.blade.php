@props(['type' => 'default', 'text' => ''])

@php
    $styles = match($type) {
        'verified' => 'bg-blue-100 text-blue-700',
        'new' => 'bg-green-100 text-green-700',
        'top-rated' => 'bg-yellow-100 text-yellow-700',
        'featured' => 'bg-purple-100 text-purple-700',
        'sale' => 'bg-red-100 text-red-700',
        'popular' => 'bg-orange-100 text-orange-700',
        'free-shipping' => 'bg-teal-100 text-teal-700',
        'local' => 'bg-indigo-100 text-indigo-700',
        default => 'bg-gray-100 text-gray-700',
    };

    $icons = match($type) {
        'verified' => '<path fill-rule="evenodd" d="M6.267 3.455a3.066 3.066 0 001.745-.723 3.066 3.066 0 013.976 0 3.066 3.066 0 001.745.723 3.066 3.066 0 012.812 2.812c.051.643.304 1.254.723 1.745a3.066 3.066 0 010 3.976 3.066 3.066 0 00-.723 1.745 3.066 3.066 0 01-2.812 2.812 3.066 3.066 0 00-1.745.723 3.066 3.066 0 01-3.976 0 3.066 3.066 0 00-1.745-.723 3.066 3.066 0 01-2.812-2.812 3.066 3.066 0 00-.723-1.745 3.066 3.066 0 010-3.976 3.066 3.066 0 00.723-1.745 3.066 3.066 0 012.812-2.812zm7.44 5.252a1 1 0 00-1.414-1.414L9 10.586 7.707 9.293a1 1 0 00-1.414 1.414l2 2a1 1 0 001.414 0l4-4z" clip-rule="evenodd"/>',
        'top-rated' => '<path d="M9.049 2.927c.3-.921 1.603-.921 1.902 0l1.07 3.292a1 1 0 00.95.69h3.462c.969 0 1.371 1.24.588 1.81l-2.8 2.034a1 1 0 00-.364 1.118l1.07 3.292c.3.921-.755 1.688-1.54 1.118l-2.8-2.034a1 1 0 00-1.175 0l-2.8 2.034c-.784.57-1.838-.197-1.539-1.118l1.07-3.292a1 1 0 00-.364-1.118L2.98 8.72c-.783-.57-.38-1.81.588-1.81h3.461a1 1 0 00.951-.69l1.07-3.292z"/>',
        default => null,
    };

    $label = $text ?: match($type) {
        'verified' => 'Verified',
        'new' => 'New',
        'top-rated' => 'Top Rated',
        'featured' => 'Featured',
        'sale' => 'Sale',
        'popular' => 'Popular',
        'free-shipping' => 'Free Shipping',
        'local' => 'Local',
        default => 'Badge',
    };
@endphp

<span class="inline-flex items-center gap-1 px-2 py-0.5 rounded text-xs font-semibold {{ $styles }}">
    @if($icons)
    <svg class="w-3.5 h-3.5" fill="currentColor" viewBox="0 0 20 20">{!! $icons !!}</svg>
    @endif
    {{ $label }}
</span>
