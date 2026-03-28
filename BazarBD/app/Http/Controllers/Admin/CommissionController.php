<?php

namespace App\Http\Controllers\Admin;

use App\Http\Controllers\Controller;
use App\Models\Vendor;
use Illuminate\Http\Request;

class CommissionController extends Controller
{
    public function index()
    {
        $vendors = Vendor::with(['user', 'division'])
            ->where('status', 'approved')
            ->orderBy('store_name')
            ->paginate(20);

        return view('admin.commissions', compact('vendors'));
    }

    public function update(Request $request, Vendor $vendor)
    {
        $request->validate([
            'commission_rate' => ['required', 'numeric', 'min:0', 'max:100'],
        ]);

        $vendor->update(['commission_rate' => $request->commission_rate]);

        return back()->with('success', 'Commission rate updated.');
    }
}
