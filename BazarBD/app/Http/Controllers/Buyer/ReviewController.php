<?php

namespace App\Http\Controllers\Buyer;

use App\Http\Controllers\Controller;
use App\Models\Review;
use Illuminate\Http\Request;
use Illuminate\Support\Facades\Auth;

class ReviewController extends Controller
{
    public function index()
    {
        $reviews = Review::where('user_id', Auth::id())
            ->with(['product.vendor', 'product.images'])
            ->latest()
            ->paginate(15);

        return view('buyer.reviews', compact('reviews'));
    }

    public function store(Request $request)
    {
        $validated = $request->validate([
            'product_id' => ['required', 'exists:products,id'],
            'rating' => ['required', 'integer', 'min:1', 'max:5'],
            'comment' => ['required', 'string', 'max:2000'],
        ]);

        // Check if user purchased this product
        $hasPurchased = Auth::user()->orders()
            ->where('status', 'delivered')
            ->whereHas('items', fn($q) => $q->where('product_id', $validated['product_id']))
            ->exists();

        Review::create([
            'user_id' => Auth::id(),
            'product_id' => $validated['product_id'],
            'rating' => $validated['rating'],
            'comment' => $validated['comment'],
            'is_verified_purchase' => $hasPurchased,
            'is_approved' => true,
        ]);

        return back()->with('success', 'Review submitted successfully.');
    }
}
