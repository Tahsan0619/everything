<?php

namespace App\Http\Controllers\Buyer;

use App\Http\Controllers\Controller;
use App\Models\LoyaltyPoint;
use Illuminate\Support\Facades\Auth;

class LoyaltyPointController extends Controller
{
    public function index()
    {
        $points = LoyaltyPoint::where('user_id', Auth::id())
            ->latest()
            ->paginate(20);

        $totalPoints = Auth::user()->total_points;

        return view('buyer.points', compact('points', 'totalPoints'));
    }
}
