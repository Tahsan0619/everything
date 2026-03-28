<?php

namespace App\Http\Controllers;

use App\Models\District;
use App\Models\Division;
use App\Models\Product;
use App\Models\Vendor;
use Illuminate\Http\Request;

class DivisionController extends Controller
{
    public function show(string $slug)
    {
        $division = Division::where('slug', $slug)
            ->where('is_active', true)
            ->with(['districts' => fn($q) => $q->withCount('vendors')])
            ->firstOrFail();

        $vendors = Vendor::where('division_id', $division->id)
            ->where('status', 'active')
            ->with(['district'])
            ->withCount('products')
            ->latest()
            ->paginate(12);

        $products = Product::whereHas('vendor', fn($q) => $q->where('division_id', $division->id))
            ->where('status', 'published')
            ->with(['vendor', 'category'])
            ->withCount('reviews')
            ->withAvg('reviews', 'rating')
            ->latest()
            ->limit(16)
            ->get();

        return view('public.division.show', compact('division', 'vendors', 'products'));
    }
}
