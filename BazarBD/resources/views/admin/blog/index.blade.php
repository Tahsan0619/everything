@extends('layouts.admin')

@section('title', 'Blog Management – BazarBD Admin')

@section('content')
<div class="space-y-6">
    <div class="flex items-center justify-between">
        <h1 class="text-2xl font-bold text-gray-900">Blog Posts</h1>
        <a href="{{ route('admin.blog.create') }}" class="bg-indigo-600 text-white px-5 py-2.5 rounded-lg text-sm font-semibold hover:bg-indigo-700 transition">+ New Post</a>
    </div>

    @include('components.flash-message')

    <!-- Filter -->
    <div class="bg-white rounded-xl shadow-sm border p-4">
        <form method="GET" action="{{ route('admin.blog.index') }}" class="flex flex-wrap gap-3 items-end">
            <div>
                <label class="block text-xs text-gray-500 mb-1">Status</label>
                <select name="status" class="border rounded-lg px-3 py-2 text-sm">
                    <option value="">All</option>
                    <option value="published" {{ request('status') == 'published' ? 'selected' : '' }}>Published</option>
                    <option value="draft" {{ request('status') == 'draft' ? 'selected' : '' }}>Draft</option>
                </select>
            </div>
            <div>
                <label class="block text-xs text-gray-500 mb-1">Search</label>
                <input type="text" name="search" value="{{ request('search') }}" class="border rounded-lg px-3 py-2 text-sm" placeholder="Title or content...">
            </div>
            <button type="submit" class="bg-gray-800 text-white px-4 py-2 rounded-lg text-sm hover:bg-gray-900 transition">Filter</button>
            <a href="{{ route('admin.blog.index') }}" class="text-sm text-gray-500 hover:underline py-2">Clear</a>
        </form>
    </div>

    <!-- Posts Table -->
    <div class="bg-white rounded-xl shadow-sm border overflow-hidden">
        <div class="overflow-x-auto">
            <table class="w-full text-sm">
                <thead class="bg-gray-50 text-gray-500 text-xs uppercase">
                    <tr>
                        <th class="px-6 py-3 text-left">Post</th>
                        <th class="px-6 py-3 text-left">Category</th>
                        <th class="px-6 py-3 text-left">Author</th>
                        <th class="px-6 py-3 text-left">Status</th>
                        <th class="px-6 py-3 text-left">Views</th>
                        <th class="px-6 py-3 text-left">Published</th>
                        <th class="px-6 py-3 text-left">Actions</th>
                    </tr>
                </thead>
                <tbody class="divide-y">
                    @forelse($posts ?? [] as $post)
                    <tr class="hover:bg-gray-50">
                        <td class="px-6 py-4">
                            <div class="flex items-center gap-3">
                                @if($post->featured_image)
                                <img src="{{ asset('storage/' . $post->featured_image) }}" class="w-12 h-8 object-cover rounded">
                                @else
                                <div class="w-12 h-8 bg-gray-100 rounded flex items-center justify-center text-xs text-gray-400">No img</div>
                                @endif
                                <div>
                                    <div class="font-medium">{{ Str::limit($post->title, 50) }}</div>
                                    <div class="text-xs text-gray-400">{{ Str::limit(strip_tags($post->body), 60) }}</div>
                                </div>
                            </div>
                        </td>
                        <td class="px-6 py-4 text-xs">{{ $post->category ?? '-' }}</td>
                        <td class="px-6 py-4 text-xs">{{ $post->author->name ?? 'Admin' }}</td>
                        <td class="px-6 py-4">
                            @if($post->status === 'published')
                            <span class="px-2 py-0.5 rounded-full text-xs bg-green-100 text-green-700">Published</span>
                            @else
                            <span class="px-2 py-0.5 rounded-full text-xs bg-yellow-100 text-yellow-700">Draft</span>
                            @endif
                        </td>
                        <td class="px-6 py-4">{{ number_format($post->views_count ?? 0) }}</td>
                        <td class="px-6 py-4 text-xs text-gray-500">{{ $post->published_at ? \Carbon\Carbon::parse($post->published_at)->format('d M Y') : '-' }}</td>
                        <td class="px-6 py-4">
                            <div class="flex gap-2">
                                <a href="{{ route('admin.blog.edit', $post) }}" class="text-indigo-600 hover:underline text-xs">Edit</a>
                                <form method="POST" action="{{ route('admin.blog.destroy', $post) }}" onsubmit="return confirm('Delete this post?')">@csrf @method('DELETE')
                                    <button class="text-red-500 hover:underline text-xs">Delete</button>
                                </form>
                            </div>
                        </td>
                    </tr>
                    @empty
                    <tr><td colspan="7" class="px-6 py-12 text-center text-gray-400">No blog posts yet.</td></tr>
                    @endforelse
                </tbody>
            </table>
        </div>
        @if(isset($posts) && $posts->hasPages())
        <div class="px-6 py-4 border-t">{{ $posts->links() }}</div>
        @endif
    </div>

    <!-- Create/Edit Form (inline for create) -->
    @if(request()->routeIs('admin.blog.create') || request()->routeIs('admin.blog.edit'))
    <div class="bg-white rounded-xl shadow-sm border p-6">
        <h2 class="font-bold text-gray-800 mb-4">{{ isset($editPost) ? 'Edit Post' : 'New Post' }}</h2>
        <form method="POST" action="{{ isset($editPost) ? route('admin.blog.update', $editPost) : route('admin.blog.store') }}" enctype="multipart/form-data" class="space-y-4">
            @csrf
            @if(isset($editPost)) @method('PUT') @endif

            <div>
                <label class="block text-sm font-medium text-gray-700 mb-1">Title</label>
                <input type="text" name="title" value="{{ old('title', $editPost->title ?? '') }}" required class="w-full border rounded-lg px-4 py-2.5 @error('title') border-red-500 @enderror">
                @error('title') <p class="text-red-500 text-xs mt-1">{{ $message }}</p> @enderror
            </div>

            <div>
                <label class="block text-sm font-medium text-gray-700 mb-1">Slug</label>
                <input type="text" name="slug" value="{{ old('slug', $editPost->slug ?? '') }}" class="w-full border rounded-lg px-4 py-2.5" placeholder="Leave empty to auto-generate">
            </div>

            <div class="grid md:grid-cols-2 gap-4">
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Category</label>
                    <input type="text" name="category" value="{{ old('category', $editPost->category ?? '') }}" class="w-full border rounded-lg px-4 py-2.5" placeholder="e.g. Tips & Tricks, News">
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Status</label>
                    <select name="status" class="w-full border rounded-lg px-4 py-2.5">
                        <option value="draft" {{ old('status', $editPost->status ?? '') == 'draft' ? 'selected' : '' }}>Draft</option>
                        <option value="published" {{ old('status', $editPost->status ?? '') == 'published' ? 'selected' : '' }}>Published</option>
                    </select>
                </div>
            </div>

            <div>
                <label class="block text-sm font-medium text-gray-700 mb-1">Featured Image</label>
                <input type="file" name="featured_image" accept="image/*" class="w-full border rounded-lg px-4 py-2.5">
                @if(isset($editPost) && $editPost->featured_image)
                <p class="text-xs text-gray-400 mt-1">Current: {{ basename($editPost->featured_image) }}</p>
                @endif
            </div>

            <div>
                <label class="block text-sm font-medium text-gray-700 mb-1">Body</label>
                <textarea name="body" rows="12" required class="w-full border rounded-lg px-4 py-2.5 @error('body') border-red-500 @enderror" placeholder="Write your post content here... HTML is supported.">{{ old('body', $editPost->body ?? '') }}</textarea>
                @error('body') <p class="text-red-500 text-xs mt-1">{{ $message }}</p> @enderror
            </div>

            <div>
                <label class="block text-sm font-medium text-gray-700 mb-1">Meta Description (SEO)</label>
                <textarea name="meta_description" rows="2" maxlength="160" class="w-full border rounded-lg px-4 py-2.5">{{ old('meta_description', $editPost->meta_description ?? '') }}</textarea>
            </div>

            <div class="flex gap-3">
                <button type="submit" class="bg-indigo-600 text-white px-6 py-2.5 rounded-lg text-sm font-semibold hover:bg-indigo-700 transition">{{ isset($editPost) ? 'Update Post' : 'Create Post' }}</button>
                <a href="{{ route('admin.blog.index') }}" class="px-6 py-2.5 rounded-lg text-sm border hover:bg-gray-50 transition">Cancel</a>
            </div>
        </form>
    </div>
    @endif
</div>
@endsection
