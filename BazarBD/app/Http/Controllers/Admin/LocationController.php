<?php

namespace App\Http\Controllers\Admin;

use App\Http\Controllers\Controller;
use App\Models\District;
use App\Models\Division;
use Illuminate\Http\Request;

class LocationController extends Controller
{
    public function index()
    {
        $divisions = Division::with(['districts' => fn($q) => $q->withCount('vendors')])
            ->withCount(['districts', 'vendors'])
            ->orderBy('name')
            ->get();

        return view('admin.locations.index', compact('divisions'));
    }

    public function updateDivision(Request $request, Division $division)
    {
        $validated = $request->validate([
            'name' => ['required', 'string', 'max:255'],
            'tagline' => ['nullable', 'string', 'max:500'],
            'primary_color' => ['nullable', 'string', 'max:7'],
            'accent_color' => ['nullable', 'string', 'max:7'],
            'is_active' => ['sometimes', 'boolean'],
        ]);

        $division->update($validated);

        return back()->with('success', 'Division updated.');
    }

    public function updateDistrict(Request $request, District $district)
    {
        $validated = $request->validate([
            'name' => ['required', 'string', 'max:255'],
            'tagline' => ['nullable', 'string', 'max:500'],
            'description' => ['nullable', 'string', 'max:2000'],
        ]);

        $district->update($validated);

        return back()->with('success', 'District updated.');
    }
}
