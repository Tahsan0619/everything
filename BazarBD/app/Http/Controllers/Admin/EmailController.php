<?php

namespace App\Http\Controllers\Admin;

use App\Http\Controllers\Controller;
use Illuminate\Http\Request;

class EmailController extends Controller
{
    public function index()
    {
        return view('admin.emails.index');
    }

    public function update(Request $request)
    {
        $validated = $request->validate([
            'mail_driver' => ['required', 'string', 'max:50'],
            'mail_host' => ['required', 'string', 'max:255'],
            'mail_port' => ['required', 'integer'],
            'mail_username' => ['nullable', 'string', 'max:255'],
            'mail_from_address' => ['required', 'email', 'max:255'],
            'mail_from_name' => ['required', 'string', 'max:255'],
        ]);

        foreach ($validated as $key => $value) {
            setting([$key => $value]);
        }

        return back()->with('success', 'Email settings updated.');
    }
}
