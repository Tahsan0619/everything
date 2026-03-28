<?php

namespace App\Http\Controllers\Admin;

use App\Http\Controllers\Controller;
use App\Models\Order;
use Illuminate\Http\Request;

class DisputeController extends Controller
{
    public function index(Request $request)
    {
        $query = Order::whereIn('status', ['return_requested', 'return_approved'])
            ->with(['user', 'items.vendor', 'items.product']);

        $disputes = $query->latest()->paginate(20)->withQueryString();

        return view('admin.disputes.index', compact('disputes'));
    }

    public function resolve(Request $request, Order $order)
    {
        $request->validate([
            'action' => ['required', 'in:approve_return,reject_return,refund'],
        ]);

        $status = match ($request->action) {
            'approve_return' => 'return_approved',
            'reject_return' => 'delivered',
            'refund' => 'refunded',
        };

        $order->update(['status' => $status]);

        return back()->with('success', 'Dispute resolved.');
    }
}
