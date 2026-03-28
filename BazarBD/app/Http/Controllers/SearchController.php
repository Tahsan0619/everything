<?php

namespace App\Http\Controllers;

use App\Models\Product;
use App\Models\Category;
use Illuminate\Http\Request;
use Illuminate\Pagination\LengthAwarePaginator;

class SearchController extends Controller
{
    public function index(Request $request)
    {
        $query = $request->get('q', '');
        $products = new LengthAwarePaginator([], 0, 24);

        if (strlen($query) >= 2) {
            $productQuery = Product::where('status', 'published')
                ->where(function ($q) use ($query) {
                    $q->where('name', 'like', "%{$query}%")
                      ->orWhere('description', 'like', "%{$query}%")
                      ->orWhere('sku', 'like', "%{$query}%");
                })
                ->with(['vendor', 'category'])
                ->withCount('reviews')
                ->withAvg('reviews', 'rating');

            if ($request->filled('category')) {
                $productQuery->whereHas('category', fn($q) => $q->where('slug', $request->category));
            }

            if ($request->filled('min_price')) {
                $productQuery->where(function ($q) use ($request) {
                    $q->where('sale_price', '>=', $request->min_price)
                      ->orWhere(fn($q2) => $q2->whereNull('sale_price')->where('price', '>=', $request->min_price));
                });
            }

            if ($request->filled('max_price')) {
                $productQuery->where(function ($q) use ($request) {
                    $q->where('sale_price', '<=', $request->max_price)
                      ->orWhere(fn($q2) => $q2->whereNull('sale_price')->where('price', '<=', $request->max_price));
                });
            }

            $sortBy = $request->get('sort', 'relevance');
            $productQuery = match ($sortBy) {
                'price_low' => $productQuery->orderByRaw('COALESCE(sale_price, price) ASC'),
                'price_high' => $productQuery->orderByRaw('COALESCE(sale_price, price) DESC'),
                'latest' => $productQuery->latest(),
                'popular' => $productQuery->orderByDesc('views'),
                default => $productQuery->latest(),
            };

            $products = $productQuery->paginate(24)->withQueryString();
        }

        $categories = Category::whereNull('parent_id')
            ->where('is_active', true)
            ->withCount('products')
            ->orderBy('sort_order')
            ->get();

        return view('public.search', compact('products', 'query', 'categories'));
    }

    public function autocomplete(Request $request)
    {
        $query = $request->get('q', '');

        if (strlen($query) < 2) {
            return response()->json([]);
        }

        $products = Product::where('status', 'published')
            ->where('name', 'like', "%{$query}%")
            ->select('id', 'name', 'slug', 'thumbnail', 'price', 'sale_price')
            ->limit(8)
            ->get();

        return response()->json($products);
    }
}
