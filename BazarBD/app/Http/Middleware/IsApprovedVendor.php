<?php

namespace App\Http\Middleware;

use Closure;
use Illuminate\Http\Request;
use Symfony\Component\HttpFoundation\Response;

class IsApprovedVendor
{
    public function handle(Request $request, Closure $next): Response
    {
        if (!auth()->check() || auth()->user()->role !== 'vendor') {
            abort(403, 'Unauthorized. Vendor access required.');
        }

        $vendor = auth()->user()->vendor;

        if (!$vendor || $vendor->kyc_status !== 'approved') {
            return redirect()->route('vendor.kyc')
                ->with('error', 'Your KYC must be approved before you can access this feature.');
        }

        return $next($request);
    }
}
