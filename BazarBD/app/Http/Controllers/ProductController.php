<?php

namespace App\Http\Controllers;

use App\Models\Category;
use App\Models\Product;
use App\Models\Review;
use App\Models\Vendor;
use Illuminate\Http\Request;

class ProductController extends Controller
{
    public function index(Request $request)
    {
        $query = Product::where('status', 'published')
            ->with(['vendor', 'category'])
            ->withCount('reviews')
            ->withAvg('reviews', 'rating');

        if ($request->filled('category')) {
            $query->whereHas('category', fn($q) => $q->where('slug', $request->category));
        }

        if ($request->filled('division')) {
            $query->whereHas('vendor', fn($q) => $q->whereHas('division', fn($d) => $d->where('slug', $request->division)));
        }

        if ($request->filled('min_price')) {
            $query->where(function ($q) use ($request) {
                $q->where('sale_price', '>=', $request->min_price)
                  ->orWhere(fn($q2) => $q2->whereNull('sale_price')->where('price', '>=', $request->min_price));
            });
        }

        if ($request->filled('max_price')) {
            $query->where(function ($q) use ($request) {
                $q->where('sale_price', '<=', $request->max_price)
                  ->orWhere(fn($q2) => $q2->whereNull('sale_price')->where('price', '<=', $request->max_price));
            });
        }

        if ($request->filled('rating')) {
            $query->having('reviews_avg_rating', '>=', $request->rating);
        }

        $sortBy = $request->get('sort', 'latest');
        $query = match ($sortBy) {
            'price_low' => $query->orderByRaw('COALESCE(sale_price, price) ASC'),
            'price_high' => $query->orderByRaw('COALESCE(sale_price, price) DESC'),
            'popular' => $query->orderByDesc('views'),
            'rating' => $query->orderByDesc('reviews_avg_rating'),
            default => $query->latest(),
        };

        $products = $query->paginate(24)->withQueryString();

        $categories = Category::whereNull('parent_id')
            ->where('is_active', true)
            ->withCount('products')
            ->orderBy('sort_order')
            ->get();

        return view('public.products.index', compact('products', 'categories'));
    }

    public function show(string $slug)
    {
        $product = Product::where('slug', $slug)
            ->where('status', 'published')
            ->with(['vendor.division', 'vendor.district', 'category', 'images', 'variants'])
            ->withCount('reviews')
            ->withAvg('reviews', 'rating')
            ->firstOrFail();

        $reviews = Review::where('product_id', $product->id)
            ->where('is_approved', true)
            ->with('user')
            ->latest()
            ->paginate(10);

        $relatedProducts = Product::where('category_id', $product->category_id)
            ->where('id', '!=', $product->id)
            ->where('status', 'published')
            ->with(['vendor', 'category'])
            ->withCount('reviews')
            ->withAvg('reviews', 'rating')
            ->inRandomOrder()
            ->limit(8)
            ->get();

        $vendorProducts = Product::where('vendor_id', $product->vendor_id)
            ->where('id', '!=', $product->id)
            ->where('status', 'published')
            ->with(['category'])
            ->withCount('reviews')
            ->withAvg('reviews', 'rating')
            ->latest()
            ->limit(4)
            ->get();

        return view('public.products.show', compact('product', 'reviews', 'relatedProducts', 'vendorProducts'));
    }
}
