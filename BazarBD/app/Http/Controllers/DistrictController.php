<?php

namespace App\Http\Controllers;

use App\Models\District;
use App\Models\Product;
use App\Models\Vendor;
use Illuminate\Http\Request;

class DistrictController extends Controller
{
    public function show(string $slug)
    {
        $district = District::where('slug', $slug)
            ->with(['division'])
            ->firstOrFail();

        $vendors = Vendor::where('district_id', $district->id)
            ->where('status', 'active')
            ->with(['division'])
            ->withCount('products')
            ->latest()
            ->paginate(12);

        $products = Product::whereHas('vendor', fn($q) => $q->where('district_id', $district->id))
            ->where('status', 'published')
            ->with(['vendor', 'category'])
            ->withCount('reviews')
            ->withAvg('reviews', 'rating')
            ->latest()
            ->limit(16)
            ->get();

        return view('public.district.show', compact('district', 'vendors', 'products'));
    }
}
