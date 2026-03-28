<?php

namespace App\Http\Controllers\Buyer;

use App\Http\Controllers\Controller;
use App\Models\Order;
use Illuminate\Http\Request;
use Illuminate\Support\Facades\Auth;

class OrderController extends Controller
{
    public function index(Request $request)
    {
        $query = Order::where('user_id', Auth::id())
            ->with(['items.product.vendor']);

        if ($request->filled('status')) {
            $query->where('status', $request->status);
        }

        $orders = $query->latest()->paginate(15)->withQueryString();

        return view('buyer.orders.index', compact('orders'));
    }

    public function show(Order $order)
    {
        if ($order->user_id !== Auth::id()) {
            abort(403);
        }

        $order->load(['items.product.vendor', 'items.product.images', 'address']);

        return view('buyer.orders.show', compact('order'));
    }

    public function track(Order $order)
    {
        if ($order->user_id !== Auth::id()) {
            abort(403);
        }

        $order->load(['items.product', 'address']);

        return view('buyer.orders.track', compact('order'));
    }

    public function returnRequest(Order $order, Request $request)
    {
        if ($order->user_id !== Auth::id()) {
            abort(403);
        }

        if ($request->isMethod('get')) {
            $order->load(['items.product']);
            return view('buyer.orders.return', compact('order'));
        }

        $request->validate([
            'reason' => ['required', 'string', 'max:1000'],
            'items' => ['required', 'array', 'min:1'],
            'items.*' => ['exists:order_items,id'],
        ]);

        $order->update([
            'status' => 'return_requested',
            'return_reason' => $request->reason,
        ]);

        return redirect()->route('buyer.orders.show', $order)->with('success', 'Return request submitted.');
    }
}
