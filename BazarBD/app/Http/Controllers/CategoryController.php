<?php

namespace App\Http\Controllers;

use App\Models\Category;
use App\Models\Product;
use Illuminate\Http\Request;

class CategoryController extends Controller
{
    public function index()
    {
        $categories = Category::whereNull('parent_id')
            ->where('is_active', true)
            ->with(['children' => fn($q) => $q->where('is_active', true)->withCount('products')])
            ->withCount('products')
            ->orderBy('sort_order')
            ->get();

        return view('public.category.index', compact('categories'));
    }

    public function show(string $slug, Request $request)
    {
        $category = Category::where('slug', $slug)
            ->where('is_active', true)
            ->with(['parent', 'children' => fn($q) => $q->where('is_active', true)->withCount('products')])
            ->firstOrFail();

        $query = Product::where('status', 'published')
            ->with(['vendor', 'category'])
            ->withCount('reviews')
            ->withAvg('reviews', 'rating');

        $categoryIds = collect([$category->id]);
        if ($category->children->count() > 0) {
            $categoryIds = $categoryIds->merge($category->children->pluck('id'));
        }
        $query->whereIn('category_id', $categoryIds);

        $sortBy = $request->get('sort', 'latest');
        $query = match ($sortBy) {
            'price_low' => $query->orderByRaw('COALESCE(sale_price, price) ASC'),
            'price_high' => $query->orderByRaw('COALESCE(sale_price, price) DESC'),
            'popular' => $query->orderByDesc('views'),
            'rating' => $query->orderByDesc('reviews_avg_rating'),
            default => $query->latest(),
        };

        $products = $query->paginate(24)->withQueryString();

        return view('public.category.show', compact('category', 'products'));
    }
}
