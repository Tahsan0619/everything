<?php

namespace App\Http\Controllers\Admin;

use App\Http\Controllers\Controller;
use App\Models\Payout;
use Illuminate\Http\Request;

class PayoutController extends Controller
{
    public function index(Request $request)
    {
        $query = Payout::with(['vendor.user']);

        if ($request->filled('status')) {
            $query->where('status', $request->status);
        }

        $payouts = $query->latest()->paginate(20)->withQueryString();

        return view('admin.payouts.index', compact('payouts'));
    }

    public function approve(Payout $payout)
    {
        $payout->update([
            'status' => 'completed',
            'processed_at' => now(),
        ]);

        return back()->with('success', 'Payout approved.');
    }

    public function reject(Request $request, Payout $payout)
    {
        $request->validate(['reason' => ['nullable', 'string', 'max:500']]);

        $payout->update([
            'status' => 'rejected',
            'rejection_reason' => $request->reason,
        ]);

        return back()->with('success', 'Payout rejected.');
    }
}
