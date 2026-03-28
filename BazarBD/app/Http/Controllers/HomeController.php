<?php

namespace App\Http\Controllers;

use App\Models\Banner;
use App\Models\Category;
use App\Models\Division;
use App\Models\FlashSale;
use App\Models\Product;
use App\Models\Vendor;
use Illuminate\Http\Request;

class HomeController extends Controller
{
    public function index(Request $request)
    {
        $currentDivision = null;
        $divisionSlug = $request->cookie('selected_division');
        if ($divisionSlug) {
            $currentDivision = Division::where('slug', $divisionSlug)->where('is_active', true)->first();
        }

        $divisions = Division::where('is_active', true)->orderBy('name')->get();

        $banners = Banner::where('is_active', true)
            ->where(function ($q) {
                $q->whereNull('starts_at')->orWhere('starts_at', '<=', now());
            })
            ->where(function ($q) {
                $q->whereNull('ends_at')->orWhere('ends_at', '>=', now());
            })
            ->orderBy('sort_order')
            ->limit(5)
            ->get();

        $featuredProducts = Product::where('status', 'published')
            ->with(['vendor', 'category'])
            ->withCount('reviews')
            ->withAvg('reviews', 'rating')
            ->latest()
            ->limit(12)
            ->get();

        $newArrivals = Product::where('status', 'published')
            ->with(['vendor', 'category'])
            ->withCount('reviews')
            ->withAvg('reviews', 'rating')
            ->latest()
            ->limit(12)
            ->get();

        $flashSale = FlashSale::where('is_active', true)
            ->where('starts_at', '<=', now())
            ->where('ends_at', '>=', now())
            ->with(['product' => function ($q) {
                $q->with(['vendor', 'category'])->withCount('reviews')->withAvg('reviews', 'rating');
            }])
            ->limit(8)
            ->get();

        $topVendors = Vendor::where('status', 'active')
            ->with(['division', 'district'])
            ->withCount('products')
            ->latest()
            ->limit(8)
            ->get();

        $categories = Category::whereNull('parent_id')
            ->where('is_active', true)
            ->withCount('products')
            ->orderBy('sort_order')
            ->limit(12)
            ->get();

        return view('public.home', compact(
            'divisions',
            'currentDivision',
            'banners',
            'featuredProducts',
            'newArrivals',
            'flashSale',
            'topVendors',
            'categories'
        ));
    }
}
