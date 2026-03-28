@extends('layouts.app')

@section('title', 'All Categories – BazarBD')

@section('content')
<div class="max-w-7xl mx-auto px-4 py-8">
    @include('components.breadcrumb', ['items' => [
        ['label' => 'Home', 'url' => '/'],
        ['label' => 'Categories']
    ]])

    <h1 class="text-3xl font-bold text-gray-900 mb-8">All Categories</h1>

    <div class="grid grid-cols-2 sm:grid-cols-3 md:grid-cols-4 lg:grid-cols-5 gap-6">
        @forelse($categories as $category)
        <a href="{{ route('categories.show', $category->slug) }}" class="group bg-white rounded-xl shadow-sm border hover:shadow-md transition p-4 text-center">
            @if($category->image)
            <div class="w-16 h-16 mx-auto mb-3 rounded-full overflow-hidden bg-gray-100">
                <img src="{{ asset('storage/' . $category->image) }}" alt="{{ $category->name }}" class="w-full h-full object-cover">
            </div>
            @else
            <div class="w-16 h-16 mx-auto mb-3 rounded-full bg-gradient-to-br from-orange-100 to-orange-200 flex items-center justify-center">
                <svg class="w-8 h-8 text-orange-500" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 11H5m14 0a2 2 0 012 2v6a2 2 0 01-2 2H5a2 2 0 01-2-2v-6a2 2 0 012-2m14 0V9a2 2 0 00-2-2M5 11V9a2 2 0 012-2m0 0V5a2 2 0 012-2h6a2 2 0 012 2v2M7 7h10"/></svg>
            </div>
            @endif

            <h3 class="font-semibold text-gray-800 group-hover:text-[var(--division-primary)] transition text-sm">{{ $category->name }}</h3>
            <p class="text-xs text-gray-500 mt-1">{{ $category->products_count }} {{ Str::plural('product', $category->products_count) }}</p>

            @if($category->children->count())
            <div class="mt-2 space-y-0.5">
                @foreach($category->children->take(3) as $child)
                <p class="text-xs text-gray-400 truncate">{{ $child->name }}</p>
                @endforeach
                @if($category->children->count() > 3)
                <p class="text-xs text-orange-500">+{{ $category->children->count() - 3 }} more</p>
                @endif
            </div>
            @endif
        </a>
        @empty
        <div class="col-span-full text-center py-12 text-gray-500">
            <p class="text-lg">No categories available yet.</p>
        </div>
        @endforelse
    </div>
</div>
@endsection
