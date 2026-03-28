<?php

namespace App\Http\Controllers\Admin;

use App\Http\Controllers\Controller;
use App\Models\Vendor;
use Illuminate\Http\Request;

class VendorController extends Controller
{
    public function index(Request $request)
    {
        $query = Vendor::with(['user', 'division', 'district'])->withCount('products');

        if ($request->filled('status')) {
            $query->where('status', $request->status);
        }
        if ($request->filled('search')) {
            $query->where('store_name', 'like', "%{$request->search}%");
        }

        $vendors = $query->latest()->paginate(20)->withQueryString();

        return view('admin.vendors.index', compact('vendors'));
    }

    public function show(Vendor $vendor)
    {
        $vendor->load(['user', 'division', 'district', 'products' => fn($q) => $q->latest()->limit(10)]);

        return view('admin.vendors.show', compact('vendor'));
    }

    public function updateStatus(Request $request, Vendor $vendor)
    {
        $request->validate([
            'status' => ['required', 'in:approved,rejected,suspended'],
        ]);

        $vendor->update(['status' => $request->status]);

        return back()->with('success', "Vendor {$request->status}.");
    }
}
