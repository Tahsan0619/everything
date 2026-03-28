<?php

namespace App\Http\Controllers\Buyer;

use App\Http\Controllers\Controller;
use App\Models\Order;
use App\Models\Cart;
use Illuminate\Support\Facades\Auth;

class DashboardController extends Controller
{
    public function index()
    {
        $user = Auth::user();

        $totalOrders = Order::where('user_id', $user->id)->count();
        $pendingOrders = Order::where('user_id', $user->id)->where('status', 'pending')->count();
        $completedOrders = Order::where('user_id', $user->id)->where('status', 'delivered')->count();
        $totalSpent = Order::where('user_id', $user->id)->where('status', 'delivered')->sum('total');
        $wishlistCount = $user->wishlists()->count();
        $loyaltyPoints = $user->total_points;

        $recentOrders = Order::where('user_id', $user->id)
            ->with(['items.product'])
            ->latest()
            ->limit(5)
            ->get();

        return view('buyer.dashboard', compact(
            'totalOrders', 'pendingOrders', 'completedOrders',
            'totalSpent', 'wishlistCount', 'loyaltyPoints', 'recentOrders'
        ));
    }
}
