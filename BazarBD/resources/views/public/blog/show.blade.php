@extends('layouts.app')

@section('title', ($post->title ?? 'Blog Post') . ' – BazarBD')

@section('content')
<div class="max-w-7xl mx-auto px-4 py-8">
    @include('components.breadcrumb', ['items' => [['label' => 'Home', 'url' => '/'], ['label' => 'Blog', 'url' => route('blog.index')], ['label' => $post->title]]])

    <div class="grid lg:grid-cols-3 gap-10">
        <!-- Main Content -->
        <article class="lg:col-span-2">
            <!-- Hero Image -->
            @if($post->featured_image)
            <div class="rounded-xl overflow-hidden mb-6 h-72 md:h-96">
                <img src="{{ asset('storage/' . $post->featured_image) }}" alt="{{ $post->title }}" class="w-full h-full object-cover">
            </div>
            @endif

            <!-- Meta -->
            <div class="flex items-center gap-4 text-sm text-gray-500 mb-4">
                <div class="flex items-center gap-2">
                    <div class="w-8 h-8 rounded-full bg-[var(--division-primary)] text-white flex items-center justify-center text-xs font-bold">
                        {{ strtoupper(substr($post->author->name ?? 'B', 0, 1)) }}
                    </div>
                    <span>{{ $post->author->name ?? 'BazarBD' }}</span>
                </div>
                <span>{{ $post->created_at->format('M d, Y') }}</span>
                <span>{{ ceil(str_word_count(strip_tags($post->content)) / 200) }} min read</span>
            </div>

            <h1 class="text-3xl md:text-4xl font-bold text-gray-900 mb-6">{{ $post->title }}</h1>

            <!-- Content -->
            <div class="prose prose-lg max-w-none mb-8">
                {!! $post->content !!}
            </div>

            <!-- Share Buttons -->
            <div class="border-t border-b py-4 mb-8">
                <p class="text-sm text-gray-500 mb-3">Share this article</p>
                <div class="flex gap-3">
                    <a href="https://www.facebook.com/sharer/sharer.php?u={{ urlencode(request()->url()) }}" target="_blank" rel="noopener noreferrer" class="bg-blue-600 text-white px-4 py-2 rounded-lg text-sm hover:bg-blue-700 transition">Facebook</a>
                    <a href="https://twitter.com/intent/tweet?url={{ urlencode(request()->url()) }}&text={{ urlencode($post->title) }}" target="_blank" rel="noopener noreferrer" class="bg-sky-500 text-white px-4 py-2 rounded-lg text-sm hover:bg-sky-600 transition">Twitter</a>
                    <button onclick="navigator.clipboard.writeText(window.location.href); alert('Link copied!')" class="bg-gray-200 text-gray-700 px-4 py-2 rounded-lg text-sm hover:bg-gray-300 transition">Copy Link</button>
                </div>
            </div>

            <!-- Prev/Next Navigation -->
            <div class="flex justify-between gap-4">
                @if(isset($previousPost) && $previousPost)
                <a href="{{ route('blog.show', $previousPost->slug) }}" class="flex-1 bg-white border rounded-lg p-4 hover:shadow-md transition group">
                    <span class="text-sm text-gray-500">← Previous</span>
                    <p class="font-semibold text-gray-800 group-hover:text-[var(--division-primary)] transition line-clamp-1">{{ $previousPost->title }}</p>
                </a>
                @else <div class="flex-1"></div> @endif

                @if(isset($nextPost) && $nextPost)
                <a href="{{ route('blog.show', $nextPost->slug) }}" class="flex-1 bg-white border rounded-lg p-4 hover:shadow-md transition group text-right">
                    <span class="text-sm text-gray-500">Next →</span>
                    <p class="font-semibold text-gray-800 group-hover:text-[var(--division-primary)] transition line-clamp-1">{{ $nextPost->title }}</p>
                </a>
                @else <div class="flex-1"></div> @endif
            </div>
        </article>

        <!-- Sidebar -->
        <aside class="space-y-8">
            <!-- Author Bio -->
            <div class="bg-white rounded-xl shadow-sm border p-6">
                <h3 class="font-bold text-gray-800 mb-3">About the Author</h3>
                <div class="flex items-center gap-3 mb-3">
                    <div class="w-12 h-12 rounded-full bg-[var(--division-primary)] text-white flex items-center justify-center text-lg font-bold">
                        {{ strtoupper(substr($post->author->name ?? 'B', 0, 1)) }}
                    </div>
                    <div>
                        <p class="font-semibold text-gray-800">{{ $post->author->name ?? 'BazarBD' }}</p>
                        <p class="text-sm text-gray-500">Content Writer</p>
                    </div>
                </div>
                <p class="text-sm text-gray-600">Sharing insights about eCommerce trends, local businesses, and shopping tips for Bangladesh.</p>
            </div>

            <!-- Related Posts -->
            @if(isset($relatedPosts) && $relatedPosts->count())
            <div class="bg-white rounded-xl shadow-sm border p-6">
                <h3 class="font-bold text-gray-800 mb-4">Related Posts</h3>
                <div class="space-y-4">
                    @foreach($relatedPosts as $related)
                    <a href="{{ route('blog.show', $related->slug) }}" class="flex gap-3 group">
                        <div class="w-16 h-16 flex-shrink-0 rounded-lg overflow-hidden bg-gray-100">
                            @if($related->featured_image)
                                <img src="{{ asset('storage/' . $related->featured_image) }}" alt="{{ $related->title }}" class="w-full h-full object-cover">
                            @else
                                <div class="w-full h-full flex items-center justify-center text-xl">📝</div>
                            @endif
                        </div>
                        <div class="min-w-0">
                            <p class="font-semibold text-sm text-gray-800 group-hover:text-[var(--division-primary)] transition line-clamp-2">{{ $related->title }}</p>
                            <p class="text-xs text-gray-500 mt-1">{{ $related->created_at->format('M d, Y') }}</p>
                        </div>
                    </a>
                    @endforeach
                </div>
            </div>
            @endif

            <!-- Tags -->
            @if(isset($tags) && count($tags))
            <div class="bg-white rounded-xl shadow-sm border p-6">
                <h3 class="font-bold text-gray-800 mb-3">Tags</h3>
                <div class="flex flex-wrap gap-2">
                    @foreach($tags as $tag)
                    <span class="bg-gray-100 text-gray-600 text-xs px-3 py-1 rounded-full">{{ $tag }}</span>
                    @endforeach
                </div>
            </div>
            @endif
        </aside>
    </div>
</div>
@endsection
