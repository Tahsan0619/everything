<?php

namespace App\Http\Controllers\Admin;

use App\Http\Controllers\Controller;
use App\Models\Vendor;
use Illuminate\Http\Request;

class KycController extends Controller
{
    public function index(Request $request)
    {
        $query = Vendor::whereNotNull('nid_number')
            ->with(['user', 'division'])
            ->withCount('products');

        if ($request->filled('status')) {
            $query->where('status', $request->status);
        }

        $vendors = $query->latest()->paginate(20)->withQueryString();

        return view('admin.kyc.index', compact('vendors'));
    }

    public function approve(Vendor $vendor)
    {
        $vendor->update([
            'status' => 'approved',
            'is_verified' => true,
        ]);

        return back()->with('success', 'Vendor KYC approved.');
    }

    public function reject(Request $request, Vendor $vendor)
    {
        $request->validate(['reason' => ['required', 'string', 'max:500']]);

        $vendor->update([
            'status' => 'rejected',
            'rejection_reason' => $request->reason,
        ]);

        return back()->with('success', 'Vendor KYC rejected.');
    }
}
