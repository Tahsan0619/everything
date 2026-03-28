@extends('layouts.app')

@section('title', 'Blog – BazarBD')

@section('content')
<div class="max-w-7xl mx-auto px-4 py-8">
    @include('components.breadcrumb', ['items' => [['label' => 'Home', 'url' => '/'], ['label' => 'Blog']]])

    <h1 class="text-3xl font-bold text-gray-900 mb-8">Blog</h1>

    <!-- Featured Post -->
    @if(isset($featuredPost) && $featuredPost)
    <div class="bg-white rounded-xl shadow-sm border overflow-hidden mb-10 grid md:grid-cols-2">
        <div class="h-64 md:h-auto">
            @if($featuredPost->featured_image)
                <img src="{{ asset('storage/' . $featuredPost->featured_image) }}" alt="{{ $featuredPost->title }}" class="w-full h-full object-cover">
            @else
                <div class="w-full h-full bg-gradient-to-br from-[var(--division-primary)] to-[var(--division-accent)] flex items-center justify-center"><span class="text-6xl">📝</span></div>
            @endif
        </div>
        <div class="p-6 flex flex-col justify-center">
            @include('components.badge', ['text' => 'Featured', 'color' => 'yellow'])
            <h2 class="text-2xl font-bold text-gray-900 mt-3 mb-2">{{ $featuredPost->title }}</h2>
            <p class="text-gray-600 mb-4">{{ Str::limit($featuredPost->excerpt ?? strip_tags($featuredPost->content), 200) }}</p>
            <div class="flex items-center gap-3 text-sm text-gray-500 mb-4">
                <span>{{ $featuredPost->author->name ?? 'BazarBD' }}</span>
                <span>•</span>
                <span>{{ $featuredPost->created_at->format('M d, Y') }}</span>
            </div>
            <a href="{{ route('blog.show', $featuredPost->slug) }}" class="text-[var(--division-primary)] font-semibold hover:underline">Read More →</a>
        </div>
    </div>
    @endif

    <!-- Blog Grid -->
    @if(isset($posts) && $posts->count())
    <div class="grid md:grid-cols-2 lg:grid-cols-3 gap-8">
        @foreach($posts as $post)
        <article class="bg-white rounded-xl shadow-sm border overflow-hidden group">
            <div class="h-48 overflow-hidden">
                @if($post->featured_image)
                    <img src="{{ asset('storage/' . $post->featured_image) }}" alt="{{ $post->title }}" class="w-full h-full object-cover group-hover:scale-105 transition-transform duration-300">
                @else
                    <div class="w-full h-full bg-gray-100 flex items-center justify-center"><span class="text-4xl">📝</span></div>
                @endif
            </div>
            <div class="p-5">
                <div class="flex items-center gap-2 text-xs text-gray-500 mb-2">
                    <span>{{ $post->author->name ?? 'BazarBD' }}</span>
                    <span>•</span>
                    <span>{{ $post->created_at->format('M d, Y') }}</span>
                </div>
                <h3 class="font-bold text-gray-800 text-lg mb-2 group-hover:text-[var(--division-primary)] transition">
                    <a href="{{ route('blog.show', $post->slug) }}">{{ $post->title }}</a>
                </h3>
                <p class="text-gray-600 text-sm line-clamp-3">{{ Str::limit($post->excerpt ?? strip_tags($post->content), 150) }}</p>
            </div>
        </article>
        @endforeach
    </div>
    <div class="mt-8">{{ $posts->links() }}</div>
    @else
        @include('components.empty-state', ['message' => 'No blog posts yet. Check back soon!', 'icon' => '📝'])
    @endif
</div>
@endsection
