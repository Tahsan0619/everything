@props(['vendor'])

<div class="bg-white rounded-lg shadow-sm border border-gray-100 overflow-hidden hover:shadow-md transition-shadow duration-200">
    {{-- Banner --}}
    <div class="h-24 bg-gradient-to-r from-[var(--division-primary)] to-[var(--division-accent)] relative">
        @if($vendor->banner)
            <img src="{{ asset('storage/' . $vendor->banner) }}" alt="{{ $vendor->store_name }}" class="w-full h-full object-cover">
        @endif

        {{-- Verified Badge --}}
        @if($vendor->is_verified)
        <div class="absolute top-2 right-2 bg-white/90 backdrop-blur-sm rounded-full px-2 py-0.5 flex items-center gap-1">
            <svg class="w-3.5 h-3.5 text-blue-500" fill="currentColor" viewBox="0 0 20 20"><path fill-rule="evenodd" d="M6.267 3.455a3.066 3.066 0 001.745-.723 3.066 3.066 0 013.976 0 3.066 3.066 0 001.745.723 3.066 3.066 0 012.812 2.812c.051.643.304 1.254.723 1.745a3.066 3.066 0 010 3.976 3.066 3.066 0 00-.723 1.745 3.066 3.066 0 01-2.812 2.812 3.066 3.066 0 00-1.745.723 3.066 3.066 0 01-3.976 0 3.066 3.066 0 00-1.745-.723 3.066 3.066 0 01-2.812-2.812 3.066 3.066 0 00-.723-1.745 3.066 3.066 0 010-3.976 3.066 3.066 0 00.723-1.745 3.066 3.066 0 012.812-2.812zm7.44 5.252a1 1 0 00-1.414-1.414L9 10.586 7.707 9.293a1 1 0 00-1.414 1.414l2 2a1 1 0 001.414 0l4-4z" clip-rule="evenodd"/></svg>
            <span class="text-xs font-medium text-blue-700">Verified</span>
        </div>
        @endif
    </div>

    {{-- Logo --}}
    <div class="relative px-4 -mt-8">
        <div class="w-16 h-16 rounded-full border-4 border-white bg-gray-100 overflow-hidden shadow-sm">
            @if($vendor->logo)
                <img src="{{ asset('storage/' . $vendor->logo) }}" alt="{{ $vendor->store_name }}" class="w-full h-full object-cover">
            @else
                <div class="w-full h-full flex items-center justify-center bg-[var(--division-primary)] text-white text-xl font-bold">
                    {{ strtoupper(substr($vendor->store_name, 0, 1)) }}
                </div>
            @endif
        </div>
    </div>

    {{-- Info --}}
    <div class="p-4 pt-2">
        <h3>
            <a href="{{ route('vendors.show', $vendor->slug) }}" class="text-base font-semibold text-gray-800 hover:text-[var(--division-primary)] transition-colors">
                {{ $vendor->store_name }}
            </a>
        </h3>

        {{-- Location --}}
        @if($vendor->district || $vendor->division)
        <p class="text-xs text-gray-500 mt-1 flex items-center gap-1">
            <svg class="w-3.5 h-3.5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17.657 16.657L13.414 20.9a1.998 1.998 0 01-2.827 0l-4.244-4.243a8 8 0 1111.314 0z"/><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 11a3 3 0 11-6 0 3 3 0 016 0z"/></svg>
            {{ $vendor->district?->name ?? '' }}{{ $vendor->district && $vendor->division ? ', ' : '' }}{{ $vendor->division?->name ?? '' }}
        </p>
        @endif

        {{-- Description --}}
        @if($vendor->description)
        <p class="text-sm text-gray-600 mt-2 line-clamp-2">{{ $vendor->description }}</p>
        @endif

        {{-- Stats --}}
        <div class="mt-3 flex items-center justify-between text-xs text-gray-500">
            <div class="flex items-center gap-1">
                <svg class="w-4 h-4 text-yellow-400" fill="currentColor" viewBox="0 0 20 20"><path d="M9.049 2.927c.3-.921 1.603-.921 1.902 0l1.07 3.292a1 1 0 00.95.69h3.462c.969 0 1.371 1.24.588 1.81l-2.8 2.034a1 1 0 00-.364 1.118l1.07 3.292c.3.921-.755 1.688-1.54 1.118l-2.8-2.034a1 1 0 00-1.175 0l-2.8 2.034c-.784.57-1.838-.197-1.539-1.118l1.07-3.292a1 1 0 00-.364-1.118L2.98 8.72c-.783-.57-.38-1.81.588-1.81h3.461a1 1 0 00.951-.69l1.07-3.292z"/></svg>
                <span>{{ number_format($vendor->average_rating, 1) }}</span>
            </div>
            <span>{{ $vendor->products_count ?? 0 }} Products</span>
        </div>

        {{-- Visit Button --}}
        <a href="{{ route('vendors.show', $vendor->slug) }}" class="mt-3 block text-center bg-gray-100 hover:bg-[var(--division-primary)] hover:text-white text-gray-700 text-sm font-medium py-2 rounded-lg transition-all duration-200">
            Visit Store
        </a>
    </div>
</div>
