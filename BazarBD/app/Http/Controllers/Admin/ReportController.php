<?php

namespace App\Http\Controllers\Admin;

use App\Http\Controllers\Controller;
use App\Models\Order;
use App\Models\Product;
use App\Models\User;
use App\Models\Vendor;
use Illuminate\Http\Request;

class ReportController extends Controller
{
    public function index(Request $request)
    {
        $period = $request->get('period', 'month');

        $salesData = Order::where('status', 'delivered')
            ->selectRaw('DATE(created_at) as date, SUM(total) as revenue, COUNT(*) as orders')
            ->when($period === 'week', fn($q) => $q->where('created_at', '>=', now()->subWeek()))
            ->when($period === 'month', fn($q) => $q->where('created_at', '>=', now()->subMonth()))
            ->when($period === 'year', fn($q) => $q->where('created_at', '>=', now()->subYear()))
            ->groupBy('date')
            ->orderBy('date')
            ->get();

        $topProducts = Product::withCount(['orderItems as sold_count' => fn($q) => $q->whereHas('order', fn($o) => $o->where('status', 'delivered'))])
            ->orderByDesc('sold_count')
            ->limit(20)
            ->get();

        $topVendors = Vendor::withSum(['orderItems as revenue' => fn($q) => $q->whereHas('order', fn($o) => $o->where('status', 'delivered'))], 'total')
            ->orderByDesc('revenue')
            ->limit(20)
            ->get();

        return view('admin.reports.index', compact('salesData', 'topProducts', 'topVendors', 'period'));
    }
}
