<?php

namespace App\Http\Controllers\Admin;

use App\Http\Controllers\Controller;
use Illuminate\Http\Request;

class SettingsController extends Controller
{
    public function index()
    {
        return view('admin.settings.index');
    }

    public function update(Request $request)
    {
        $validated = $request->validate([
            'site_name' => ['required', 'string', 'max:255'],
            'site_email' => ['nullable', 'email', 'max:255'],
            'site_phone' => ['nullable', 'string', 'max:20'],
            'default_commission' => ['nullable', 'numeric', 'min:0', 'max:100'],
            'default_shipping_fee' => ['nullable', 'numeric', 'min:0'],
            'currency' => ['nullable', 'string', 'max:5'],
            'maintenance_mode' => ['sometimes', 'boolean'],
        ]);

        foreach ($validated as $key => $value) {
            setting([$key => $value]);
        }

        return back()->with('success', 'Settings updated.');
    }
}
