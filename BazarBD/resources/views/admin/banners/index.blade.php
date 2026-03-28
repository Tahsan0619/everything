@extends('layouts.admin')

@section('title', 'Banners – BazarBD Admin')

@section('content')
<div class="space-y-6">
    <h1 class="text-2xl font-bold text-gray-900">Banner Management</h1>

    @include('components.flash-message')

    <!-- Add Banner -->
    <div class="bg-white rounded-xl shadow-sm border p-6" x-data="{ open: false }">
        <div class="flex items-center justify-between mb-4">
            <h2 class="font-bold text-gray-800">Add Banner</h2>
            <button @click="open = !open" class="text-sm text-indigo-600 hover:underline" x-text="open ? 'Close' : '+ New Banner'"></button>
        </div>
        <form method="POST" action="{{ route('admin.banners.store') }}" enctype="multipart/form-data" x-show="open" x-cloak class="space-y-4">
            @csrf
            <div class="grid md:grid-cols-2 gap-4">
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Title</label>
                    <input type="text" name="title" value="{{ old('title') }}" required class="w-full border rounded-lg px-4 py-2.5 @error('title') border-red-500 @enderror">
                    @error('title') <p class="text-red-500 text-xs mt-1">{{ $message }}</p> @enderror
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Link URL</label>
                    <input type="url" name="url" value="{{ old('url') }}" class="w-full border rounded-lg px-4 py-2.5" placeholder="https://...">
                </div>
            </div>
            <div class="grid md:grid-cols-2 gap-4">
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Position</label>
                    <select name="position" class="w-full border rounded-lg px-4 py-2.5">
                        <option value="hero" {{ old('position') == 'hero' ? 'selected' : '' }}>Hero (Homepage)</option>
                        <option value="sidebar" {{ old('position') == 'sidebar' ? 'selected' : '' }}>Sidebar</option>
                        <option value="category" {{ old('position') == 'category' ? 'selected' : '' }}>Category Page</option>
                        <option value="popup" {{ old('position') == 'popup' ? 'selected' : '' }}>Popup</option>
                    </select>
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Sort Order</label>
                    <input type="number" name="sort_order" value="{{ old('sort_order', 0) }}" min="0" class="w-full border rounded-lg px-4 py-2.5">
                </div>
            </div>
            <div>
                <label class="block text-sm font-medium text-gray-700 mb-1">Banner Image</label>
                <input type="file" name="image" required accept="image/*" class="w-full border rounded-lg px-4 py-2.5">
                <p class="text-xs text-gray-400 mt-1">Hero: 1200x400px, Sidebar: 300x600px. Max 5MB.</p>
            </div>
            <div class="grid md:grid-cols-2 gap-4">
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Start Date</label>
                    <input type="datetime-local" name="starts_at" value="{{ old('starts_at') }}" class="w-full border rounded-lg px-4 py-2.5">
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">End Date</label>
                    <input type="datetime-local" name="ends_at" value="{{ old('ends_at') }}" class="w-full border rounded-lg px-4 py-2.5">
                </div>
            </div>
            <button type="submit" class="bg-indigo-600 text-white px-6 py-2.5 rounded-lg text-sm font-semibold hover:bg-indigo-700 transition">Create Banner</button>
        </form>
    </div>

    <!-- Banners List -->
    <div class="grid md:grid-cols-2 gap-4">
        @forelse($banners ?? [] as $banner)
        <div class="bg-white rounded-xl shadow-sm border overflow-hidden">
            <img src="{{ asset('storage/' . $banner->image) }}" class="w-full h-40 object-cover">
            <div class="p-4">
                <div class="flex items-center justify-between mb-2">
                    <h3 class="font-bold text-sm">{{ $banner->title }}</h3>
                    <span class="px-2 py-0.5 rounded-full text-xs font-semibold {{ $banner->is_active ? 'bg-green-100 text-green-700' : 'bg-gray-100 text-gray-600' }}">{{ $banner->is_active ? 'Active' : 'Inactive' }}</span>
                </div>
                <p class="text-xs text-gray-400 mb-3">{{ ucfirst($banner->position) }} • Sort: {{ $banner->sort_order }}</p>
                <div class="flex gap-2">
                    <form method="POST" action="{{ route('admin.banners.toggle', $banner) }}">@csrf @method('PATCH')
                        <button class="text-sm {{ $banner->is_active ? 'text-yellow-600' : 'text-green-600' }} hover:underline">{{ $banner->is_active ? 'Deactivate' : 'Activate' }}</button>
                    </form>
                    <form method="POST" action="{{ route('admin.banners.destroy', $banner) }}" onsubmit="return confirm('Delete?')">@csrf @method('DELETE')
                        <button class="text-sm text-red-500 hover:underline">Delete</button>
                    </form>
                </div>
            </div>
        </div>
        @empty
        <div class="md:col-span-2 bg-white rounded-xl shadow-sm border p-12 text-center text-gray-400">No banners.</div>
        @endforelse
    </div>
</div>
@endsection
