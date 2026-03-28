@extends('layouts.admin')

@section('title', 'Platform Settings – BazarBD Admin')

@section('content')
<div class="space-y-6">
    <h1 class="text-2xl font-bold text-gray-900">Platform Settings</h1>

    @include('components.flash-message')

    <form method="POST" action="{{ route('admin.settings.update') }}" enctype="multipart/form-data" class="space-y-6">
        @csrf
        @method('PUT')

        <!-- General -->
        <div class="bg-white rounded-xl shadow-sm border p-6">
            <h2 class="font-bold text-gray-800 mb-4">General</h2>
            <div class="space-y-4">
                <div class="grid md:grid-cols-2 gap-4">
                    <div>
                        <label class="block text-sm font-medium text-gray-700 mb-1">Site Name</label>
                        <input type="text" name="site_name" value="{{ old('site_name', $settings['site_name'] ?? 'BazarBD') }}" required class="w-full border rounded-lg px-4 py-2.5 @error('site_name') border-red-500 @enderror">
                        @error('site_name') <p class="text-red-500 text-xs mt-1">{{ $message }}</p> @enderror
                    </div>
                    <div>
                        <label class="block text-sm font-medium text-gray-700 mb-1">Site Tagline</label>
                        <input type="text" name="site_tagline" value="{{ old('site_tagline', $settings['site_tagline'] ?? 'Bangladesh\'s Multi-Vendor Marketplace') }}" class="w-full border rounded-lg px-4 py-2.5">
                    </div>
                </div>
                <div class="grid md:grid-cols-2 gap-4">
                    <div>
                        <label class="block text-sm font-medium text-gray-700 mb-1">Contact Email</label>
                        <input type="email" name="contact_email" value="{{ old('contact_email', $settings['contact_email'] ?? '') }}" class="w-full border rounded-lg px-4 py-2.5">
                    </div>
                    <div>
                        <label class="block text-sm font-medium text-gray-700 mb-1">Contact Phone</label>
                        <input type="text" name="contact_phone" value="{{ old('contact_phone', $settings['contact_phone'] ?? '') }}" class="w-full border rounded-lg px-4 py-2.5" placeholder="+880...">
                    </div>
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Site Logo</label>
                    <input type="file" name="site_logo" accept="image/*" class="w-full border rounded-lg px-4 py-2.5">
                    @if(!empty($settings['site_logo']))
                    <p class="text-xs text-gray-400 mt-1">Current: {{ basename($settings['site_logo']) }}</p>
                    @endif
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Favicon</label>
                    <input type="file" name="favicon" accept="image/*" class="w-full border rounded-lg px-4 py-2.5">
                </div>
            </div>
        </div>

        <!-- Commission & Fees -->
        <div class="bg-white rounded-xl shadow-sm border p-6">
            <h2 class="font-bold text-gray-800 mb-4">Commission & Fees</h2>
            <div class="space-y-4">
                <div class="grid md:grid-cols-3 gap-4">
                    <div>
                        <label class="block text-sm font-medium text-gray-700 mb-1">Default Commission Rate (%)</label>
                        <input type="number" name="default_commission" value="{{ old('default_commission', $settings['default_commission'] ?? 10) }}" min="0" max="100" step="0.1" class="w-full border rounded-lg px-4 py-2.5">
                    </div>
                    <div>
                        <label class="block text-sm font-medium text-gray-700 mb-1">Min. Payout Amount (৳)</label>
                        <input type="number" name="min_payout" value="{{ old('min_payout', $settings['min_payout'] ?? 500) }}" min="0" class="w-full border rounded-lg px-4 py-2.5">
                    </div>
                    <div>
                        <label class="block text-sm font-medium text-gray-700 mb-1">Vendor Registration Fee (৳)</label>
                        <input type="number" name="vendor_reg_fee" value="{{ old('vendor_reg_fee', $settings['vendor_reg_fee'] ?? 0) }}" min="0" class="w-full border rounded-lg px-4 py-2.5">
                    </div>
                </div>
            </div>
        </div>

        <!-- Payment Gateways -->
        <div class="bg-white rounded-xl shadow-sm border p-6">
            <h2 class="font-bold text-gray-800 mb-4">Payment Gateways</h2>
            <div class="space-y-6">
                <!-- bKash -->
                <div class="border rounded-lg p-4">
                    <div class="flex items-center justify-between mb-3">
                        <h3 class="font-semibold text-sm text-gray-700">bKash</h3>
                        <label class="relative inline-flex items-center cursor-pointer">
                            <input type="checkbox" name="bkash_enabled" value="1" {{ old('bkash_enabled', $settings['bkash_enabled'] ?? false) ? 'checked' : '' }} class="sr-only peer">
                            <div class="w-11 h-6 bg-gray-200 rounded-full peer peer-checked:bg-indigo-600 after:content-[''] after:absolute after:top-[2px] after:left-[2px] after:bg-white after:rounded-full after:h-5 after:w-5 after:transition-all peer-checked:after:translate-x-full"></div>
                        </label>
                    </div>
                    <div class="grid md:grid-cols-2 gap-3">
                        <div>
                            <label class="block text-xs text-gray-500 mb-1">App Key</label>
                            <input type="text" name="bkash_app_key" value="{{ old('bkash_app_key', $settings['bkash_app_key'] ?? '') }}" class="w-full border rounded-lg px-3 py-2 text-sm">
                        </div>
                        <div>
                            <label class="block text-xs text-gray-500 mb-1">App Secret</label>
                            <input type="password" name="bkash_app_secret" value="{{ old('bkash_app_secret', $settings['bkash_app_secret'] ?? '') }}" class="w-full border rounded-lg px-3 py-2 text-sm">
                        </div>
                        <div>
                            <label class="block text-xs text-gray-500 mb-1">Username</label>
                            <input type="text" name="bkash_username" value="{{ old('bkash_username', $settings['bkash_username'] ?? '') }}" class="w-full border rounded-lg px-3 py-2 text-sm">
                        </div>
                        <div>
                            <label class="block text-xs text-gray-500 mb-1">Password</label>
                            <input type="password" name="bkash_password" value="{{ old('bkash_password', $settings['bkash_password'] ?? '') }}" class="w-full border rounded-lg px-3 py-2 text-sm">
                        </div>
                    </div>
                </div>

                <!-- Nagad -->
                <div class="border rounded-lg p-4">
                    <div class="flex items-center justify-between mb-3">
                        <h3 class="font-semibold text-sm text-gray-700">Nagad</h3>
                        <label class="relative inline-flex items-center cursor-pointer">
                            <input type="checkbox" name="nagad_enabled" value="1" {{ old('nagad_enabled', $settings['nagad_enabled'] ?? false) ? 'checked' : '' }} class="sr-only peer">
                            <div class="w-11 h-6 bg-gray-200 rounded-full peer peer-checked:bg-indigo-600 after:content-[''] after:absolute after:top-[2px] after:left-[2px] after:bg-white after:rounded-full after:h-5 after:w-5 after:transition-all peer-checked:after:translate-x-full"></div>
                        </label>
                    </div>
                    <div class="grid md:grid-cols-2 gap-3">
                        <div>
                            <label class="block text-xs text-gray-500 mb-1">Merchant ID</label>
                            <input type="text" name="nagad_merchant_id" value="{{ old('nagad_merchant_id', $settings['nagad_merchant_id'] ?? '') }}" class="w-full border rounded-lg px-3 py-2 text-sm">
                        </div>
                        <div>
                            <label class="block text-xs text-gray-500 mb-1">Merchant Key</label>
                            <input type="password" name="nagad_merchant_key" value="{{ old('nagad_merchant_key', $settings['nagad_merchant_key'] ?? '') }}" class="w-full border rounded-lg px-3 py-2 text-sm">
                        </div>
                    </div>
                </div>

                <!-- SSLCommerz -->
                <div class="border rounded-lg p-4">
                    <div class="flex items-center justify-between mb-3">
                        <h3 class="font-semibold text-sm text-gray-700">SSLCommerz</h3>
                        <label class="relative inline-flex items-center cursor-pointer">
                            <input type="checkbox" name="sslcommerz_enabled" value="1" {{ old('sslcommerz_enabled', $settings['sslcommerz_enabled'] ?? false) ? 'checked' : '' }} class="sr-only peer">
                            <div class="w-11 h-6 bg-gray-200 rounded-full peer peer-checked:bg-indigo-600 after:content-[''] after:absolute after:top-[2px] after:left-[2px] after:bg-white after:rounded-full after:h-5 after:w-5 after:transition-all peer-checked:after:translate-x-full"></div>
                        </label>
                    </div>
                    <div class="grid md:grid-cols-2 gap-3">
                        <div>
                            <label class="block text-xs text-gray-500 mb-1">Store ID</label>
                            <input type="text" name="ssl_store_id" value="{{ old('ssl_store_id', $settings['ssl_store_id'] ?? '') }}" class="w-full border rounded-lg px-3 py-2 text-sm">
                        </div>
                        <div>
                            <label class="block text-xs text-gray-500 mb-1">Store Password</label>
                            <input type="password" name="ssl_store_password" value="{{ old('ssl_store_password', $settings['ssl_store_password'] ?? '') }}" class="w-full border rounded-lg px-3 py-2 text-sm">
                        </div>
                        <div>
                            <label class="block text-xs text-gray-500 mb-1">Mode</label>
                            <select name="ssl_mode" class="w-full border rounded-lg px-3 py-2 text-sm">
                                <option value="sandbox" {{ old('ssl_mode', $settings['ssl_mode'] ?? 'sandbox') == 'sandbox' ? 'selected' : '' }}>Sandbox</option>
                                <option value="live" {{ old('ssl_mode', $settings['ssl_mode'] ?? '') == 'live' ? 'selected' : '' }}>Live</option>
                            </select>
                        </div>
                    </div>
                </div>

                <!-- Cash on Delivery -->
                <div class="border rounded-lg p-4">
                    <div class="flex items-center justify-between">
                        <div>
                            <h3 class="font-semibold text-sm text-gray-700">Cash on Delivery</h3>
                            <p class="text-xs text-gray-400">Enable COD as a payment option for buyers.</p>
                        </div>
                        <label class="relative inline-flex items-center cursor-pointer">
                            <input type="checkbox" name="cod_enabled" value="1" {{ old('cod_enabled', $settings['cod_enabled'] ?? true) ? 'checked' : '' }} class="sr-only peer">
                            <div class="w-11 h-6 bg-gray-200 rounded-full peer peer-checked:bg-indigo-600 after:content-[''] after:absolute after:top-[2px] after:left-[2px] after:bg-white after:rounded-full after:h-5 after:w-5 after:transition-all peer-checked:after:translate-x-full"></div>
                        </label>
                    </div>
                </div>
            </div>
        </div>

        <!-- Shipping Defaults -->
        <div class="bg-white rounded-xl shadow-sm border p-6">
            <h2 class="font-bold text-gray-800 mb-4">Shipping Defaults</h2>
            <div class="space-y-4">
                <div class="grid md:grid-cols-2 gap-4">
                    <div>
                        <label class="block text-sm font-medium text-gray-700 mb-1">Default Shipping Fee (৳)</label>
                        <input type="number" name="default_shipping" value="{{ old('default_shipping', $settings['default_shipping'] ?? 60) }}" min="0" class="w-full border rounded-lg px-4 py-2.5">
                    </div>
                    <div>
                        <label class="block text-sm font-medium text-gray-700 mb-1">Free Shipping Threshold (৳)</label>
                        <input type="number" name="free_shipping_above" value="{{ old('free_shipping_above', $settings['free_shipping_above'] ?? 1000) }}" min="0" class="w-full border rounded-lg px-4 py-2.5">
                        <p class="text-xs text-gray-400 mt-1">Orders above this amount get free shipping. Set 0 to disable.</p>
                    </div>
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-2">Enabled Courier Partners</label>
                    <div class="flex flex-wrap gap-4">
                        @php $couriers = ['steadfast' => 'Steadfast', 'pathao' => 'Pathao', 'paperfly' => 'Paperfly', 'redx' => 'RedX']; @endphp
                        @foreach($couriers as $key => $name)
                        <label class="flex items-center gap-2 text-sm">
                            <input type="checkbox" name="couriers[]" value="{{ $key }}" {{ in_array($key, old('couriers', $settings['couriers'] ?? ['steadfast', 'pathao'])) ? 'checked' : '' }} class="rounded border-gray-300">
                            {{ $name }}
                        </label>
                        @endforeach
                    </div>
                </div>
            </div>
        </div>

        <!-- Loyalty Points -->
        <div class="bg-white rounded-xl shadow-sm border p-6">
            <h2 class="font-bold text-gray-800 mb-4">Loyalty Points</h2>
            <div class="grid md:grid-cols-3 gap-4">
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Points per ৳100 Spent</label>
                    <input type="number" name="points_per_100" value="{{ old('points_per_100', $settings['points_per_100'] ?? 1) }}" min="0" class="w-full border rounded-lg px-4 py-2.5">
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Points Value (৳ per point)</label>
                    <input type="number" name="point_value" value="{{ old('point_value', $settings['point_value'] ?? 1) }}" min="0" step="0.01" class="w-full border rounded-lg px-4 py-2.5">
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Min. Redeemable Points</label>
                    <input type="number" name="min_redeem_points" value="{{ old('min_redeem_points', $settings['min_redeem_points'] ?? 100) }}" min="0" class="w-full border rounded-lg px-4 py-2.5">
                </div>
            </div>
        </div>

        <!-- Maintenance Mode -->
        <div class="bg-white rounded-xl shadow-sm border p-6">
            <h2 class="font-bold text-gray-800 mb-4">Maintenance Mode</h2>
            <div class="space-y-4">
                <div class="flex items-center justify-between">
                    <div>
                        <p class="text-sm font-medium text-gray-700">Enable Maintenance Mode</p>
                        <p class="text-xs text-gray-400">When enabled, visitors see a maintenance page. Admins can still access the site.</p>
                    </div>
                    <label class="relative inline-flex items-center cursor-pointer">
                        <input type="checkbox" name="maintenance_mode" value="1" {{ old('maintenance_mode', $settings['maintenance_mode'] ?? false) ? 'checked' : '' }} class="sr-only peer">
                        <div class="w-11 h-6 bg-gray-200 rounded-full peer peer-checked:bg-red-600 after:content-[''] after:absolute after:top-[2px] after:left-[2px] after:bg-white after:rounded-full after:h-5 after:w-5 after:transition-all peer-checked:after:translate-x-full"></div>
                    </label>
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Maintenance Message</label>
                    <textarea name="maintenance_message" rows="3" class="w-full border rounded-lg px-4 py-2.5">{{ old('maintenance_message', $settings['maintenance_message'] ?? 'We are currently performing scheduled maintenance. Please check back soon.') }}</textarea>
                </div>
            </div>
        </div>

        <div class="flex justify-end">
            <button type="submit" class="bg-indigo-600 text-white px-8 py-3 rounded-lg text-sm font-semibold hover:bg-indigo-700 transition">Save Settings</button>
        </div>
    </form>
</div>
@endsection
