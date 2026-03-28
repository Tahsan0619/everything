<?php

namespace App\Http\Controllers\Admin;

use App\Http\Controllers\Controller;
use App\Models\Order;
use App\Models\Product;
use App\Models\User;
use App\Models\Vendor;
use Illuminate\Support\Facades\DB;

class DashboardController extends Controller
{
    public function index()
    {
        $totalUsers = User::count();
        $totalVendors = Vendor::count();
        $totalProducts = Product::count();
        $totalOrders = Order::count();
        $totalRevenue = Order::where('status', 'delivered')->sum('total');
        $pendingVendors = Vendor::where('kyc_status', 'pending')->count();
        $pendingProducts = Product::where('status', 'pending')->count();
        $todayOrders = Order::whereDate('created_at', today())->count();
        $todayRevenue = Order::whereDate('created_at', today())->where('status', 'delivered')->sum('total');

        $recentOrders = Order::with(['user'])
            ->latest()
            ->limit(10)
            ->get();

        $monthlyRevenue = Order::where('status', 'delivered')
            ->selectRaw('MONTH(created_at) as month, YEAR(created_at) as year, SUM(total) as revenue')
            ->groupByRaw('YEAR(created_at), MONTH(created_at)')
            ->orderByRaw('YEAR(created_at) DESC, MONTH(created_at) DESC')
            ->limit(12)
            ->get();

        return view('admin.dashboard', compact(
            'totalUsers', 'totalVendors', 'totalProducts', 'totalOrders',
            'totalRevenue', 'pendingVendors', 'pendingProducts',
            'todayOrders', 'todayRevenue', 'recentOrders', 'monthlyRevenue'
        ));
    }
}
