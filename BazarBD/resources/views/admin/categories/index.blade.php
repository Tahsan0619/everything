@extends('layouts.admin')

@section('title', 'Categories – BazarBD Admin')

@section('content')
<div class="space-y-6">
    <h1 class="text-2xl font-bold text-gray-900">Categories</h1>

    @include('components.flash-message')

    <!-- Create Category -->
    <div class="bg-white rounded-xl shadow-sm border p-6" x-data="{ open: false }">
        <div class="flex items-center justify-between mb-4">
            <h2 class="font-bold text-gray-800">Add Category</h2>
            <button @click="open = !open" class="text-sm text-indigo-600 hover:underline" x-text="open ? 'Close' : '+ New Category'"></button>
        </div>
        <form method="POST" action="{{ route('admin.categories.store') }}" enctype="multipart/form-data" x-show="open" x-cloak class="space-y-4">
            @csrf
            <div class="grid md:grid-cols-3 gap-4">
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Name</label>
                    <input type="text" name="name" value="{{ old('name') }}" required class="w-full border rounded-lg px-4 py-2.5 @error('name') border-red-500 @enderror">
                    @error('name') <p class="text-red-500 text-xs mt-1">{{ $message }}</p> @enderror
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Parent Category</label>
                    <select name="parent_id" class="w-full border rounded-lg px-4 py-2.5">
                        <option value="">None (Top Level)</option>
                        @foreach($categories ?? [] as $cat)
                        <option value="{{ $cat->id }}" {{ old('parent_id') == $cat->id ? 'selected' : '' }}>{{ $cat->name }}</option>
                        @endforeach
                    </select>
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Icon/Image</label>
                    <input type="file" name="image" accept="image/*" class="w-full border rounded-lg px-4 py-2.5">
                </div>
            </div>
            <div>
                <label class="block text-sm font-medium text-gray-700 mb-1">Description</label>
                <textarea name="description" rows="2" class="w-full border rounded-lg px-4 py-2.5">{{ old('description') }}</textarea>
            </div>
            <button type="submit" class="bg-indigo-600 text-white px-6 py-2.5 rounded-lg text-sm font-semibold hover:bg-indigo-700 transition">Create Category</button>
        </form>
    </div>

    <!-- Categories List -->
    <div class="bg-white rounded-xl shadow-sm border overflow-hidden">
        <div class="overflow-x-auto">
            <table class="min-w-full">
                <thead class="bg-gray-50 border-b">
                    <tr>
                        <th class="px-4 py-3 text-left text-xs font-semibold text-gray-600">Category</th>
                        <th class="px-4 py-3 text-left text-xs font-semibold text-gray-600">Parent</th>
                        <th class="px-4 py-3 text-center text-xs font-semibold text-gray-600">Products</th>
                        <th class="px-4 py-3 text-center text-xs font-semibold text-gray-600">Status</th>
                        <th class="px-4 py-3 text-center text-xs font-semibold text-gray-600">Actions</th>
                    </tr>
                </thead>
                <tbody class="divide-y">
                    @forelse($categories ?? [] as $category)
                    <tr class="hover:bg-gray-50">
                        <td class="px-4 py-3">
                            <div class="flex items-center gap-3">
                                @if($category->image)
                                <img src="{{ asset('storage/' . $category->image) }}" class="w-8 h-8 rounded-lg object-cover">
                                @else
                                <div class="w-8 h-8 bg-gray-100 rounded-lg flex items-center justify-center text-xs">📁</div>
                                @endif
                                <span class="font-semibold text-sm">{{ $category->name }}</span>
                            </div>
                        </td>
                        <td class="px-4 py-3 text-sm text-gray-500">{{ $category->parent->name ?? '–' }}</td>
                        <td class="px-4 py-3 text-center text-sm">{{ $category->products_count ?? 0 }}</td>
                        <td class="px-4 py-3 text-center">
                            <span class="px-2 py-0.5 rounded-full text-xs font-semibold {{ $category->is_active ? 'bg-green-100 text-green-700' : 'bg-gray-100 text-gray-600' }}">{{ $category->is_active ? 'Active' : 'Inactive' }}</span>
                        </td>
                        <td class="px-4 py-3 text-center">
                            <div class="flex items-center justify-center gap-2">
                                <form method="POST" action="{{ route('admin.categories.toggle', $category) }}">
                                    @csrf @method('PATCH')
                                    <button class="text-sm {{ $category->is_active ? 'text-yellow-600' : 'text-green-600' }} hover:underline">{{ $category->is_active ? 'Deactivate' : 'Activate' }}</button>
                                </form>
                                <form method="POST" action="{{ route('admin.categories.destroy', $category) }}" onsubmit="return confirm('Delete this category?')">
                                    @csrf @method('DELETE')
                                    <button class="text-red-500 text-sm hover:underline">Delete</button>
                                </form>
                            </div>
                        </td>
                    </tr>
                    @empty
                    <tr><td colspan="5" class="px-4 py-12 text-center text-gray-400">No categories.</td></tr>
                    @endforelse
                </tbody>
            </table>
        </div>
    </div>
</div>
@endsection
