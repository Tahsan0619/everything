<?php

namespace App\Http\Controllers;

use App\Models\FlashSale;
use Illuminate\Http\Request;

class FlashDealController extends Controller
{
    public function index()
    {
        $activeDeals = FlashSale::where('is_active', true)
            ->where('starts_at', '<=', now())
            ->where('ends_at', '>=', now())
            ->with(['product' => function ($q) {
                $q->where('status', 'published')
                    ->with(['vendor', 'category'])
                    ->withCount('reviews')
                    ->withAvg('reviews', 'rating');
            }])
            ->orderBy('ends_at')
            ->paginate(24);

        $upcomingDeals = FlashSale::where('is_active', true)
            ->where('starts_at', '>', now())
            ->with(['product' => function ($q) {
                $q->where('status', 'published')->with(['vendor', 'category']);
            }])
            ->orderBy('starts_at')
            ->limit(12)
            ->get();

        return view('public.deals', compact('activeDeals', 'upcomingDeals'));
    }
}
