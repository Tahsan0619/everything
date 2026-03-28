<?php

namespace App\Http\Controllers\Admin;

use App\Http\Controllers\Controller;
use App\Models\Product;
use Illuminate\Http\Request;

class ProductController extends Controller
{
    public function index(Request $request)
    {
        $query = Product::with(['vendor', 'category']);

        if ($request->filled('status')) {
            match ($request->status) {
                'pending' => $query->where('status', 'pending'),
                'approved' => $query->where('status', 'published'),
                'inactive' => $query->where('status', 'inactive'),
                default => null,
            };
        }

        if ($request->filled('search')) {
            $query->where('name', 'like', "%{$request->search}%");
        }

        $products = $query->latest()->paginate(20)->withQueryString();

        return view('admin.products.index', compact('products'));
    }

    public function review(Product $product)
    {
        $product->load(['vendor.user', 'category', 'images', 'variants']);

        return view('admin.products.review', compact('product'));
    }

    public function approve(Product $product)
    {
        $product->update(['status' => 'published']);

        return back()->with('success', 'Product approved.');
    }

    public function reject(Request $request, Product $product)
    {
        $request->validate(['reason' => ['nullable', 'string', 'max:500']]);

        $product->update([
            'status' => 'inactive',
        ]);

        return back()->with('success', 'Product rejected.');
    }
}
