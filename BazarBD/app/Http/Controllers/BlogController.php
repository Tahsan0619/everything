<?php

namespace App\Http\Controllers;

use App\Models\Blog;
use Illuminate\Http\Request;

class BlogController extends Controller
{
    public function index()
    {
        $posts = Blog::where('status', 'published')
            ->with('author')
            ->latest('published_at')
            ->paginate(12);

        return view('public.blog.index', compact('posts'));
    }

    public function show(string $slug)
    {
        $post = Blog::where('slug', $slug)
            ->where('status', 'published')
            ->with('author')
            ->firstOrFail();

        $relatedPosts = Blog::where('status', 'published')
            ->where('id', '!=', $post->id)
            ->latest('published_at')
            ->limit(4)
            ->get();

        return view('public.blog.show', compact('post', 'relatedPosts'));
    }
}
