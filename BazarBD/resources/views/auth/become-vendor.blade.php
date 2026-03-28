@extends('layouts.auth')

@section('title', 'Become a Vendor – BazarBD')

@section('content')
<div class="min-h-screen bg-gray-50 py-12 px-4">
    <div class="max-w-2xl mx-auto">
        <!-- Logo -->
        <div class="text-center mb-8">
            <a href="{{ url('/') }}" class="text-3xl font-bold text-[var(--division-primary)]">Bazar<span class="text-gray-800">BD</span></a>
            <p class="text-gray-500 mt-2">Start selling to millions of Bangladeshi buyers</p>
        </div>

        <!-- Benefits -->
        <div class="grid grid-cols-3 gap-4 mb-8">
            <div class="bg-white rounded-lg border p-4 text-center">
                <div class="text-2xl mb-2">🏪</div>
                <p class="text-sm font-medium text-gray-800">Free Store Setup</p>
                <p class="text-xs text-gray-500 mt-1">No upfront costs</p>
            </div>
            <div class="bg-white rounded-lg border p-4 text-center">
                <div class="text-2xl mb-2">📦</div>
                <p class="text-sm font-medium text-gray-800">Easy Shipping</p>
                <p class="text-xs text-gray-500 mt-1">4 courier partners</p>
            </div>
            <div class="bg-white rounded-lg border p-4 text-center">
                <div class="text-2xl mb-2">💰</div>
                <p class="text-sm font-medium text-gray-800">Fast Payouts</p>
                <p class="text-xs text-gray-500 mt-1">Weekly settlements</p>
            </div>
        </div>

        <div class="bg-white rounded-xl shadow-sm border p-6 md:p-8">
            @include('components.flash-message')

            <h2 class="text-xl font-bold text-gray-800 mb-6">Vendor Registration</h2>

            <form method="POST" action="{{ route('become-vendor') }}" enctype="multipart/form-data">
                @csrf

                <!-- Personal Info -->
                <h3 class="font-semibold text-gray-700 mb-3 flex items-center gap-2">
                    <span class="w-6 h-6 bg-[var(--division-primary)] text-white rounded-full flex items-center justify-center text-xs">1</span>
                    Personal Information
                </h3>

                <div class="grid md:grid-cols-2 gap-4 mb-6">
                    <div>
                        <label for="name" class="block text-sm font-medium text-gray-700 mb-1">Full Name</label>
                        <input type="text" name="name" id="name" value="{{ old('name', auth()->user()->name ?? '') }}" required
                            class="w-full border rounded-lg px-4 py-2.5 focus:ring-2 focus:ring-[var(--division-primary)] focus:border-transparent @error('name') border-red-500 @enderror">
                        @error('name')<p class="text-red-500 text-xs mt-1">{{ $message }}</p>@enderror
                    </div>
                    <div>
                        <label for="email" class="block text-sm font-medium text-gray-700 mb-1">Email</label>
                        <input type="email" name="email" id="email" value="{{ old('email', auth()->user()->email ?? '') }}" required
                            class="w-full border rounded-lg px-4 py-2.5 focus:ring-2 focus:ring-[var(--division-primary)] focus:border-transparent @error('email') border-red-500 @enderror">
                        @error('email')<p class="text-red-500 text-xs mt-1">{{ $message }}</p>@enderror
                    </div>
                    <div>
                        <label for="phone" class="block text-sm font-medium text-gray-700 mb-1">Phone Number</label>
                        <div class="flex">
                            <span class="inline-flex items-center px-3 border border-r-0 rounded-l-lg bg-gray-50 text-gray-500 text-sm">+880</span>
                            <input type="tel" name="phone" id="phone" value="{{ old('phone', auth()->user()->phone ?? '') }}" required
                                class="flex-1 border rounded-r-lg px-4 py-2.5 focus:ring-2 focus:ring-[var(--division-primary)] focus:border-transparent @error('phone') border-red-500 @enderror"
                                pattern="[0-9]{10,11}">
                        </div>
                        @error('phone')<p class="text-red-500 text-xs mt-1">{{ $message }}</p>@enderror
                    </div>
                    <div>
                        <label for="nid_number" class="block text-sm font-medium text-gray-700 mb-1">NID Number</label>
                        <input type="text" name="nid_number" id="nid_number" value="{{ old('nid_number') }}" required
                            class="w-full border rounded-lg px-4 py-2.5 focus:ring-2 focus:ring-[var(--division-primary)] focus:border-transparent @error('nid_number') border-red-500 @enderror">
                        @error('nid_number')<p class="text-red-500 text-xs mt-1">{{ $message }}</p>@enderror
                    </div>
                </div>

                <!-- Store Info -->
                <h3 class="font-semibold text-gray-700 mb-3 flex items-center gap-2">
                    <span class="w-6 h-6 bg-[var(--division-primary)] text-white rounded-full flex items-center justify-center text-xs">2</span>
                    Store Information
                </h3>

                <div class="space-y-4 mb-6">
                    <div>
                        <label for="store_name" class="block text-sm font-medium text-gray-700 mb-1">Store Name</label>
                        <input type="text" name="store_name" id="store_name" value="{{ old('store_name') }}" required
                            class="w-full border rounded-lg px-4 py-2.5 focus:ring-2 focus:ring-[var(--division-primary)] focus:border-transparent @error('store_name') border-red-500 @enderror"
                            placeholder="Your unique store name">
                        @error('store_name')<p class="text-red-500 text-xs mt-1">{{ $message }}</p>@enderror
                    </div>

                    <div>
                        <label for="store_description" class="block text-sm font-medium text-gray-700 mb-1">Store Description</label>
                        <textarea name="store_description" id="store_description" rows="3" required
                            class="w-full border rounded-lg px-4 py-2.5 focus:ring-2 focus:ring-[var(--division-primary)] focus:border-transparent @error('store_description') border-red-500 @enderror"
                            placeholder="Describe your store and what you sell...">{{ old('store_description') }}</textarea>
                        @error('store_description')<p class="text-red-500 text-xs mt-1">{{ $message }}</p>@enderror
                    </div>

                    <div class="grid md:grid-cols-2 gap-4">
                        <div>
                            <label for="division_id" class="block text-sm font-medium text-gray-700 mb-1">Division</label>
                            <select name="division_id" id="division_id" required
                                class="w-full border rounded-lg px-4 py-2.5 focus:ring-2 focus:ring-[var(--division-primary)] focus:border-transparent @error('division_id') border-red-500 @enderror">
                                <option value="">Select Division</option>
                                @if(isset($divisions))
                                    @foreach($divisions as $division)
                                    <option value="{{ $division->id }}" {{ old('division_id') == $division->id ? 'selected' : '' }}>{{ $division->name }}</option>
                                    @endforeach
                                @else
                                    @foreach(['1' => 'Dhaka', '2' => 'Chattogram', '3' => 'Rajshahi', '4' => 'Khulna', '5' => 'Sylhet', '6' => 'Barishal', '7' => 'Rangpur', '8' => 'Mymensingh'] as $id => $name)
                                    <option value="{{ $id }}" {{ old('division_id') == $id ? 'selected' : '' }}>{{ $name }}</option>
                                    @endforeach
                                @endif
                            </select>
                            @error('division_id')<p class="text-red-500 text-xs mt-1">{{ $message }}</p>@enderror
                        </div>
                        <div>
                            <label for="district_id" class="block text-sm font-medium text-gray-700 mb-1">District</label>
                            <select name="district_id" id="district_id" required
                                class="w-full border rounded-lg px-4 py-2.5 focus:ring-2 focus:ring-[var(--division-primary)] focus:border-transparent @error('district_id') border-red-500 @enderror">
                                <option value="">Select District</option>
                            </select>
                            @error('district_id')<p class="text-red-500 text-xs mt-1">{{ $message }}</p>@enderror
                        </div>
                    </div>

                    <div>
                        <label for="store_address" class="block text-sm font-medium text-gray-700 mb-1">Store Address</label>
                        <input type="text" name="store_address" id="store_address" value="{{ old('store_address') }}" required
                            class="w-full border rounded-lg px-4 py-2.5 focus:ring-2 focus:ring-[var(--division-primary)] focus:border-transparent @error('store_address') border-red-500 @enderror"
                            placeholder="Full store address">
                        @error('store_address')<p class="text-red-500 text-xs mt-1">{{ $message }}</p>@enderror
                    </div>
                </div>

                <!-- KYC Documents -->
                <h3 class="font-semibold text-gray-700 mb-3 flex items-center gap-2">
                    <span class="w-6 h-6 bg-[var(--division-primary)] text-white rounded-full flex items-center justify-center text-xs">3</span>
                    KYC Documents
                </h3>

                <div class="space-y-4 mb-6">
                    <div>
                        <label class="block text-sm font-medium text-gray-700 mb-1">NID Front</label>
                        <input type="file" name="nid_front" accept="image/*" required
                            class="w-full border rounded-lg px-4 py-2 text-sm focus:ring-2 focus:ring-[var(--division-primary)] @error('nid_front') border-red-500 @enderror">
                        @error('nid_front')<p class="text-red-500 text-xs mt-1">{{ $message }}</p>@enderror
                    </div>
                    <div>
                        <label class="block text-sm font-medium text-gray-700 mb-1">NID Back</label>
                        <input type="file" name="nid_back" accept="image/*" required
                            class="w-full border rounded-lg px-4 py-2 text-sm focus:ring-2 focus:ring-[var(--division-primary)] @error('nid_back') border-red-500 @enderror">
                        @error('nid_back')<p class="text-red-500 text-xs mt-1">{{ $message }}</p>@enderror
                    </div>
                    <div>
                        <label class="block text-sm font-medium text-gray-700 mb-1">Trade License (Optional)</label>
                        <input type="file" name="trade_license" accept="image/*,.pdf"
                            class="w-full border rounded-lg px-4 py-2 text-sm focus:ring-2 focus:ring-[var(--division-primary)] @error('trade_license') border-red-500 @enderror">
                        @error('trade_license')<p class="text-red-500 text-xs mt-1">{{ $message }}</p>@enderror
                    </div>
                    <div>
                        <label class="block text-sm font-medium text-gray-700 mb-1">Store Logo (Optional)</label>
                        <input type="file" name="store_logo" accept="image/*"
                            class="w-full border rounded-lg px-4 py-2 text-sm focus:ring-2 focus:ring-[var(--division-primary)] @error('store_logo') border-red-500 @enderror">
                        @error('store_logo')<p class="text-red-500 text-xs mt-1">{{ $message }}</p>@enderror
                    </div>
                </div>

                @unless(auth()->check())
                <!-- Password -->
                <h3 class="font-semibold text-gray-700 mb-3 flex items-center gap-2">
                    <span class="w-6 h-6 bg-[var(--division-primary)] text-white rounded-full flex items-center justify-center text-xs">4</span>
                    Account Password
                </h3>
                <div class="grid md:grid-cols-2 gap-4 mb-6">
                    <div>
                        <label for="password" class="block text-sm font-medium text-gray-700 mb-1">Password</label>
                        <input type="password" name="password" id="password" required
                            class="w-full border rounded-lg px-4 py-2.5 focus:ring-2 focus:ring-[var(--division-primary)] focus:border-transparent @error('password') border-red-500 @enderror"
                            placeholder="Min 8 characters">
                        @error('password')<p class="text-red-500 text-xs mt-1">{{ $message }}</p>@enderror
                    </div>
                    <div>
                        <label for="password_confirmation" class="block text-sm font-medium text-gray-700 mb-1">Confirm Password</label>
                        <input type="password" name="password_confirmation" id="password_confirmation" required
                            class="w-full border rounded-lg px-4 py-2.5 focus:ring-2 focus:ring-[var(--division-primary)] focus:border-transparent">
                    </div>
                </div>
                @endunless

                <!-- Terms -->
                <div class="mb-6">
                    <label class="flex items-start gap-2 cursor-pointer">
                        <input type="checkbox" name="terms" required class="mt-1 rounded border-gray-300 text-[var(--division-primary)] focus:ring-[var(--division-primary)]">
                        <span class="text-sm text-gray-600">
                            I agree to the <a href="{{ route('terms') }}" target="_blank" class="text-[var(--division-primary)] hover:underline">Terms & Conditions</a>,
                            <a href="{{ route('privacy') }}" target="_blank" class="text-[var(--division-primary)] hover:underline">Privacy Policy</a>,
                            and Vendor Agreement
                        </span>
                    </label>
                    @error('terms')<p class="text-red-500 text-xs mt-1">{{ $message }}</p>@enderror
                </div>

                <button type="submit" class="w-full bg-[var(--division-primary)] text-white py-3 rounded-lg font-semibold hover:opacity-90 transition">
                    Submit Vendor Application
                </button>

                <p class="text-xs text-gray-400 text-center mt-3">Your application will be reviewed within 2-3 business days.</p>
            </form>
        </div>

        <p class="text-center text-sm text-gray-500 mt-6">
            Already a vendor? <a href="{{ route('login') }}" class="text-[var(--division-primary)] font-semibold hover:underline">Sign in</a>
        </p>
    </div>
</div>

<script src="{{ asset('js/division.js') }}"></script>
<script>
document.getElementById('division_id').addEventListener('change', function() {
    const districtSelect = document.getElementById('district_id');
    districtSelect.innerHTML = '<option value="">Loading...</option>';
    if (!this.value) { districtSelect.innerHTML = '<option value="">Select District</option>'; return; }
    fetch(`/api/districts/${this.value}`)
        .then(r => r.json())
        .then(districts => {
            districtSelect.innerHTML = '<option value="">Select District</option>';
            districts.forEach(d => {
                const opt = document.createElement('option');
                opt.value = d.id; opt.textContent = d.name;
                if (d.id == '{{ old("district_id") }}') opt.selected = true;
                districtSelect.appendChild(opt);
            });
        })
        .catch(() => { districtSelect.innerHTML = '<option value="">Select District</option>'; });
});
@if(old('division_id'))
document.getElementById('division_id').dispatchEvent(new Event('change'));
@endif
</script>
@endsection
