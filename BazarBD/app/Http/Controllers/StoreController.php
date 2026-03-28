<?php

namespace App\Http\Controllers;

use App\Models\Product;
use App\Models\Review;
use App\Models\Vendor;
use Illuminate\Http\Request;

class StoreController extends Controller
{
    public function show(string $slug, Request $request)
    {
        $vendor = Vendor::where('slug', $slug)
            ->where('status', 'active')
            ->with(['division', 'district', 'user'])
            ->withCount('products')
            ->firstOrFail();

        $query = Product::where('vendor_id', $vendor->id)
            ->where('status', 'published')
            ->with(['category'])
            ->withCount('reviews')
            ->withAvg('reviews', 'rating');

        $sortBy = $request->get('sort', 'latest');
        $query = match ($sortBy) {
            'price_low' => $query->orderByRaw('COALESCE(sale_price, price) ASC'),
            'price_high' => $query->orderByRaw('COALESCE(sale_price, price) DESC'),
            'popular' => $query->orderByDesc('views'),
            default => $query->latest(),
        };

        $products = $query->paginate(20)->withQueryString();

        $reviews = Review::whereHas('product', fn($q) => $q->where('vendor_id', $vendor->id))
            ->where('is_approved', true)
            ->with(['user', 'product'])
            ->latest()
            ->limit(10)
            ->get();

        return view('public.store.show', compact('vendor', 'products', 'reviews'));
    }
}
